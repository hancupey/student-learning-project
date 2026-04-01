package com.hancu.student.learning.rest.controller;

import com.hancu.student.learning.biz.dto.paper.PaperCreateDTO;
import com.hancu.student.learning.biz.dto.paper.PaperGenerateDTO;
import com.hancu.student.learning.biz.entity.Paper;
import com.hancu.student.learning.biz.service.PaperService;
import com.hancu.student.learning.common.exception.Result;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PaperController {

    @Autowired
    private PaperService paperService;

    @GetMapping("/papers")
    public Result<List<Paper>> getPapers() {
        return Result.success(paperService.findAll());
    }

    @GetMapping("/papers/{id}")
    public Result<Map<String, Object>> getPaperDetail(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        result.put("paper", paperService.findById(id));
        result.put("questions", paperService.findQuestionsByPaperId(id));
        return Result.success(result);
    }

    @PostMapping("/admin/papers")
    public Result<String> createPaper(@Valid @RequestBody PaperCreateDTO dto) {
        Paper paper = new Paper();
        paper.setPaperCode(dto.getPaperCode());
        paper.setPaperName(dto.getPaperName());
        paper.setSubjectId(dto.getSubjectId());
        paper.setTotalScore(dto.getTotalScore() != null ? dto.getTotalScore() : 100.0);
        paper.setDurationMin(dto.getDurationMin() != null ? dto.getDurationMin() : 90);
        
        paperService.create(paper, null);
        return Result.success("试卷创建成功");
    }

    @PutMapping("/admin/papers/{id}")
    public Result<String> updatePaper(@PathVariable Long id, @Valid @RequestBody PaperCreateDTO dto) {
        Paper paper = new Paper();
        paper.setId(id);
        paper.setPaperCode(dto.getPaperCode());
        paper.setPaperName(dto.getPaperName());
        paper.setSubjectId(dto.getSubjectId());
        paper.setTotalScore(dto.getTotalScore() != null ? dto.getTotalScore() : 100.0);
        paper.setDurationMin(dto.getDurationMin() != null ? dto.getDurationMin() : 90);
        
        paperService.update(paper, null);
        return Result.success("试卷更新成功");
    }

    @DeleteMapping("/admin/papers/{id}")
    public Result<String> deletePaper(@PathVariable Long id) {
        paperService.delete(id);
        return Result.success("试卷删除成功");
    }

    @PostMapping("/admin/papers/generate/knowledge-point")
    public Result<Paper> generatePaperByKnowledgePoint(@Valid @RequestBody PaperGenerateDTO dto) {
        Paper paper = paperService.generatePaperByKnowledgePoint(
                dto.getPaperName(),
                dto.getSubjectId(),
                dto.getKnowledgePointIds(),
                dto.getQuestionCount() != null ? dto.getQuestionCount() : 10,
                1L
        );
        return Result.success("试卷生成成功", paper);
    }

    @PostMapping("/admin/papers/generate/grade")
    public Result<Paper> generatePaperByGrade(@Valid @RequestBody PaperGenerateDTO dto) {
        Paper paper = paperService.generatePaperByGrade(
                dto.getPaperName(),
                dto.getSubjectId(),
                1,
                dto.getQuestionCount() != null ? dto.getQuestionCount() : 10,
                1L
        );
        return Result.success("试卷生成成功", paper);
    }
}
