package com.hancu.student.learning.biz.dto.subject;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class SubjectCreateDTO {

    @NotBlank(message = "学科编码不能为空")
    @Size(max = 20, message = "学科编码长度不能超过20个字符")
    private String subjectCode;

    @NotBlank(message = "学科名称不能为空")
    @Size(max = 50, message = "学科名称长度不能超过50个字符")
    private String subjectName;

    public String getSubjectCode() {
        return subjectCode;
    }

    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }
}
