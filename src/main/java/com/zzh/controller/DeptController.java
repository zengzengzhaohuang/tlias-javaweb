package com.zzh.controller;


import com.zzh.anno.Log;
import com.zzh.pojo.Dept;
import com.zzh.pojo.Result;
import com.zzh.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {
    //private static final Logger lod = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;

    //@RequestMapping(value = "/depts", method = RequestMethod.GET)
    @GetMapping
    public Result list() {
        //System.out.println("查询全部部门信息");
        log.info("查询全部部门信息");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }


    @Log
    @DeleteMapping
    public Result delect(Integer id){
        //System.out.println("根据ID删除部门：" + id);
        log.info("根据ID删除部门：{}" , id);
        deptService.delectById(id);
        return Result.success();
    }

    @Log
    @PostMapping
    public Result add(@RequestBody Dept dept){
        //System.out.println("添加部门：" + dept);
        log.info("添加部门：{}" , dept);
        deptService.add(dept);
        return Result.success();
    }

    /**
     * 根据id查询部门
     */

    @GetMapping("{id}")
    public Result getinfo(@PathVariable Integer id){
        //System.out.println("查询部门ID：" + id);
        log.info("查询部门ID：{}" , id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    @Log
    @PutMapping
    public Result update(@RequestBody Dept dept){
        //System.out.println("修改部门：" + dept);
        log.info("修改部门：{}" , dept);
        deptService.update(dept);
        return Result.success();
    }

}
