package com.zzh.aop;


import com.zzh.mapper.EmpLoginLogMapper;
import com.zzh.pojo.Emp;
import com.zzh.pojo.EmpLoginLog;
import com.zzh.pojo.LoginInfo;
import com.zzh.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@Aspect
public class OperationLoginAspect {
    @Autowired
    private EmpLoginLogMapper empLoginLogMapper;

    @Around("execution(* com.zzh.controller.LoginController.*(..))")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("记录登录日志");

        // 记录开始时间
        long begin = System.currentTimeMillis();
        // 执行方法
        Object result = joinPoint.proceed();
        // 记录结束时间
        long end = System.currentTimeMillis();
        // 耗时
        long costTime = end - begin;
        // 参数
        Object[] args = joinPoint.getArgs();
        Emp emp = (Emp) args[0];

        Result r = (Result) result;

        Short isSuccess = 0;
        String jwt = null;

        if (r.getData() != null) {
            isSuccess = 1;

            LoginInfo loginInfo = (LoginInfo) r.getData();
            jwt = loginInfo.getToken();
        }

        EmpLoginLog empLoginLog = new EmpLoginLog();
        empLoginLog.setUsername(emp.getUsername());
        empLoginLog.setPassword(emp.getPassword());
        empLoginLog.setLoginTime(LocalDateTime.now());
        empLoginLog.setIsSuccess(isSuccess);
        empLoginLog.setJwt(jwt);
        empLoginLog.setCostTime(costTime);

        empLoginLogMapper.insert(empLoginLog);

        log.info("登录日志记录完成：{}", empLoginLog);

        return result;


    }
}
