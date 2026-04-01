package com.hancu.student.learning.biz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hancu.student.learning.biz.entity.LearningSession;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface LearningSessionMapper extends BaseMapper<LearningSession> {
    List<LearningSession> selectByStudentId(Long studentId);
}
