package com.xianren.service;


import com.xianren.pojo.Dept;

import java.util.List;

public interface DeptService {
    /**
     * 用于查询全部部门信息
     * @return 部门对象
     */
    List<Dept> list();

    /**
     * 用于删除对应id的部门信息
     * @param id 部门id
     */
    void delete(Integer id);

    /**
     * 用于添加部门信息
     * @param dept 部门
     */
    void insert(Dept dept);

    /**
     * 修改部门名称
     * @param dept 部门
     */
    void update(Dept dept);
}
