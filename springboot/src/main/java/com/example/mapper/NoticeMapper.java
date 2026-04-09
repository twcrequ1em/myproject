package com.example.mapper;

import com.example.entity.Notice;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface NoticeMapper {
    List<Notice> selectAll(Notice Notice);

    void insert(Notice Notice);


    void updateById(Notice Notice);

    @Delete("delete from notice where id = #{id}")
    void deleteById(Integer id);
}
