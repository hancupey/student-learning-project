package com.hancu.student.learning.rest.controller;

import com.hancu.student.learning.biz.dto.user.UserCreateDTO;
import com.hancu.student.learning.biz.dto.user.UserUpdateDTO;
import com.hancu.student.learning.biz.entity.SysUser;
import com.hancu.student.learning.biz.service.SysUserService;
import com.hancu.student.learning.common.exception.Result;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理控制器
 * 提供用户的增删改查等管理接口
 */
@RestController
@RequestMapping("/api/admin/users")
public class UserController {

    @Autowired
    private SysUserService sysUserService;

    /**
     * 获取用户列表
     * @return 用户列表
     */
    @GetMapping
    public Result<List<SysUser>> getUserList() {
        List<SysUser> users = sysUserService.findAll();
        return Result.success(users);
    }

    /**
     * 根据ID获取用户信息
     * @param id 用户ID
     * @return 用户信息
     */
    @GetMapping("/{id}")
    public Result<SysUser> getUserById(@PathVariable Long id) {
        SysUser user = sysUserService.findById(id);
        if (user == null) {
            return Result.notFound("用户不存在");
        }
        return Result.success(user);
    }

    /**
     * 创建新用户
     * @param dto 用户信息
     * @return 创建的用户
     */
    @PostMapping
    public Result<SysUser> createUser(@Valid @RequestBody UserCreateDTO dto) {
        SysUser user = new SysUser();
        user.setUsername(dto.getUsername());
        user.setPasswordHash(dto.getPassword());
        user.setRealName(dto.getRealName());
        user.setRole(dto.getRole());
        user.setPhone(dto.getPhone());
        user.setEmail(dto.getEmail());
        
        sysUserService.register(user);
        return Result.success("用户创建成功", user);
    }

    /**
     * 更新用户信息
     * @param id 用户ID
     * @param dto 更新的用户信息
     * @return 更新后的用户
     */
    @PutMapping("/{id}")
    public Result<SysUser> updateUser(@PathVariable Long id, @Valid @RequestBody UserUpdateDTO dto) {
        SysUser user = sysUserService.findById(id);
        if (user == null) {
            return Result.notFound("用户不存在");
        }
        
        if (dto.getUsername() != null) {
            user.setUsername(dto.getUsername());
        }
        if (dto.getRealName() != null) {
            user.setRealName(dto.getRealName());
        }
        if (dto.getRole() != null) {
            user.setRole(dto.getRole());
        }
        if (dto.getPhone() != null) {
            user.setPhone(dto.getPhone());
        }
        if (dto.getEmail() != null) {
            user.setEmail(dto.getEmail());
        }
        if (dto.getStatus() != null) {
            user.setStatus(dto.getStatus());
        }
        
        sysUserService.update(user);
        return Result.success("用户信息更新成功", user);
    }

    /**
     * 删除用户
     * @param id 用户ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteUser(@PathVariable Long id) {
        SysUser user = sysUserService.findById(id);
        if (user == null) {
            return Result.notFound("用户不存在");
        }
        
        sysUserService.delete(id);
        return Result.success("用户删除成功");
    }
}
