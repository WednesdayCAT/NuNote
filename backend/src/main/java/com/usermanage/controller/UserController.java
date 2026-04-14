package com.usermanage.controller;

import com.usermanage.common.Result;
import com.usermanage.dto.*;
import com.usermanage.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest req) {
        return Result.ok(userService.login(req));
    }

    @GetMapping("/list")
    public Result<PageResult<UserListItem>> list(UserPageQuery query) {
        return Result.ok(userService.page(query));
    }

    @PostMapping("/add")
    public Result<Void> add(@Valid @RequestBody UserAddRequest req) {
        userService.add(req);
        return Result.ok("新增成功", null);
    }

    @PutMapping("/update")
    public Result<Void> update(@Valid @RequestBody UserUpdateRequest req) {
        userService.update(req);
        return Result.ok("更新成功", null);
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userService.deleteById(id);
        return Result.ok("删除成功", null);
    }

    @PostMapping("/deleteBatch")
    public Result<Void> deleteBatch(@Valid @RequestBody DeleteBatchRequest req) {
        userService.deleteBatch(req.getIds());
        return Result.ok("批量删除成功", null);
    }

    /** 编辑回显：不含密码 */
    @GetMapping("/detail/{id}")
    public Result<UserDetailResponse> detail(@PathVariable Long id) {
        UserDetailResponse d = userService.getDetail(id);
        if (d == null) {
            return Result.fail(404, "用户不存在");
        }
        return Result.ok(d);
    }
}
