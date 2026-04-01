package com.hancu.student.learning.rest.config;

import org.apache.shiro.authc.AuthenticationToken;

/**
 * JWT Token类，用于Shiro认证
 */
public class JwtToken implements AuthenticationToken {

    private String token;

    public JwtToken(String token) {
        this.token = token;
    }

    @Override
    public Object getPrincipal() {
        return token;
    }

    @Override
    public Object getCredentials() {
        return token;
    }
}
