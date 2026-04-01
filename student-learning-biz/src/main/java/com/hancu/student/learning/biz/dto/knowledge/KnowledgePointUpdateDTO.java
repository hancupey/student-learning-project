package com.hancu.student.learning.biz.dto.knowledge;

import javax.validation.constraints.Min;
import javax.validation.constraints.Max;
import javax.validation.constraints.Size;

public class KnowledgePointUpdateDTO {

    @Size(max = 50, message = "知识点编码长度不能超过50个字符")
    private String kpCode;

    @Size(max = 100, message = "知识点名称长度不能超过100个字符")
    private String kpName;

    private Long subjectId;

    private Long parentId;

    @Min(value = 1, message = "层级最小为1")
    @Max(value = 5, message = "层级最大为5")
    private Integer levelNo;

    @Min(value = 1, message = "排序号最小为1")
    private Integer sortNo;

    public String getKpCode() {
        return kpCode;
    }

    public void setKpCode(String kpCode) {
        this.kpCode = kpCode;
    }

    public String getKpName() {
        return kpName;
    }

    public void setKpName(String kpName) {
        this.kpName = kpName;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public Integer getLevelNo() {
        return levelNo;
    }

    public void setLevelNo(Integer levelNo) {
        this.levelNo = levelNo;
    }

    public Integer getSortNo() {
        return sortNo;
    }

    public void setSortNo(Integer sortNo) {
        this.sortNo = sortNo;
    }
}
