package com.baiwang.usercrud.controller;

import com.baiwang.usercrud.entity.User;
import com.baiwang.usercrud.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * User Controller（RESTful 风格）
 *
 * 路由前缀：/api/users
 *
 * @author Summer
 * @date 2026-07-12
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    /** 查全部用户（GET /api/users） */
    @GetMapping
    public List<User> list() {
        return userService.list();
    }

    /** 按 id 查单个用户（GET /api/users/{id}） */
    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    /** 新增用户（POST /api/users） */
    @PostMapping
    public String save(@RequestBody User user) {
        boolean ok = userService.save(user);
        return ok ? "success" : "fail";
    }

    /** 修改用户（PUT /api/users/{id}） */
    @PutMapping("/{id}")
    public String update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        boolean ok = userService.updateById(user);
        return ok ? "success" : "fail";
    }

    /** 删除用户（DELETE /api/users/{id}）—— MyBatis-Plus 逻辑删除 */
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        boolean ok = userService.removeById(id);
        return ok ? "success" : "fail";
    }
}
