package com.zzh.controller;


import com.zzh.pojo.Clazz;
import com.zzh.pojo.ClazzQueryParam;
import com.zzh.pojo.PageResult;
import com.zzh.pojo.Result;
import com.zzh.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {
    @Autowired
    private ClazzService clazzService;

    /**
     * 新增班级
     */
    @PostMapping
    public Result add(@RequestBody Clazz clazz){
        log.info("新增班级：{}", clazz);
        clazzService.add(clazz);
        return Result.success();
    }

    /**
     * 查询所有班级
     */
    @GetMapping("/list")
    public Result list(){
        log.info("查询所有班级");
        List<Clazz> clazzList = clazzService.findAll();
        return Result.success(clazzList);
    }

    /**
     * 班级列表查询
     */
    @GetMapping
    public Result page(ClazzQueryParam clazzQueryParam){
        log.info("分页查询：{}", clazzQueryParam);
        PageResult pageResult = clazzService.page(clazzQueryParam);
        return Result.success(pageResult);

    }

    /**
     * 根据ID查询班级
     */
    @GetMapping("/{id}")
    public Result searchById(@PathVariable Integer id){
        log.info("查询班级ID：{}", id);
        Clazz clazzList = clazzService.searchById(id);
        return Result.success(clazzList);
    }

    /**
     * 根据ID删除班级
     */
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id){
        log.info("删除班级ID：{}", id);
        clazzService.deleteById(id);
        return Result.success();
    }

    /**
     * 修改班级
     */
    @PutMapping
    public Result updateById(@RequestBody Clazz clazz){
        log.info("修改班级：{}", clazz);
        clazzService.updateById(clazz);
        return Result.success();
    }


}
