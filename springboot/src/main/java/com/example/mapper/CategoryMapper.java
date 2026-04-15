package com.example.mapper;

import com.example.entity.Category;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CategoryMapper {
    List<Category> selectAll(Category Category);

    void insert(Category Category);


    void updateById(Category Category);

    @Delete("delete from category where id = #{id}")
    void deleteById(Integer id);

    @Select("select * from category where id = #{id} ")
    Category selectById(Integer id);
}
