package com.xianren.service.impl;

import com.xianren.mapper.DeptMapper;
import com.xianren.mapper.EmpMapper;
import com.xianren.pojo.Dept;
import com.xianren.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Scope("prototype")
@Lazy
@Service
public class DeptServiceImpl implements DeptService {
    
    @Autowired
    private DeptMapper deptMapper;

    @Autowired
    private EmpMapper empMapper;

    /**
     * 查询全部部门信息
     * @return 部门信息
     */
    @Override
    public List<Dept> list() {

        return deptMapper.list();
    }

    /**
     * 删除对应id的部门信息
     * @param id 部门id
     */
    //添加事务给spring管理
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(Integer id) {
        //删除对应id的部门
        deptMapper.deleteById(id);

        //删除对应部门id的所有员工
        empMapper.deleteByDeptId(id);
    }

    /**
     * 添加部门
     * @param dept 部门名称
     */
    @Override
    public void insert(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());

        deptMapper.insert(dept);
    }

    /**
     * 修改部门名称
     * @param dept 部门
     */
    @Override
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }
}
