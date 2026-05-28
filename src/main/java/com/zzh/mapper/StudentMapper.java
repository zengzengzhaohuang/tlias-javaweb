package com.zzh.mapper;

import com.zzh.pojo.Student;
import com.zzh.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    /**
     * 分页查询学生
     */
    List<Student> page(StudentQueryParam studentQueryParam);

    /**
     * 批量删除学生
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 新增学生
     */
    void add(Student student);

    /**
     * 根据ID查询学生
     */
    @Select("select id, name, no, gender, phone, id_card, is_college, address, degree, graduation_date, clazz_id, violation_count, violation_score, create_time, update_time from student where id = #{id}")
    Student getById(Integer id);

    /**
     * 修改学生
     */
    void updateById(Student student);

    /**
     * 扣分
     */
    @Update("update student set violation_count = violation_count + 1, violation_score = violation_score + #{score}, update_time = now() where id = #{id}")
    void violation(Integer id, Integer score);

    /**
     * 查询所有学生学历
     */
    List<Map<String, Object>> getStudentDegreeData();

    /**
     * 查询班级人数
     */
    List<Map<String, Object>> getStudentCountData();
}
