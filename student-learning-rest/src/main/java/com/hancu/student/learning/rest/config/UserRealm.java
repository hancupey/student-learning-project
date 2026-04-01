package com.hancu.student.learning.rest.config;

import com.hancu.student.learning.biz.entity.SysUser;
import com.hancu.student.learning.biz.mapper.SysUserMapper;
import com.hancu.student.learning.biz.service.SysUserService;
import com.hancu.student.learning.common.util.JwtUtils;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

public class UserRealm extends AuthorizingRealm {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private JwtUtils jwtUtils;

    /**
     * 必须重写此方法，标识该Realm支持JWT Token或UsernamePasswordToken
     */
    @Override
    public boolean supports(AuthenticationToken token) {
        return token instanceof JwtToken || token instanceof UsernamePasswordToken;
    }

    /**
     * 授权（验证权限时调用）
     */
    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        String username = (String) principals.getPrimaryPrincipal();
        SysUser user = sysUserMapper.selectByUsername(username);
        
        SimpleAuthorizationInfo info = new SimpleAuthorizationInfo();
        Set<String> roles = new HashSet<>();
        if (user != null && user.getRole() != null) {
            roles.add(user.getRole());
        }
        info.setRoles(roles);
        return info;
    }

    /**
     * 认证（登录时调用）
     */
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken token) throws AuthenticationException {
        // 处理JWT Token认证
        if (token instanceof JwtToken) {
            return doJwtAuthentication((JwtToken) token);
        }
        
        // 处理用户名密码认证
        if (token instanceof UsernamePasswordToken) {
            return doUsernamePasswordAuthentication((UsernamePasswordToken) token);
        }
        
        return null;
    }
    
    /**
     * JWT Token认证
     */
    private AuthenticationInfo doJwtAuthentication(JwtToken token) throws AuthenticationException {
        String jwtToken = (String) token.getPrincipal();
        
        // 验证token是否有效
        if (jwtUtils.isTokenExpired(jwtToken)) {
            throw new AuthenticationException("Token已过期");
        }
        
        String username = jwtUtils.getUsernameFromToken(jwtToken);
        if (username == null) {
            throw new AuthenticationException("Token无效");
        }
        
        SysUser user = sysUserMapper.selectByUsername(username);
        if (user == null) {
            throw new UnknownAccountException("用户不存在");
        }
        
        if (user.getStatus() == null || user.getStatus() != 1) {
            throw new LockedAccountException("账号已被锁定");
        }
        
        return new SimpleAuthenticationInfo(username, jwtToken, getName());
    }
    
    /**
     * 用户名密码认证
     */
    private AuthenticationInfo doUsernamePasswordAuthentication(UsernamePasswordToken token) throws AuthenticationException {
        String username = token.getUsername();
        String password = new String(token.getPassword());
        
        SysUser user = sysUserMapper.selectByUsername(username);
        if (user == null) {
            throw new UnknownAccountException("用户不存在");
        }
        
        if (user.getStatus() == null || user.getStatus() != 1) {
            throw new LockedAccountException("账号已被锁定");
        }
        
        // 验证密码
        if (!sysUserService.verifyPassword(password, user.getPasswordHash())) {
            throw new IncorrectCredentialsException("密码错误");
        }
        
        return new SimpleAuthenticationInfo(username, password, getName());
    }
}
