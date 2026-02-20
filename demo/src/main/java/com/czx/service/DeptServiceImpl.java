package com.czx.service;

import com.czx.mapper.DeptMapper;
import com.czx.uuu.dept;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService{
    @Autowired
    private DeptMapper deptMapper;

    @Override
    public List<dept> findone(Integer id) {
        return deptMapper.findone(id);
    }

    @Override
    public List<dept> findAll() {
        return deptMapper.findAll();
    }

    @Override
    public void delete(Integer id) {
        deptMapper.delete(id);
    }

    @Override
    public void add(dept d) {
        d.setCreatTime(LocalDateTime.now());
        d.setUpdateTime(LocalDateTime.now());
        deptMapper.add(d);

    }

    @Override
    public void update(dept d) {
        d.setUpdateTime(LocalDateTime.now());
        deptMapper.update(d);
    }


}
