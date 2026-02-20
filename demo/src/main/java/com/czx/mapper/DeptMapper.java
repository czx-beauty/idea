package com.czx.mapper;

import com.czx.uuu.dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
//    @Results({
//            @Result(column = "update_time", property = "updateTime"),
//            @Result(column= "create_time", property= "creatTime")
//    })
    //起别名的方式
    @Select("select id,name,creat_time creatTime,update_time updateTime from dept order by update_time desc")
    public List<dept> findAll();

    @Delete("delete from dept where id=#{id}")
    public void delete(Integer id);

    @Insert("insert into dept(name,creat_time,update_time,id) values(#{name},#{creatTime},#{updateTime},#{id})")
    void add(dept d);

    @Update("update dept set name=#{name},update_time=#{updateTime} where id=#{id}")
    void update(dept d);

    @Select("select id,name,creat_time creatTime,update_time updateTime from dept where id=#{id}")
    List<dept> findone(Integer id);
}
//或者开启驼峰命名的方式yml