package com.hancu.student.learning.biz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hancu.student.learning.biz.entity.Question;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

@Mapper
public interface QuestionMapper extends BaseMapper<Question> {
    List<Question> selectBySubjectId(Long subjectId);
    List<Question> selectByKnowledgePointId(Long kpId);
    List<Question> selectByCondition(Map<String, Object> condition);
}
