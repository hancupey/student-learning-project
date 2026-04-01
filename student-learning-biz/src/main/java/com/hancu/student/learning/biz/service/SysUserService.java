package com.hancu.student.learning.biz.service;

import com.hancu.student.learning.biz.mapper.SysUserMapper;
import com.hancu.student.learning.biz.entity.SysUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.Date;
import java.util.List;

@Service
public class SysUserService {

    @Autowired
    private SysUserMapper sysUserMapper;

    public SysUser findByUsername(String username) {
        return sysUserMapper.selectByUsername(username);
    }

    public SysUser findById(Long id) {
        return sysUserMapper.selectById(id);
    }

    public List<SysUser> findAll() {
        return sysUserMapper.selectList(null);
    }

    public void register(SysUser user) {
        String encryptedPassword = DigestUtils.md5DigestAsHex(user.getPasswordHash().getBytes());
        user.setPasswordHash(encryptedPassword);
        user.setStatus(1);
        user.setCreatedAt(new Date());
        user.setUpdatedAt(new Date());
        sysUserMapper.insert(user);
    }

    public void update(SysUser user) {
        user.setUpdatedAt(new Date());
        sysUserMapper.updateById(user);
    }

    public void delete(Long id) {
        sysUserMapper.deleteById(id);
    }

    public boolean verifyPassword(String rawPassword, String encodedPassword) {
        String encrypted = DigestUtils.md5DigestAsHex(rawPassword.getBytes());
        return encrypted.equals(encodedPassword);
    }
}
