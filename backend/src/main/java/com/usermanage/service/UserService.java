package com.usermanage.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.usermanage.dto.*;
import com.usermanage.entity.SysUser;
import com.usermanage.mapper.SysUserMapper;
import com.usermanage.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final SysUserMapper sysUserMapper;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public LoginResponse login(LoginRequest req) {
        SysUser user = sysUserMapper.selectOne(
                new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, req.getUsername()));
        if (user == null || !passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("用户名或密码错误");
        }
        String token = jwtUtil.createToken(user.getId(), user.getUsername());
        LoginResponse resp = new LoginResponse();
        resp.setToken(token);
        resp.setUser(toProfile(user));
        return resp;
    }

    public PageResult<UserListItem> page(UserPageQuery q) {
        LambdaQueryWrapper<SysUser> w = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(q.getUsername())) {
            w.like(SysUser::getUsername, q.getUsername().trim());
        }
        if (StringUtils.hasText(q.getPhone())) {
            w.like(SysUser::getPhone, q.getPhone().trim());
        }
        if (q.getStatus() != null) {
            w.eq(SysUser::getStatus, q.getStatus());
        }
        w.orderByDesc(SysUser::getCreateTime);
        Page<SysUser> page = new Page<>(q.getCurrent(), q.getSize());
        sysUserMapper.selectPage(page, w);
        List<UserListItem> records = page.getRecords().stream()
                .map(this::toListItem)
                .collect(Collectors.toList());
        return new PageResult<>(records, page.getTotal(), page.getCurrent(), page.getSize());
    }

    public void add(UserAddRequest req) {
        Long cnt = sysUserMapper.selectCount(
                new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, req.getUsername()));
        if (cnt != null && cnt > 0) {
            throw new IllegalArgumentException("用户名已存在");
        }
        SysUser u = new SysUser();
        u.setUsername(req.getUsername());
        u.setPassword(passwordEncoder.encode(req.getPassword()));
        u.setPhone(req.getPhone());
        u.setStatus(req.getStatus());
        LocalDateTime now = LocalDateTime.now();
        u.setCreateTime(now);
        u.setUpdateTime(now);
        sysUserMapper.insert(u);
    }

    public void update(UserUpdateRequest req) {
        SysUser exist = sysUserMapper.selectById(req.getId());
        if (exist == null) {
            throw new IllegalArgumentException("用户不存在");
        }
        Long cnt = sysUserMapper.selectCount(
                new LambdaQueryWrapper<SysUser>()
                        .eq(SysUser::getUsername, req.getUsername())
                        .ne(SysUser::getId, req.getId()));
        if (cnt != null && cnt > 0) {
            throw new IllegalArgumentException("用户名已被占用");
        }
        exist.setUsername(req.getUsername());
        exist.setPhone(req.getPhone());
        exist.setStatus(req.getStatus());
        if (StringUtils.hasText(req.getPassword())) {
            String pwd = req.getPassword().trim();
            if (pwd.length() < 6 || pwd.length() > 16) {
                throw new IllegalArgumentException("密码长度为6-16位");
            }
            exist.setPassword(passwordEncoder.encode(pwd));
        }
        exist.setUpdateTime(LocalDateTime.now());
        sysUserMapper.updateById(exist);
    }

    public void deleteById(Long id) {
        sysUserMapper.deleteById(id);
    }

    public void deleteBatch(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("id列表不能为空");
        }
        sysUserMapper.deleteBatchIds(ids);
    }

    public UserDetailResponse getDetail(Long id) {
        SysUser u = sysUserMapper.selectById(id);
        if (u == null) {
            return null;
        }
        UserDetailResponse d = new UserDetailResponse();
        d.setId(u.getId());
        d.setUsername(u.getUsername());
        d.setPhone(u.getPhone());
        d.setStatus(u.getStatus());
        d.setCreateTime(u.getCreateTime());
        d.setUpdateTime(u.getUpdateTime());
        return d;
    }

    private UserProfile toProfile(SysUser u) {
        UserProfile p = new UserProfile();
        p.setId(u.getId());
        p.setUsername(u.getUsername());
        p.setPhone(u.getPhone());
        p.setStatus(u.getStatus());
        return p;
    }

    private UserListItem toListItem(SysUser u) {
        UserListItem item = new UserListItem();
        item.setId(u.getId());
        item.setUsername(u.getUsername());
        item.setPhone(u.getPhone());
        item.setStatus(u.getStatus());
        item.setCreateTime(u.getCreateTime());
        return item;
    }
}
