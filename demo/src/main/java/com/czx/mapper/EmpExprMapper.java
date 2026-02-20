package com.czx.mapper;

import com.czx.uuu.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    public void saveBatch(List<EmpExpr> ee);

    void deleteByEmpId(List<Integer> empIds);
}
