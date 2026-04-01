package com.hancu.student.learning.biz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hancu.student.learning.biz.entity.QuestionAnswer;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface QuestionAnswerMapper extends BaseMapper<QuestionAnswer> {
    QuestionAnswer selectByQuestionId(Long questionId);
}
