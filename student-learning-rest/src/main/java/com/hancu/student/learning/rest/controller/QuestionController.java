package com.hancu.student.learning.rest.controller;

import com.hancu.student.learning.biz.dto.question.QuestionCreateDTO;
import com.hancu.student.learning.biz.entity.Question;
import com.hancu.student.learning.biz.entity.QuestionOption;
import com.hancu.student.learning.biz.entity.QuestionAnswer;
import com.hancu.student.learning.biz.service.QuestionService;
import com.hancu.student.learning.common.exception.Result;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/questions/subject/{subjectId}")
    public Result<List<Question>> getQuestionsBySubject(@PathVariable Long subjectId) {
        return Result.success(questionService.findBySubjectId(subjectId));
    }

    @GetMapping("/questions/knowledge-point/{kpId}")
    public Result<List<Question>> getQuestionsByKnowledgePoint(@PathVariable Long kpId) {
        return Result.success(questionService.findByKnowledgePointId(kpId));
    }

    @PostMapping("/questions/condition")
    public Result<List<Question>> getQuestionsByCondition(@RequestBody Map<String, Object> condition) {
        return Result.success(questionService.findByCondition(condition));
    }

    @GetMapping("/questions/{id}")
    public Result<Map<String, Object>> getQuestionDetail(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        result.put("question", questionService.findById(id));
        result.put("options", questionService.findOptionsByQuestionId(id));
        result.put("answer", questionService.findAnswerByQuestionId(id));
        return Result.success(result);
    }

    @PostMapping("/admin/questions")
    public Result<String> createQuestion(@Valid @RequestBody QuestionCreateDTO dto) {
        Question question = new Question();
        question.setSubjectId(dto.getSubjectId());
        question.setKpId(dto.getKnowledgePointId());
        question.setQuestionType(dto.getQuestionType());
        question.setStem(dto.getQuestionContent());
        question.setAnalysis(dto.getExplanation());
        question.setDifficulty(dto.getDifficulty() != null ? dto.getDifficulty() : 3);
        question.setScore(dto.getScore() != null ? dto.getScore() : 5.0);

        List<QuestionOption> options = new ArrayList<>();
        if (dto.getOptionA() != null && !dto.getOptionA().isEmpty()) {
            QuestionOption optionA = new QuestionOption();
            optionA.setOptionLabel("A");
            optionA.setOptionContent(dto.getOptionA());
            options.add(optionA);
        }
        if (dto.getOptionB() != null && !dto.getOptionB().isEmpty()) {
            QuestionOption optionB = new QuestionOption();
            optionB.setOptionLabel("B");
            optionB.setOptionContent(dto.getOptionB());
            options.add(optionB);
        }
        if (dto.getOptionC() != null && !dto.getOptionC().isEmpty()) {
            QuestionOption optionC = new QuestionOption();
            optionC.setOptionLabel("C");
            optionC.setOptionContent(dto.getOptionC());
            options.add(optionC);
        }
        if (dto.getOptionD() != null && !dto.getOptionD().isEmpty()) {
            QuestionOption optionD = new QuestionOption();
            optionD.setOptionLabel("D");
            optionD.setOptionContent(dto.getOptionD());
            options.add(optionD);
        }

        QuestionAnswer answer = new QuestionAnswer();
        answer.setAnswerText(dto.getCorrectAnswer());

        questionService.create(question, options, answer);
        return Result.success("题目创建成功");
    }

    @PutMapping("/admin/questions/{id}")
    public Result<String> updateQuestion(@PathVariable Long id, @Valid @RequestBody QuestionCreateDTO dto) {
        Question question = new Question();
        question.setId(id);
        question.setSubjectId(dto.getSubjectId());
        question.setKpId(dto.getKnowledgePointId());
        question.setQuestionType(dto.getQuestionType());
        question.setStem(dto.getQuestionContent());
        question.setAnalysis(dto.getExplanation());
        question.setDifficulty(dto.getDifficulty() != null ? dto.getDifficulty() : 3);
        question.setScore(dto.getScore() != null ? dto.getScore() : 5.0);

        List<QuestionOption> options = new ArrayList<>();
        if (dto.getOptionA() != null && !dto.getOptionA().isEmpty()) {
            QuestionOption optionA = new QuestionOption();
            optionA.setOptionLabel("A");
            optionA.setOptionContent(dto.getOptionA());
            options.add(optionA);
        }
        if (dto.getOptionB() != null && !dto.getOptionB().isEmpty()) {
            QuestionOption optionB = new QuestionOption();
            optionB.setOptionLabel("B");
            optionB.setOptionContent(dto.getOptionB());
            options.add(optionB);
        }
        if (dto.getOptionC() != null && !dto.getOptionC().isEmpty()) {
            QuestionOption optionC = new QuestionOption();
            optionC.setOptionLabel("C");
            optionC.setOptionContent(dto.getOptionC());
            options.add(optionC);
        }
        if (dto.getOptionD() != null && !dto.getOptionD().isEmpty()) {
            QuestionOption optionD = new QuestionOption();
            optionD.setOptionLabel("D");
            optionD.setOptionContent(dto.getOptionD());
            options.add(optionD);
        }

        QuestionAnswer answer = new QuestionAnswer();
        answer.setAnswerText(dto.getCorrectAnswer());

        questionService.update(question, options, answer);
        return Result.success("题目更新成功");
    }

    @DeleteMapping("/admin/questions/{id}")
    public Result<String> deleteQuestion(@PathVariable Long id) {
        questionService.delete(id);
        return Result.success("题目删除成功");
    }
}
