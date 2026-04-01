package com.hancu.student.learning.biz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hancu.student.learning.biz.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
    SysUser selectByUsername(String username);
}
