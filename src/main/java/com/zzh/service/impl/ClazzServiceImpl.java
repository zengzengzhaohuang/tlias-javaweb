package com.zzh.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.zzh.mapper.ClazzMapper;
import com.zzh.pojo.Clazz;
import com.zzh.pojo.ClazzQueryParam;
import com.zzh.pojo.PageResult;
import com.zzh.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;
    /**
     * 新增班级
     */
    @Override
    public void add(Clazz clazz) {
        //设置创建时间
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        //保存
        clazzMapper.add(clazz);
    }

    /**
     * 查询所有班级
     */
    @Override
    public List<Clazz> findAll() {
        return clazzMapper.findAll();
    }

    /**
     * 班级列表分页查询
     */
    @Override
    public PageResult page(ClazzQueryParam clazzQueryParam) {
        //1.使用pageHelper完成分页
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        //2.完成查询
        List<Clazz> clazzList = clazzMapper.list(clazzQueryParam.getName(), clazzQueryParam.getBegin(), clazzQueryParam.getEnd());
        //3.对课程状态进行判断  - 当前时间 < 开课时间：未开课
        //  - 当前时间 > 结课时间：已结课
        //  - 否则：在读
        clazzList.forEach(clazz -> {
            if (clazz.getBeginDate().isAfter(LocalDate.now())){
                clazz.setStatus("未开课");
            }else if (clazz.getEndDate().isBefore(LocalDate.now())){
                clazz.setStatus("已结课");
            }else {
                clazz.setStatus("在读");
            }
        });

        //4.封装结果
        PageInfo<Clazz> pageInfo = new PageInfo<>(clazzList);
        return new PageResult(pageInfo.getTotal(), pageInfo.getList());
    }

    /**
     * 根据ID查询班级
     */
    @Override
    public Clazz searchById(Integer id) {
        return clazzMapper.searchById(id);
    }

    /**
     * 根据ID删除班级
     */
    @Override
    public void deleteById(Integer id) {
        clazzMapper.deleteById(id);
    }

    /**
     * 根据ID更新班级
     */
    @Override
    public void updateById(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());

        clazzMapper.updateById(clazz);
    }
}
