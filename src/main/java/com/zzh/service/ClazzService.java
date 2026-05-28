package com.zzh.service;

import com.zzh.pojo.Clazz;
import com.zzh.pojo.ClazzQueryParam;
import com.zzh.pojo.PageResult;

import java.util.List;

public interface ClazzService {
    /**
     * 添加班级
     */
    void add(Clazz clazz);

    /**
     * 查询所有班级
     */
    List<Clazz> findAll();

    /**
     * 分页查询
     */
    PageResult page(ClazzQueryParam clazzQueryParam);

    /**
     * 根据ID查询班级
     */
    Clazz searchById(Integer id);

    /**
     * 删除班级
     */
    void deleteById(Integer id);

    /**
     * 修改班级
     */
    void updateById(Clazz clazz);
}
