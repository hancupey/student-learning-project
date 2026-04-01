package com.hancu.student.learning.biz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hancu.student.learning.biz.entity.Subject;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface SubjectMapper extends BaseMapper<Subject> {
    List<Subject> selectAll();
}
