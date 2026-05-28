package com.zzh.mapper;


import com.zzh.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

    /**
     * 查询所有的部门信息
     */
    /*@Results({
            @Result(column = "create_time", property = "createTime"),
            @Result(column = "update_time", property = "updateTime")
    })
    @Select("SELECT id, `name`, create_time, update_time FROM dept ORDER BY update_time DESC")*/
    @Select("SELECT id, `name`, create_time, update_time FROM dept ORDER BY update_time DESC")
    List<Dept> findAll();


    @Delete("delete from dept where id = #{id}")
    void delectById(Integer id);


    @Insert("insert into dept(name, create_time, update_time) values(#{name}, #{createTime}, #{updateTime})")
    void add(Dept dept);

    @Select("select id, name, create_time, update_time from dept where id = #{id}")
    Dept getById(Integer id);


    @Update("update dept set name = #{name}, update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);
}
