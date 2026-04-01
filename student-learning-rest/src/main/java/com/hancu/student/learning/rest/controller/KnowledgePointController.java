package com.hancu.student.learning.rest.controller;

import com.hancu.student.learning.biz.dto.knowledge.KnowledgePointCreateDTO;
import com.hancu.student.learning.biz.dto.knowledge.KnowledgePointUpdateDTO;
import com.hancu.student.learning.biz.dto.subject.SubjectCreateDTO;
import com.hancu.student.learning.biz.dto.subject.SubjectUpdateDTO;
import com.hancu.student.learning.biz.entity.Subject;
import com.hancu.student.learning.biz.entity.KnowledgePoint;
import com.hancu.student.learning.biz.service.SubjectService;
import com.hancu.student.learning.biz.service.KnowledgePointService;
import com.hancu.student.learning.common.exception.Result;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 知识点管理控制器
 * 提供学科和知识点的增删改查等接口
 */
@RestController
@RequestMapping("/api")
public class KnowledgePointController {

    @Autowired
    private SubjectService subjectService;

    @Autowired
    private KnowledgePointService knowledgePointService;

    @GetMapping("/subjects")
    public Result<List<Subject>> getSubjects() {
        return Result.success(subjectService.findAll());
    }

    @GetMapping("/subjects/{id}")
    public Result<Subject> getSubject(@PathVariable Long id) {
        Subject subject = subjectService.findById(id);
        if (subject == null) {
            return Result.notFound("学科不存在");
        }
        return Result.success(subject);
    }

    @PostMapping("/admin/subjects")
    public Result<Subject> createSubject(@Valid @RequestBody SubjectCreateDTO dto) {
        Subject subject = new Subject();
        subject.setSubjectCode(dto.getSubjectCode());
        subject.setSubjectName(dto.getSubjectName());
        
        subjectService.create(subject);
        return Result.success("学科创建成功", subject);
    }

    @PutMapping("/admin/subjects/{id}")
    public Result<Subject> updateSubject(@PathVariable Long id, @Valid @RequestBody SubjectUpdateDTO dto) {
        Subject subject = subjectService.findById(id);
        if (subject == null) {
            return Result.notFound("学科不存在");
        }
        
        if (dto.getSubjectCode() != null) {
            subject.setSubjectCode(dto.getSubjectCode());
        }
        if (dto.getSubjectName() != null) {
            subject.setSubjectName(dto.getSubjectName());
        }
        if (dto.getStatus() != null) {
            subject.setStatus(dto.getStatus());
        }
        
        subjectService.update(subject);
        return Result.success("学科更新成功", subject);
    }

    @DeleteMapping("/admin/subjects/{id}")
    public Result<String> deleteSubject(@PathVariable Long id) {
        Subject subject = subjectService.findById(id);
        if (subject == null) {
            return Result.notFound("学科不存在");
        }
        
        subjectService.delete(id);
        return Result.success("学科删除成功");
    }

    @GetMapping("/knowledge-points/subject/{subjectId}")
    public Result<List<KnowledgePoint>> getKnowledgePointsBySubject(@PathVariable Long subjectId) {
        return Result.success(knowledgePointService.findBySubjectId(subjectId));
    }

    @GetMapping("/knowledge-points/parent/{parentId}")
    public Result<List<KnowledgePoint>> getKnowledgePointsByParent(@PathVariable Long parentId) {
        return Result.success(knowledgePointService.findByParentId(parentId));
    }

    @GetMapping("/knowledge-points/{id}")
    public Result<KnowledgePoint> getKnowledgePoint(@PathVariable Long id) {
        KnowledgePoint kp = knowledgePointService.findById(id);
        if (kp == null) {
            return Result.notFound("知识点不存在");
        }
        return Result.success(kp);
    }

    @PostMapping("/admin/knowledge-points")
    public Result<KnowledgePoint> createKnowledgePoint(@Valid @RequestBody KnowledgePointCreateDTO dto) {
        KnowledgePoint kp = new KnowledgePoint();
        kp.setSubjectId(dto.getSubjectId());
        kp.setParentId(dto.getParentId());
        kp.setKpCode(dto.getKpCode());
        kp.setKpName(dto.getKpName());
        kp.setLevelNo(dto.getLevelNo() != null ? dto.getLevelNo() : 1);
        kp.setSortNo(dto.getSortNo() != null ? dto.getSortNo() : 1);
        
        knowledgePointService.create(kp);
        return Result.success("知识点创建成功", kp);
    }

    @PutMapping("/admin/knowledge-points/{id}")
    public Result<KnowledgePoint> updateKnowledgePoint(@PathVariable Long id, @Valid @RequestBody KnowledgePointUpdateDTO dto) {
        KnowledgePoint kp = knowledgePointService.findById(id);
        if (kp == null) {
            return Result.notFound("知识点不存在");
        }
        
        if (dto.getSubjectId() != null) {
            kp.setSubjectId(dto.getSubjectId());
        }
        if (dto.getParentId() != null) {
            kp.setParentId(dto.getParentId());
        }
        if (dto.getKpCode() != null) {
            kp.setKpCode(dto.getKpCode());
        }
        if (dto.getKpName() != null) {
            kp.setKpName(dto.getKpName());
        }
        if (dto.getLevelNo() != null) {
            kp.setLevelNo(dto.getLevelNo());
        }
        if (dto.getSortNo() != null) {
            kp.setSortNo(dto.getSortNo());
        }
        
        knowledgePointService.update(kp);
        return Result.success("知识点更新成功", kp);
    }

    @DeleteMapping("/admin/knowledge-points/{id}")
    public Result<String> deleteKnowledgePoint(@PathVariable Long id) {
        KnowledgePoint kp = knowledgePointService.findById(id);
        if (kp == null) {
            return Result.notFound("知识点不存在");
        }
        
        knowledgePointService.delete(id);
        return Result.success("知识点删除成功");
    }
}
