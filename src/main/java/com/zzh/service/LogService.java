package com.zzh.service;

import com.zzh.pojo.PageResult;

public interface LogService {
    PageResult page(Integer page, Integer pageSize);
}
