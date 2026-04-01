package com.hancu.student.learning.biz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hancu.student.learning.biz.entity.PaperQuestion;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PaperQuestionMapper extends BaseMapper<PaperQuestion> {
    List<PaperQuestion> selectByPaperId(Long paperId);
    int deleteByPaperId(Long paperId);
}
