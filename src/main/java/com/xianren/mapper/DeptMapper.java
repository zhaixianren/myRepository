package com.xianren.mapper;

import com.xianren.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

    /**
     * 查询全部部门信息
     *
     * @return 部门信息
     */
    @Select("select * from dept")
    List<Dept> list();

    /**
     * 删除对应部门信息
     *
     * @param id 部门id
     */
    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);



    @Insert("Insert Into dept(name,create_time,update_time) value (#{name},#{createTime},#{updateTime})")
    void insert(Dept dept);

    /**
     * 修改部门名称
     *
     * @param dept 部门
     */
    @Update("update dept set name = #{name},update_time=#{updateTime} where id = #{id}")
    void update(Dept dept);
}
