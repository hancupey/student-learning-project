package com.hancu.student.learning.biz.service;

import com.hancu.student.learning.biz.mapper.SubjectMapper;
import com.hancu.student.learning.biz.entity.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class SubjectService {

    @Autowired
    private SubjectMapper subjectMapper;

    public List<Subject> findAll() {
        return subjectMapper.selectAll();
    }

    public Subject findById(Long id) {
        return subjectMapper.selectById(id);
    }

    public void create(Subject subject) {
        subject.setStatus(1);
        subject.setCreatedAt(new Date());
        subject.setUpdatedAt(new Date());
        subjectMapper.insert(subject);
    }

    public void update(Subject subject) {
        subject.setUpdatedAt(new Date());
        subjectMapper.updateById(subject);
    }

    public void delete(Long id) {
        subjectMapper.deleteById(id);
    }
}
