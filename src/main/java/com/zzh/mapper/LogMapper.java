package com.zzh.mapper;


import com.zzh.pojo.OperateLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LogMapper {


    @Select("select operate_log.*, emp.name operateEmpName from operate_log, emp where emp.id=operate_log.operate_emp_id")
    List<OperateLog> list();
}
