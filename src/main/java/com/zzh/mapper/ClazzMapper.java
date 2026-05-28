package com.zzh.mapper;

import com.zzh.pojo.Clazz;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;


@Mapper
public interface ClazzMapper {
    /**
     * 添加班级
     */
    @Insert("insert into clazz(name, room, begin_date, end_date, master_id, subject, create_time, update_time) " +
            "values (#{name}, #{room}, #{beginDate}, #{endDate}, #{masterId}, #{subject}, #{createTime}, #{updateTime})")
    void add(Clazz clazz);

    /**
     * 查询所有班级
     */
    @Select("select id, name, room, begin_date, end_date, master_id, subject, create_time, update_time from clazz")
    List<Clazz> findAll();

    List<Clazz> list(String name, LocalDate begin, LocalDate end);

    /**
     * 根据ID查询班级
     */
    @Select("select id, name, room, begin_date, end_date, master_id, subject, create_time, update_time from clazz where clazz.id = #{id}")
    Clazz searchById(Integer id);

    /**
     * 删除班级
     */
    @Delete("delete from clazz where clazz.id = #{id}")
    void deleteById(Integer id);

    /**
     * 修改班级
     */
    void updateById(Clazz clazz);


}
