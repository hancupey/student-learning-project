package com.hancu.student.learning.biz.service;

import com.hancu.student.learning.biz.mapper.LearningSessionMapper;
import com.hancu.student.learning.biz.entity.LearningSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class LearningSessionService {

    @Autowired
    private LearningSessionMapper learningSessionMapper;

    public List<LearningSession> findByStudentId(Long studentId) {
        return learningSessionMapper.selectByStudentId(studentId);
    }

    public void create(LearningSession session) {
        session.setCreatedAt(new Date());
        learningSessionMapper.insert(session);
    }

    public void update(LearningSession session) {
        learningSessionMapper.updateById(session);
    }

    public void completeSession(Long sessionId, int totalQuestions, int correctCount) {
        LearningSession session = new LearningSession();
        session.setId(sessionId);
        session.setEndedAt(new Date());
        session.setTotalQuestions(totalQuestions);
        session.setCorrectCount(correctCount);
        session.setAccuracyRate((double) correctCount / totalQuestions * 100);
        learningSessionMapper.updateById(session);
    }
}
