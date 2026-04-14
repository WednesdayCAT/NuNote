package com.usermanage.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.usermanage.common.Result;
import com.usermanage.dto.BatchDeleteRequest;
import com.usermanage.dto.LoginRequest;
import com.usermanage.entity.User;
import com.usermanage.service.UserService;
import com.usermanage.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 登录
     */
    @PostMapping("/login")
    public Result<?> login(@Valid @RequestBody LoginRequest request) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, request.getUsername());
        User user = userService.getOne(wrapper);

        if (user == null || !request.getPassword().equals(user.getPassword())) {
            return Result.error("用户名或密码错误");
        }

        if (user.getStatus() == 0) {
            return Result.error("该账号已被禁用");
        }

        String token = JwtUtil.generateToken(user.getUsername());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("username", user.getUsername());
        return Result.success(data);
    }

    /**
     * 分页查询用户列表
     */
    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) Integer status) {

        Page<User> pageParam = new Page<>(page, pageSize);
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(username), User::getUsername, username);
        wrapper.like(StringUtils.hasText(phone), User::getPhone, phone);
        wrapper.eq(status != null, User::getStatus, status);
        wrapper.orderByDesc(User::getCreateTime);

        Page<User> result = userService.page(pageParam, wrapper);

        Map<String, Object> data = new HashMap<>();
        data.put("records", result.getRecords());
        data.put("total", result.getTotal());
        data.put("page", page);
        data.put("pageSize", pageSize);
        return Result.success(data);
    }

    /**
     * 新增用户
     */
    @PostMapping("/add")
    public Result<?> add(@Valid @RequestBody User user) {
        // 检查用户名唯一性
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, user.getUsername());
        if (userService.count(wrapper) > 0) {
            return Result.error("用户名已存在");
        }
        userService.save(user);
        return Result.success();
    }

    /**
     * 编辑用户
     */
    @PutMapping("/update")
    public Result<?> update(@RequestBody User user) {
        if (user.getId() == null) {
            return Result.error("用户ID不能为空");
        }

        // 检查用户名唯一性（排除自身）
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, user.getUsername());
        wrapper.ne(User::getId, user.getId());
        if (userService.count(wrapper) > 0) {
            return Result.error("用户名已存在");
        }

        // 如果密码为空，则不更新密码
        if (!StringUtils.hasText(user.getPassword())) {
            LambdaUpdateWrapper<User> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(User::getId, user.getId());
            updateWrapper.set(User::getUsername, user.getUsername());
            updateWrapper.set(User::getPhone, user.getPhone());
            updateWrapper.set(User::getStatus, user.getStatus());
            userService.update(updateWrapper);
        } else {
            userService.updateById(user);
        }
        return Result.success();
    }

    /**
     * 单条删除
     */
    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        userService.removeById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @PostMapping("/deleteBatch")
    public Result<?> deleteBatch(@Valid @RequestBody BatchDeleteRequest request) {
        userService.removeByIds(request.getIds());
        return Result.success();
    }
}
