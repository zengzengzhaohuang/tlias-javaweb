package com.zzh.service;


import com.zzh.pojo.Emp;
import com.zzh.pojo.EmpQueryParam;
import com.zzh.pojo.LoginInfo;
import com.zzh.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
    //PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);

    PageResult<Emp> page(EmpQueryParam empQueryParam);

    void add(Emp emp);

    void delete(List<Integer> ids);

    Emp getInfo(Integer id);

    void update(Emp emp);

    /**
     * 查询所有的员工信息
     */
    List<Emp> findAll();

    /**
     * 员工登录
     */
    LoginInfo login(Emp emp);
}
