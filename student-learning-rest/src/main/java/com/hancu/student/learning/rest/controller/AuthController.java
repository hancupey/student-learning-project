package com.hancu.student.learning.rest.controller;

import com.hancu.student.learning.biz.entity.SysUser;
import com.hancu.student.learning.biz.service.SysUserService;
import com.hancu.student.learning.common.util.JwtUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 用户认证控制器
 * 提供登录、注册、登出等认证相关接口
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private JwtUtils jwtUtils;

    /**
     * 用户登录
     * @param request 登录请求，包含username和password
     * @return 包含token、role、realName、username的响应
     */
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");

        Subject subject = SecurityUtils.getSubject();
        UsernamePasswordToken token = new UsernamePasswordToken(username, password);
        subject.login(token);

        SysUser user = sysUserService.findByUsername(username);
        String role = user.getRole();
        String jwtToken = jwtUtils.generateToken(username, role);

        Map<String, Object> response = new HashMap<>();
        response.put("token", jwtToken);
        response.put("role", role);
        response.put("realName", user.getRealName());
        response.put("username", user.getUsername());
        return response;
    }

    /**
     * 用户注册
     * @param user 用户信息
     * @return 注册成功消息
     */
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody SysUser user) {
        String encryptedPassword = org.springframework.util.DigestUtils.md5DigestAsHex(user.getPasswordHash().getBytes());
        user.setPasswordHash(encryptedPassword);
        user.setStatus(1);
        user.setCreatedAt(new Date());
        user.setUpdatedAt(new Date());

        sysUserService.register(user);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "User registered successfully");
        return response;
    }

    /**
     * 用户登出
     * @return 登出成功消息
     */
    @PostMapping("/logout")
    public Map<String, Object> logout() {
        Subject subject = SecurityUtils.getSubject();
        subject.logout();
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Logout successful");
        return response;
    }
}