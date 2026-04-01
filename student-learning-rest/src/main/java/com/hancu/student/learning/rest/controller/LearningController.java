package com.hancu.student.learning.rest.controller;

import com.hancu.student.learning.biz.entity.LearningSession;
import com.hancu.student.learning.biz.entity.WrongQuestionBook;
import com.hancu.student.learning.biz.service.LearningSessionService;
import com.hancu.student.learning.biz.service.WrongQuestionBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 学习功能控制器
 * 提供学习会话管理、错题本管理等学生学习相关接口
 */
@RestController
@RequestMapping("/api")
public class LearningController {

    @Autowired
    private LearningSessionService learningSessionService;

    @Autowired
    private WrongQuestionBookService wrongQuestionBookService;

    /**
     * 获取学生的学习会话列表
     * @param studentId 学生ID
     * @return 学习会话列表
     */
    @GetMapping("/student/learning-sessions")
    public List<LearningSession> getLearningSessions(@RequestParam Long studentId) {
        return learningSessionService.findByStudentId(studentId);
    }

    /**
     * 创建学习会话
     * @param session 学习会话信息
     */
    @PostMapping("/student/learning-sessions")
    public void createLearningSession(@RequestBody LearningSession session) {
        learningSessionService.create(session);
    }

    /**
     * 完成学习会话
     * @param id 会话ID
     * @param request 完成信息（totalQuestions, correctCount）
     */
    @PutMapping("/student/learning-sessions/{id}/complete")
    public void completeLearningSession(@PathVariable Long id, @RequestBody Map<String, Integer> request) {
        int totalQuestions = request.get("totalQuestions");
        int correctCount = request.get("correctCount");
        learningSessionService.completeSession(id, totalQuestions, correctCount);
    }

    /**
     * 获取学生的错题本列表
     * @param studentId 学生ID
     * @return 错题列表
     */
    @GetMapping("/student/wrong-questions")
    public List<WrongQuestionBook> getWrongQuestions(@RequestParam Long studentId) {
        return wrongQuestionBookService.findByStudentId(studentId);
    }

    /**
     * 添加错题到错题本
     * @param request 错题信息（studentId, questionId）
     */
    @PostMapping("/student/wrong-questions")
    public void addWrongQuestion(@RequestBody Map<String, Long> request) {
        Long studentId = request.get("studentId");
        Long questionId = request.get("questionId");
        wrongQuestionBookService.addWrongQuestion(studentId, questionId);
    }

    /**
     * 更新错题掌握状态
     * @param id 错题记录ID
     * @param request 掌握状态（mastered: 0-未掌握, 1-已掌握）
     */
    @PutMapping("/student/wrong-questions/{id}/mastered")
    public void updateMastered(@PathVariable Long id, @RequestBody Map<String, Integer> request) {
        Integer mastered = request.get("mastered");
        wrongQuestionBookService.updateMastered(id, mastered);
    }
}