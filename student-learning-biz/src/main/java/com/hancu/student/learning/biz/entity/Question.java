package com.hancu.student.learning.biz.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("question")
public class Question {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long subjectId;
    private Long kpId;
    private String questionType;
    private String stem;
    private String analysis;
    private Integer difficulty;
    private Double score;
    private String source;
    private Integer status;
    private Long createdBy;
    private Date createdAt;
    private Date updatedAt;
}
