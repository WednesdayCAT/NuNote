package com.usermanage.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.usermanage.common.Result;
import com.usermanage.util.JwtUtil;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
public class JwtAuthInterceptor implements HandlerInterceptor {

    public static final String ATTR_USER_ID = "loginUserId";

    private final JwtUtil jwtUtil;
    private final ObjectMapper objectMapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        String auth = request.getHeader("Authorization");
        if (!StringUtils.hasText(auth) || !auth.startsWith("Bearer ")) {
            writeUnauthorized(response, "未登录或 token 无效");
            return false;
        }
        String token = auth.substring(7).trim();
        if (!StringUtils.hasText(token)) {
            writeUnauthorized(response, "未登录或 token 无效");
            return false;
        }
        try {
            Long userId = jwtUtil.getUserId(token);
            request.setAttribute(ATTR_USER_ID, userId);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            writeUnauthorized(response, "未登录或 token 已过期");
            return false;
        }
    }

    private void writeUnauthorized(HttpServletResponse response, String msg) throws Exception {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getWriter().write(objectMapper.writeValueAsString(Result.fail(401, msg)));
    }
}
