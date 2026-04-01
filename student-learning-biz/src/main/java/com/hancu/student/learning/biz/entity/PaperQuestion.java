package com.hancu.student.learning.biz.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("paper_question")
public class PaperQuestion {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long paperId;
    private Long questionId;
    private Double score;
    private Integer sortNo;
    private Date createdAt;
}
