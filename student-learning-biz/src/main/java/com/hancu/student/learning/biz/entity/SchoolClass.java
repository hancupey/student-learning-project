package com.hancu.student.learning.biz.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("school_class")
public class SchoolClass {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String classCode;
    private String className;
    private Integer gradeLevel;
    private Long teacherId;
    private Integer status;
    private Date createdAt;
    private Date updatedAt;
}
