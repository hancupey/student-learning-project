package com.hancu.student.learning.biz.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("paper")
public class Paper {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String paperCode;
    private String paperName;
    private Long subjectId;
    private Double totalScore;
    private Integer durationMin;
    private Integer status;
    private Long createdBy;
    private Date createdAt;
    private Date updatedAt;
}
