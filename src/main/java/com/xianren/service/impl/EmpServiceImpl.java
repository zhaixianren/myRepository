package com.xianren.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.xianren.mapper.DeptMapper;
import com.xianren.mapper.EmpMapper;
import com.xianren.pojo.Emp;
import com.xianren.pojo.PageBean;
import com.xianren.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service

public class EmpServiceImpl implements EmpService {

    @Autowired
    EmpMapper empMapper;
    @Autowired
    private DeptMapper deptMapper;

    //    @Override
//    public PageBean page(Integer page, Integer pageSize) {
//        PageBean pageBean = new PageBean();
//
//        //封装总记录数
//        pageBean.setTotal(empMapper.count());
//
//        //封装分页信息
//        Integer start = (page - 1) * pageSize;
//        pageBean.setRows(empMapper.page(start,pageSize));
//
//        return pageBean;
//    }
    @Override
    public PageBean page(Integer page, Integer pageSize, String name, Short gender, LocalDate begin, LocalDate end) {
        //设置分页参数
        PageHelper.startPage(page, pageSize);

        //2.执行查询
        List<Emp> empList = empMapper.list(name, gender, begin, end);
        Page<Emp> p = (Page<Emp>) empList;

        //封装成PageBean类
        PageBean pageBean = new PageBean(p.getTotal(), p.getResult());


        return pageBean;
    }

    /**
     * 删除员工
     * @param ids id集合
     */
    @Override
    public void delete(List<Integer> ids) {
        empMapper.delete(ids);
    }

    /**
     * 新增员工
     * @param emp 员工信息
     */
    @Override
    public void save(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.save(emp);
    }

    /**
     * 查询回显
     *
     * @param id 用户id
     * @return
     */
    @Override
    public Emp select(Integer id) {

        return empMapper.select(id);
    }

    /**
     * 修改员工信息
     * @param emp 员工信息
     */
    @Override
    public void updateEmp(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateEmp(emp);
    }

    /**
     * 登录
     * @param emp 用户名与密码
     *
     */

    @Override
    public Emp login(Emp emp) {
        return empMapper.getByUsernameAndPassword(emp);
    }


}
