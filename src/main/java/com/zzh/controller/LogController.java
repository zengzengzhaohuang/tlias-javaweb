package com.zzh.controller;


import com.zzh.pojo.PageResult;
import com.zzh.pojo.Result;
import com.zzh.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class LogController {

    @Autowired
    private LogService logService;

    @GetMapping("/log/page")
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize){
        log.info("分页查询，参数：page={},pageSize={}",page,pageSize);
        PageResult pageResult = logService.page(page,pageSize);
        return Result.success(pageResult);

    }
}
