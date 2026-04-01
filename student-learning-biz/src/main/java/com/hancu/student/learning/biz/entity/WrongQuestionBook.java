package com.hancu.student.learning.biz.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("wrong_question_book")
public class WrongQuestionBook {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long studentId;
    private Long questionId;
    private Date firstWrongTime;
    private Date latestWrongTime;
    private Integer wrongCount;
    private Integer mastered;
    private Date createdAt;
    private Date updatedAt;
}
