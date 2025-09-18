package com.xianren.mapper;

import com.xianren.pojo.Emp;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface EmpMapper {

//    /**
//     * 计算员工总记录数
//     * @return 总记录数
//     */
//    @Select("select count(*) from emp")
//    Long count();
//
//    /**
//     * 分页查询
//     * @param start 起始索引
//     * @param pageSize 每页数据个数
//     * @return list
//     */
//    @Select("select * from emp limit #{start},#{pageSize}")
//    List<Emp> page(Integer start,Integer pageSize);
//
    //@Select("select * from emp where name like concat('%',#{name},'%') and gender = #{gender} and entrydate between #{begin} and #{end}")

    /**
     * 用于查询员工信息
     *
     * @param name   姓名
     * @param gender 性别
     * @param begin  起始日期
     * @param end    结束日期
     * @return list
     */
    List<Emp> list(String name, Short gender, LocalDate begin, LocalDate end);

    /**
     * 删除员工数据
     *
     * @param ids id集合
     */
    void delete(List<Integer> ids);

    /**
     * 删除该部门的所有员工
     * @param deptId 部门id
     */
    @Delete("delete  from emp where dept_id = #{deptId}")
    void deleteByDeptId(Integer deptId);


    @Insert("insert into emp(username,  name, gender, image, job, entrydate, dept_id, create_time, update_time) " +
            "values (#{username},#{name},#{gender},#{image},#{job},#{entrydate},#{deptId},#{createTime},#{updateTime})")
    void save(Emp emp);

    /**
     * 查询回显
     *
     * @param id 用户id
     * @return 用户信息
     */
    @Select("select * from emp where id = #{id}")
    Emp select(Integer id);


    /**
     * 修改员工信息
     * @param emp
     */
    void updateEmp(Emp emp);

    /**
     * 登录
     * @param emp 用户名与密码
     *
     */

    @Select("select * from emp where username = #{username} and password = #{password}")
    Emp getByUsernameAndPassword(Emp emp);
}
