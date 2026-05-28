package com.zzh.service;

import com.zzh.pojo.PageResult;
import com.zzh.pojo.Student;
import com.zzh.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {

    /**
     * 分页查询学生
     */
    PageResult page(StudentQueryParam studentQueryParam);

    /**
     * 根据ID删除学生
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 新增学生
     */
    void add(Student student);

    /**
     * 根据ID查询学生
     */
    Student getById(Integer id);

    /**
     * 修改学生
     */
    void updateById(Student student);

    /**
     * 添加学生违规记录
     */
    void violation(Integer id, Integer score);
}
