package com.zzh.service.impl;

import com.zzh.mapper.ClazzMapper;
import com.zzh.mapper.EmpMapper;
import com.zzh.mapper.StudentMapper;
import com.zzh.pojo.Clazz;
import com.zzh.pojo.ClazzOption;
import com.zzh.pojo.JobOption;
import com.zzh.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public JobOption getEmpJobData() {
        List<Map<String, Object>> list = empMapper.countEmpJobData();

        //解析数据
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("total")).toList();
        return new JobOption(jobList, dataList);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.soutEmpGenderData();
    }

    /**
     * 学员学历统计
     */
    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        return studentMapper.getStudentDegreeData();
    }

    /**
     * 班级人数统计
     */
    @Override
    public ClazzOption getStudentCountData() {
        //1.查询班级数据
        List<Map<String, Object>> list = studentMapper.getStudentCountData();
        //2.解析数据
        List<Object> clazzList = list.stream().map(dataMap -> dataMap.get("clazzName")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("total")).toList();

        return new ClazzOption(clazzList, dataList);
    }
}
