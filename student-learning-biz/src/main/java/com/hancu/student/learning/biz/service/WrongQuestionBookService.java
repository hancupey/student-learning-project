package com.hancu.student.learning.biz.service;

import com.hancu.student.learning.biz.mapper.WrongQuestionBookMapper;
import com.hancu.student.learning.biz.entity.WrongQuestionBook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class WrongQuestionBookService {

    @Autowired
    private WrongQuestionBookMapper wrongQuestionBookMapper;

    public List<WrongQuestionBook> findByStudentId(Long studentId) {
        return wrongQuestionBookMapper.selectByStudentId(studentId);
    }

    public void addWrongQuestion(Long studentId, Long questionId) {
        // 检查是否已经存在
        WrongQuestionBook existing = wrongQuestionBookMapper.selectByStudentAndQuestion(studentId, questionId);
        if (existing != null) {
            // 更新错题信息
            existing.setLatestWrongTime(new Date());
            existing.setWrongCount(existing.getWrongCount() + 1);
            existing.setUpdatedAt(new Date());
            wrongQuestionBookMapper.updateById(existing);
        } else {
            // 创建新的错题记录
            WrongQuestionBook wrongQuestion = new WrongQuestionBook();
            wrongQuestion.setStudentId(studentId);
            wrongQuestion.setQuestionId(questionId);
            wrongQuestion.setFirstWrongTime(new Date());
            wrongQuestion.setLatestWrongTime(new Date());
            wrongQuestion.setWrongCount(1);
            wrongQuestion.setMastered(0);
            wrongQuestion.setCreatedAt(new Date());
            wrongQuestion.setUpdatedAt(new Date());
            wrongQuestionBookMapper.insert(wrongQuestion);
        }
    }

    public void updateMastered(Long id, Integer mastered) {
        wrongQuestionBookMapper.updateMastered(id, mastered);
    }
}
