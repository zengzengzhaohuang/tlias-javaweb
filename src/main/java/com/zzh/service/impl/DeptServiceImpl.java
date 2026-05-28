package com.zzh.service.impl;

import com.zzh.mapper.DeptMapper;
import com.zzh.mapper.EmpMapper;
import com.zzh.pojo.Dept;
import com.zzh.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Autowired
    private EmpMapper empMapper;

    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    @Override
    public void delectById(Integer id) {
        Integer count = empMapper.countByDeptId(id);

        if (count > 0) {
            throw new RuntimeException("对不起，当前部门下有员工，不能直接删除！");
        }

        deptMapper.delectById(id);
    }

    @Override
    public void add(Dept dept) {
        //1.补全时间
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        //2.将dept对象传进来
        deptMapper.add(dept);
    }

    @Override
    public Dept getById(Integer id) {
        return deptMapper.getById(id);
    }

    @Override
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }
}
