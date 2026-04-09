package com.example.controller;

import com.example.common.Result;
import com.example.entity.Account;
import com.example.entity.Admin;
import com.example.entity.User;
import com.example.exception.CustomerException;
import com.example.service.AdminService;
import com.example.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
public class WebController {
    @Resource
    AdminService adminService;
    @Resource
    UserService userService;
    //get请求接口+路径
    @GetMapping("/hello")
    public Result hello() {
        //HashMap<Object, Object> map = new HashMap<>();
        int a = 1/0;
        return Result.success("hello");
    }
    @GetMapping("/admin")
    public Result admin(String name) {
        String admin =  adminService.admin(name);
        return Result.success(admin);
    }

    @PostMapping("/login")
    public Result login(@RequestBody Account account ) {
        Account dbAccount =null;
        if ("ADMIN".equals(account.getRole())) {
            dbAccount =  adminService.login(account);
        }else if ("USER".equals(account.getRole())) {
            dbAccount =  userService.login(account);
        }else{
            throw new CustomerException("非法的身份请求");
        }
        return Result.success(dbAccount);
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user ) {
        userService.register(user);
        return Result.success();
    }
    @PostMapping("/updatePassword")
    public Result updatePassword(@RequestBody Account account) {
        if ("ADMIN".equals(account.getRole())) {
            adminService.updatePassword(account);
        }else if ("USER".equals(account.getRole())) {
            userService.updatePassword(account);
        }

        return Result.success();
    }

}
