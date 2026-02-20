package com.czx.service;

import com.czx.uuu.Result;
import com.czx.uuu.dept;

import java.util.List;

public interface DeptService {
    List<dept> findone(Integer id);

    List<dept> findAll();
    void delete(Integer id);
    void add(dept d);

    void update(dept d);
}
