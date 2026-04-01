package com.hancu.student.learning.biz.dto.paper;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;

public class PaperCreateDTO {

    @Size(max = 50, message = "试卷编码长度不能超过50个字符")
    private String paperCode;

    @NotBlank(message = "试卷名称不能为空")
    @Size(max = 100, message = "试卷名称长度不能超过100个字符")
    private String paperName;

    @NotNull(message = "学科ID不能为空")
    private Long subjectId;

    @Positive(message = "总分必须为正数")
    private Double totalScore = 100.0;

    @Positive(message = "时长必须为正数")
    private Integer durationMin = 90;

    public String getPaperCode() {
        return paperCode;
    }

    public void setPaperCode(String paperCode) {
        this.paperCode = paperCode;
    }

    public String getPaperName() {
        return paperName;
    }

    public void setPaperName(String paperName) {
        this.paperName = paperName;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }

    public Double getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(Double totalScore) {
        this.totalScore = totalScore;
    }

    public Integer getDurationMin() {
        return durationMin;
    }

    public void setDurationMin(Integer durationMin) {
        this.durationMin = durationMin;
    }
}
