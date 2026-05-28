package com.zzh.service;

import com.zzh.pojo.ClazzOption;
import com.zzh.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {

    JobOption getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();

    /**
     * 学员学历统计
     */
    List<Map<String, Object>> getStudentDegreeData();

    /**
     * 班级人数统计
     */
    ClazzOption getStudentCountData();

}
