package com.hancu.student.learning.biz.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("knowledge_point")
public class KnowledgePoint {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long subjectId;
    private Long parentId;
    private String kpCode;
    private String kpName;
    private Integer levelNo;
    private Integer sortNo;
    private Date createdAt;
    private Date updatedAt;
}
