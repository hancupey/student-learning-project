package com.hancu.student.learning.biz.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("question_answer")
public class QuestionAnswer {
    private Long questionId;
    private String answerText;
    private Date createdAt;
    private Date updatedAt;
}
