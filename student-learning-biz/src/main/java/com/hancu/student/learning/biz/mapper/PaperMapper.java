package com.hancu.student.learning.biz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hancu.student.learning.biz.entity.Paper;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PaperMapper extends BaseMapper<Paper> {
    List<Paper> selectAll();
}
