package com.czx.service;

import com.czx.uuu.Emp;
import com.czx.uuu.PageResult;
import com.czx.uuu.input;

public interface EmpService {
    public PageResult<Emp> Getsep(input e);

    public void add(Emp e);

    public void delete(Integer[] id);

    Emp findone(Integer id);

    void update(Emp e);
}
