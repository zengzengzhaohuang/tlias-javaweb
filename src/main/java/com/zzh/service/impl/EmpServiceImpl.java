package com.zzh.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zzh.mapper.EmpExprMapper;
import com.zzh.mapper.EmpLogMapper;
import com.zzh.mapper.EmpMapper;
import com.zzh.pojo.*;
import com.zzh.service.EmpLogService;
import com.zzh.service.EmpService;
import com.zzh.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;

    @Autowired
    private EmpLogService empLogService;

    /*@Override
    public PageResult<Emp> page(Integer page, Integer pageSize) {
        Long count = empMapper.count();

        Integer start = (page-1)*pageSize;
        List<Emp> list = empMapper.list(start, pageSize);

        return new PageResult<>(count, list);
    }*/

    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());

        List<Emp> empList = empMapper.list(empQueryParam);

        Page<Emp> p = (Page<Emp>) empList;

        return new PageResult<Emp>(p.getTotal(), p.getResult());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(Emp emp) {
        //1.保存员工信息
        try {
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);

            //2.保存员工和部门的关系
            List<EmpExpr> exprList = emp.getExprList();
            if (!CollectionUtils.isEmpty(exprList)){

                exprList.forEach(empExpr -> {
                    empExpr.setEmpId(emp.getId());
                });
                empExprMapper.insertBatch(exprList);
            }
        }
        finally {
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), "添加员工：" + emp);
            empLogService.insertLog(empLog);
        }


    }

    /**
     * 删除员工
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<Integer> ids) {
        //1.删除员工的基本信息
        empMapper.deleteByIds(ids);
        //2。删除员工的工作经历信息
        empExprMapper.deleteByEmpIds(ids);
    }

    /**
     * 查询员工信息
     * @param id
     * @return
     */
    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    /**
     * 修改员工信息
     * @param emp
     */
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void update(Emp emp) {
        //1.修改员工信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        //2.修改员工的工作经历信息
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));

        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
            empExprMapper.insertBatch(exprList);
        }
    }

    /**
     * 查询所有员工信息
     */
    @Override
    public List<Emp> findAll() {
        return empMapper.findAll();
    }

    /**
     * 员工登录
     */
    @Override
    public LoginInfo login(Emp emp) {
        //1.根据用户名和密码查询员工
         Emp e = empMapper.selectByUsernameAndPassword(emp);
        //判断员工是否存在
        if (e != null){
            log.info("员工登录：{}", e);

            //生成JWT令牌
            Map<String, Object> dataMap = new HashMap<>();
            dataMap.put("id", e.getId());
            dataMap.put("username", e.getUsername());

            String jwt = JwtUtils.generateJwt(dataMap);

            return new LoginInfo(e.getId(), e.getUsername(), e.getName(), jwt);
        }
        //2.员工不存在
        return null;
    }
}
