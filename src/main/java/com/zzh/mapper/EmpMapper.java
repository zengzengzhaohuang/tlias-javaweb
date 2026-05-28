package com.zzh.mapper;


import com.zzh.pojo.Emp;
import com.zzh.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {


    /*@Select("SELECT count(*) FROM emp e LEFT JOIN dept d ON e.dept_id = d.id")
    public Long count();



    @Select("SELECT e.*, d.`name` deptName FROM emp e LEFT JOIN dept d ON e.dept_id = d.id " +
            "order by e.update_time desc LIMIT #{start}, #{pageSize}")
    public List<Emp> list(Integer start, Integer pageSize);*/


    /*@Select("SELECT e.*, d.`name` deptName FROM emp e LEFT JOIN dept d ON e.dept_id = d.id " +
            "order by e.update_time desc")*/
    public List<Emp> list(EmpQueryParam empQueryParam);


    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
            "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);




    void deleteByIds(List<Integer> ids);


    Emp getById(Integer id);

    void updateById(Emp emp);


    List<Map<String, Object>> countEmpJobData();

    List<Map<String, Object>> soutEmpGenderData();

    /**
     * 查询所有员工
     */
    @Select("SELECT id, username, password, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time FROM emp")
    List<Emp> findAll();


    @Select("SELECT count(*) FROM emp WHERE dept_id = #{id}")
    Integer countByDeptId(Integer id);


    /**
     * 根据用户名和密码查询员工
     */
    @Select("SELECT id, username, name FROM emp WHERE username = #{username} AND password = #{password}")
    Emp selectByUsernameAndPassword(Emp emp);
}
