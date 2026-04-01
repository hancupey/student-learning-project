package com.hancu.student.learning.biz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hancu.student.learning.biz.entity.QuestionOption;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface QuestionOptionMapper extends BaseMapper<QuestionOption> {
    List<QuestionOption> selectByQuestionId(Long questionId);
    int deleteByQuestionId(Long questionId);
}
