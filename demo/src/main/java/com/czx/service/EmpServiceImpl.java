package com.czx.service;

import com.czx.mapper.EmpExprMapper;
import com.czx.mapper.EmpMapper;
import com.czx.uuu.Emp;
import com.czx.uuu.EmpExpr;
import com.czx.uuu.PageResult;
import com.czx.uuu.input;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService{
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Override
    public PageResult<Emp> Getsep(input e) {
        PageHelper.startPage(e.getPage(), e.getPagesize());
        List<Emp> e1=empMapper.getsep(e);
        Page<Emp> p=(Page<Emp>)e1;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }

    @Override
    public void add(Emp e) {
        e.setCreateTime(LocalDateTime.now());
        e.setUpdateTime(LocalDateTime.now());
        empMapper.save(e);
        List <EmpExpr> ee=e.getEmpExpr();
        if(!CollectionUtils.isEmpty(ee)){
            ee.forEach(e1->e1.setEmpId(e.getId()));
            empExprMapper.saveBatch(ee);
        }
    }

    @Override
    public void delete(Integer[] id) {
        empMapper.delete(id);
    }

    @Override
    public Emp findone(Integer id) {
        return empMapper.findone(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Emp e) {
            e.setUpdateTime(LocalDateTime.now());
            empMapper.update(e);
        if (e.getId() != null) {
            empExprMapper.deleteByEmpId( Arrays.asList(e.getId()));
        }
            List <EmpExpr> ee=e.getEmpExpr();
            if(!CollectionUtils.isEmpty(ee)){
                ee.forEach(e1->e1.setEmpId(e.getId()));
                empExprMapper.saveBatch(ee);
            }


    }
}
