package com.hancu.student.learning.biz.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("student_profile")
public class StudentProfile {
    private Long userId;
    private String studentNo;
    private Long classId;
    private Integer enrollYear;
    private Date createdAt;
    private Date updatedAt;
}
