package com.hancu.student.learning.biz.service;

import com.hancu.student.learning.biz.mapper.QuestionMapper;
import com.hancu.student.learning.biz.mapper.QuestionOptionMapper;
import com.hancu.student.learning.biz.mapper.QuestionAnswerMapper;
import com.hancu.student.learning.biz.entity.Question;
import com.hancu.student.learning.biz.entity.QuestionOption;
import com.hancu.student.learning.biz.entity.QuestionAnswer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class QuestionService {

    @Autowired
    private QuestionMapper questionMapper;

    @Autowired
    private QuestionOptionMapper questionOptionMapper;

    @Autowired
    private QuestionAnswerMapper questionAnswerMapper;

    public List<Question> findBySubjectId(Long subjectId) {
        return questionMapper.selectBySubjectId(subjectId);
    }

    public List<Question> findByKnowledgePointId(Long kpId) {
        return questionMapper.selectByKnowledgePointId(kpId);
    }

    public List<Question> findByCondition(Map<String, Object> condition) {
        return questionMapper.selectByCondition(condition);
    }

    public Question findById(Long id) {
        return questionMapper.selectById(id);
    }

    @Transactional
    public void create(Question question, List<QuestionOption> options, QuestionAnswer answer) {
        // 创建题目
        question.setStatus(1);
        question.setCreatedAt(new Date());
        question.setUpdatedAt(new Date());
        questionMapper.insert(question);

        // 创建选项
        for (QuestionOption option : options) {
            option.setQuestionId(question.getId());
            option.setCreatedAt(new Date());
            questionOptionMapper.insert(option);
        }

        // 创建答案
        answer.setQuestionId(question.getId());
        answer.setCreatedAt(new Date());
        answer.setUpdatedAt(new Date());
        questionAnswerMapper.insert(answer);
    }

    @Transactional
    public void update(Question question, List<QuestionOption> options, QuestionAnswer answer) {
        // 更新题目
        question.setUpdatedAt(new Date());
        questionMapper.updateById(question);

        // 删除旧选项并创建新选项
        questionOptionMapper.deleteByQuestionId(question.getId());
        for (QuestionOption option : options) {
            option.setQuestionId(question.getId());
            option.setCreatedAt(new Date());
            questionOptionMapper.insert(option);
        }

        // 更新答案
        answer.setQuestionId(question.getId());
        answer.setUpdatedAt(new Date());
        QuestionAnswer existingAnswer = questionAnswerMapper.selectByQuestionId(question.getId());
        if (existingAnswer != null) {
            questionAnswerMapper.updateById(answer);
        } else {
            answer.setCreatedAt(new Date());
            questionAnswerMapper.insert(answer);
        }
    }

    @Transactional
    public void delete(Long id) {
        // 删除题目
        questionMapper.deleteById(id);
        // 删除选项
        questionOptionMapper.deleteByQuestionId(id);
        // 删除答案
        questionAnswerMapper.deleteById(id);
    }

    public List<QuestionOption> findOptionsByQuestionId(Long questionId) {
        return questionOptionMapper.selectByQuestionId(questionId);
    }

    public QuestionAnswer findAnswerByQuestionId(Long questionId) {
        return questionAnswerMapper.selectByQuestionId(questionId);
    }
}
