package com.hancu.student.learning.biz.service;

import com.hancu.student.learning.biz.mapper.KnowledgePointMapper;
import com.hancu.student.learning.biz.entity.KnowledgePoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class KnowledgePointService {

    @Autowired
    private KnowledgePointMapper knowledgePointMapper;

    public List<KnowledgePoint> findBySubjectId(Long subjectId) {
        return knowledgePointMapper.selectBySubjectId(subjectId);
    }

    public List<KnowledgePoint> findByParentId(Long parentId) {
        return knowledgePointMapper.selectByParentId(parentId);
    }

    public KnowledgePoint findById(Long id) {
        return knowledgePointMapper.selectById(id);
    }

    public void create(KnowledgePoint knowledgePoint) {
        knowledgePoint.setCreatedAt(new Date());
        knowledgePoint.setUpdatedAt(new Date());
        knowledgePointMapper.insert(knowledgePoint);
    }

    public void update(KnowledgePoint knowledgePoint) {
        knowledgePoint.setUpdatedAt(new Date());
        knowledgePointMapper.updateById(knowledgePoint);
    }

    public void delete(Long id) {
        knowledgePointMapper.deleteById(id);
    }
}
