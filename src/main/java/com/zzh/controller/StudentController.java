package com.zzh.controller;

import com.zzh.pojo.PageResult;
import com.zzh.pojo.Result;
import com.zzh.pojo.Student;
import com.zzh.pojo.StudentQueryParam;
import com.zzh.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    /**
     * 分页查询所有学生
     */
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("分页查询：{}", studentQueryParam);
        PageResult pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 删除学生
     */
    @DeleteMapping("/{ids}")
    public Result deleteByIds(@PathVariable List<Integer> ids){
        log.info("删除学生ID：{}", ids);
        studentService.deleteByIds(ids);
        return Result.success();
    }

    /**
     * 新增学生
     */
    @PostMapping
    public Result add(@RequestBody Student student){
        log.info("新增学生：{}", student);
        studentService.add(student);
        return Result.success();
    }

    /**
     * 根据ID查询学生
     */
    @GetMapping("/{id}")
    public Result searchById(@PathVariable Integer id){
        log.info("查询学生ID：{}", id);
        Student studentData = studentService.getById(id);
        return Result.success(studentData);
    }

    /**
     * 修改学生
     */
    @PutMapping
    public Result updateById(@RequestBody Student student){
        log.info("修改学生：{}", student);
        studentService.updateById(student);
        return Result.success();
    }

    /**
     * 违纪处理
     */
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score){
        log.info("违纪处理：id={}, score={}", id, score);
        studentService.violation(id, score);
        return Result.success();
    }
}
