package com.hancu.student.learning.biz.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("learning_session")
public class LearningSession {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long studentId;
    private Long subjectId;
    private String sessionType;
    private Date startedAt;
    private Date endedAt;
    private Integer totalQuestions;
    private Integer correctCount;
    private Double accuracyRate;
    private Date createdAt;
}
