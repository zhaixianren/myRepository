package com.xianren.controller;

import com.xianren.pojo.Dept;
import com.xianren.pojo.Result;
import com.xianren.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/depts")
public class DeptController {

    @Autowired
    private DeptService deptService;

    /**
     * 查询全部部门信息
     * @return 部门数据
     */
    @GetMapping
    public Result list(){
        log.info("查询全部部门信息");

        //调用service中的方法查询部门信息
        List<Dept> deptList = deptService.list();
        return Result.success(deptList);
    }

    /**
     * 删除对应id的部门信息
     * @param id 部门id
     * @return 无
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("删除对应id的部门");
        deptService.delete(id);
        
        return Result.success();
    }

    /**
     * 添加部门
     * @return 部门名称
     */
    @PostMapping
    public Result insert(@RequestBody Dept dept){
        log.info("添加部门：{}",dept);
        deptService.insert(dept);
        return Result.success();
    }

    /**
     * 修改部门名称
     * @return 无
     */
    @PutMapping
    public Result update(@RequestBody Dept dept){
        log.info("修改部门名称");
        deptService.update(dept);
        return Result.success();
    }


}
