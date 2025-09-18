package com.xianren.service;


import com.xianren.pojo.Emp;
import com.xianren.pojo.PageBean;
import org.apache.ibatis.annotations.Delete;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {

    PageBean page(Integer page, Integer pageSize,String name, Short gender, LocalDate begin, LocalDate end);

    /**
     * 删除员工
     * @param ids id集合
     */
    void delete(List<Integer> ids);


    /**
     * 新增员工
     * @param emp 员工信息
     */
    void save(Emp emp);

    /**
     * 查询回显
     * @param id 用户id
     * @return 用户信息
     */
    Emp select(Integer id);

    /**
     * 修改员工信息
     * @param emp 员工信息
     */
    void updateEmp(Emp emp);

    /**
     * 登录
     * @param emp 用户名
     *
     */

    Emp login(Emp emp);
}
