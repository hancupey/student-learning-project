package com.hancu.student.learning.biz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hancu.student.learning.biz.entity.KnowledgePoint;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface KnowledgePointMapper extends BaseMapper<KnowledgePoint> {
    List<KnowledgePoint> selectBySubjectId(Long subjectId);
    List<KnowledgePoint> selectByParentId(Long parentId);
}
