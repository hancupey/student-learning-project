package com.hancu.student.learning.biz.service;

import com.hancu.student.learning.biz.mapper.PaperMapper;
import com.hancu.student.learning.biz.mapper.PaperQuestionMapper;
import com.hancu.student.learning.biz.mapper.QuestionMapper;
import com.hancu.student.learning.biz.entity.Paper;
import com.hancu.student.learning.biz.entity.PaperQuestion;
import com.hancu.student.learning.biz.entity.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Service
public class PaperService {

    @Autowired
    private PaperMapper paperMapper;

    @Autowired
    private PaperQuestionMapper paperQuestionMapper;

    @Autowired
    private QuestionMapper questionMapper;

    public List<Paper> findAll() {
        return paperMapper.selectAll();
    }

    public Paper findById(Long id) {
        return paperMapper.selectById(id);
    }

    public List<PaperQuestion> findQuestionsByPaperId(Long paperId) {
        return paperQuestionMapper.selectByPaperId(paperId);
    }

    @Transactional
    public void create(Paper paper, List<PaperQuestion> questions) {
        // 创建试卷
        paper.setStatus(1);
        paper.setCreatedAt(new Date());
        paper.setUpdatedAt(new Date());
        paperMapper.insert(paper);

        // 添加题目到试卷
        for (PaperQuestion pq : questions) {
            pq.setPaperId(paper.getId());
            pq.setCreatedAt(new Date());
            paperQuestionMapper.insert(pq);
        }
    }

    @Transactional
    public void update(Paper paper, List<PaperQuestion> questions) {
        // 更新试卷
        paper.setUpdatedAt(new Date());
        paperMapper.updateById(paper);

        // 删除旧题目并添加新题目
        paperQuestionMapper.deleteByPaperId(paper.getId());
        for (PaperQuestion pq : questions) {
            pq.setPaperId(paper.getId());
            pq.setCreatedAt(new Date());
            paperQuestionMapper.insert(pq);
        }
    }

    public void delete(Long id) {
        paperMapper.deleteById(id);
    }

    // 根据知识点生成试卷
    @Transactional
    public Paper generatePaperByKnowledgePoint(String paperName, Long subjectId, List<Long> kpIds, int questionCount, Long createdBy) {
        // 创建试卷
        Paper paper = new Paper();
        paper.setPaperCode("PAPER_" + System.currentTimeMillis());
        paper.setPaperName(paperName);
        paper.setSubjectId(subjectId);
        paper.setDurationMin(60); // 默认60分钟
        paper.setStatus(1);
        paper.setCreatedBy(createdBy);
        paper.setCreatedAt(new Date());
        paper.setUpdatedAt(new Date());
        paperMapper.insert(paper);

        // 根据知识点获取题目
        double totalScore = 0;
        int sortNo = 1;
        for (Long kpId : kpIds) {
            Map<String, Object> condition = new java.util.HashMap<>();
            condition.put("kpId", kpId);
            List<Question> questions = questionMapper.selectByCondition(condition);
            
            // 随机选择题目
            if (!questions.isEmpty()) {
                int count = Math.min(questionCount / kpIds.size(), questions.size());
                List<Question> selectedQuestions = selectRandomQuestions(questions, count);
                
                // 添加题目到试卷
                for (Question q : selectedQuestions) {
                    PaperQuestion pq = new PaperQuestion();
                    pq.setPaperId(paper.getId());
                    pq.setQuestionId(q.getId());
                    pq.setScore(q.getScore());
                    pq.setSortNo(sortNo++);
                    pq.setCreatedAt(new Date());
                    paperQuestionMapper.insert(pq);
                    totalScore += q.getScore();
                }
            }
        }

        // 更新试卷总分
        paper.setTotalScore(totalScore);
        paperMapper.updateById(paper);

        return paper;
    }

    // 根据年级生成试卷
    @Transactional
    public Paper generatePaperByGrade(String paperName, Long subjectId, int grade, int questionCount, Long createdBy) {
        // 这里需要根据年级映射到相应的知识点，暂时简化处理
        // 实际应用中需要建立年级与知识点的对应关系
        List<Long> kpIds = getKnowledgePointIdsByGrade(grade);
        return generatePaperByKnowledgePoint(paperName, subjectId, kpIds, questionCount, createdBy);
    }

    // 随机选择题目
    private List<Question> selectRandomQuestions(List<Question> questions, int count) {
        List<Question> result = new java.util.ArrayList<>();
        Random random = new Random();
        while (result.size() < count && !questions.isEmpty()) {
            int index = random.nextInt(questions.size());
            result.add(questions.remove(index));
        }
        return result;
    }

    // 根据年级获取知识点ID列表
    private List<Long> getKnowledgePointIdsByGrade(int grade) {
        // 这里需要根据实际情况实现年级与知识点的映射
        // 暂时返回空列表，实际应用中需要填充
        return new java.util.ArrayList<>();
    }
}
