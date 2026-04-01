package com.hancu.student.learning.biz.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("subject")
public class Subject {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String subjectCode;
    private String subjectName;
    private Integer status;
    private Date createdAt;
    private Date updatedAt;
}
