package com.zzh.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.zzh.mapper.StudentMapper;
import com.zzh.pojo.PageResult;
import com.zzh.pojo.Student;
import com.zzh.pojo.StudentQueryParam;
import com.zzh.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    /**
     * 分页查询学生
     */
    @Override
    public PageResult page(StudentQueryParam studentQueryParam) {
        //1.使用pageHelper完成分页
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());
        //2.进行查询
        List<Student> studentList = studentMapper.page(studentQueryParam);
        //3.封装成pageResult并返回
        PageInfo<Student> pageInfo = new PageInfo<>(studentList);
        return new PageResult(pageInfo.getTotal(), pageInfo.getList());
    }

    /**
     * 批量删除学生
     */
    @Override
    public void deleteByIds(List<Integer> ids) {
        studentMapper.deleteByIds(ids);
    }

    /**
     * 新增学生
     */
    @Override
    public void add(Student student) {
        //1.设置创建时间和更新时间
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());

        studentMapper.add(student);
    }

    /**
     * 根据ID查询学生
     */
    @Override
    public Student getById(Integer id) {
        return studentMapper.getById(id);
    }

    /**
     * 修改学生
     */
    @Override
    public void updateById(Student student) {
        student.setUpdateTime(LocalDateTime.now());

        studentMapper.updateById(student);
    }

    /**
     * 扣分
     */
    @Override
    public void violation(Integer id, Integer score) {



        studentMapper.violation(id, score);
    }
}
