package com.hancu.student.learning.biz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hancu.student.learning.biz.entity.WrongQuestionBook;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface WrongQuestionBookMapper extends BaseMapper<WrongQuestionBook> {
    List<WrongQuestionBook> selectByStudentId(Long studentId);
    WrongQuestionBook selectByStudentAndQuestion(Long studentId, Long questionId);
    int updateMastered(Long id, Integer mastered);
}
