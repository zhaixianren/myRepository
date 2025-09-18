package com.xianren.controller;

import com.xianren.pojo.Emp;
import com.xianren.pojo.PageBean;
import com.xianren.pojo.Result;
import com.xianren.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    EmpService empService;

    /**
     * 分页查询
     *
     * @param page     页码
     * @param pageSize 页记录数
     * @return pageBean
     */
    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name,
                       Short gender,
                       @DateTimeFormat(pattern = "yyyy-mm-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-mm-dd") LocalDate end) {
        log.info("分页查询员工信息{},{},{},{},{},{}",page,pageSize,name,gender,begin,end);
        PageBean pageBean = empService.page(page, pageSize, name, gender, begin, end);
        return Result.success(pageBean);
    }

    /**
     * 删除员工
     * @param ids id集合
     * @return 无
     */
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids){
        log.info("删除员工");
        empService.delete(ids);
        return Result.success();
    }

    /**
     * 新增员工
     * @param emp 员工信息
     * @return 无
     */
    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("新增员工{}",emp.getName());
        empService.save(emp);
        return Result.success();
    }

    /**
     * 查询会写
     * @param id 员工id
     * @return 员工信息
     */
    @GetMapping("/{id}")
    public Result select(@PathVariable Integer id){
        log.info("查询回显用户 {}",id);

        return Result.success(empService.select(id));
    }

    @PutMapping
    public Result updateEmp(@RequestBody Emp emp){
        log.info("修改员工信息");
        empService.updateEmp(emp);
        return Result.success();
    }


}
