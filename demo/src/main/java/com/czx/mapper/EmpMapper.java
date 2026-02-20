package com.czx.mapper;

import com.czx.uuu.Emp;
import com.czx.uuu.input;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.List;

@Mapper
public interface EmpMapper {
    public List<Emp> getsep(input e);

    @Options(useGeneratedKeys = true, keyProperty = "id")//插入成功后，将主键返回
    public void save(Emp e);

    void delete(Integer[] id);

    Emp findone(Integer id);

    void update(Emp e);
}
