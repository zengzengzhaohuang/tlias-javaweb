package com.zzh.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.zzh.mapper.EmpMapper;
import com.zzh.mapper.LogMapper;
import com.zzh.pojo.OperateLog;
import com.zzh.pojo.PageResult;
import com.zzh.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.LogManager;


@Service
public class LogServiceImpl implements LogService {
    @Autowired
    private LogMapper logMapper;

    @Override
    public PageResult page(Integer page, Integer pageSize) {
        PageHelper.startPage(page, pageSize);

        List<OperateLog> lists = logMapper.list();

        PageInfo<OperateLog> pageInfo = new PageInfo<>(lists);
        return new PageResult(pageInfo.getTotal(), pageInfo.getList());

    }
}
