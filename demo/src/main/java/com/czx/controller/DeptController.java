package com.czx.controller;

import com.czx.service.DeptService;
import com.czx.uuu.Result;
import com.czx.uuu.dept;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {
    @Autowired
    public DeptService deptService;
//    @RequestMapping(value = "/depts",method = RequestMethod.GET)
    @GetMapping
    public Result dept() {
        log.info("查询所有部门");
        List<dept> c=deptService.findAll();
        return Result.success(c);

    }
    @DeleteMapping
    //方式一：
    //获取参数
//    public Result delete(HttpServletRequest request) {
//        String id=request.getParameter("id");
//        int id1=Integer.parseInt(id);
//
//    @RequestParam("id")在形参中省略了
    public Result delete(Integer id) {
        log.info("删除部门{}",id);
        deptService.delete(id);
        return Result.success();
    }
    @PostMapping
    public Result add(@RequestBody dept d){
        log.info("添加部门");
        deptService.add(d);
        return Result.success();
    }
    @GetMapping("/{id}")
    public <list> Result find(@PathVariable Integer id){
        log.info("查询部门");
        List<dept> c=deptService.findone(id);
        return Result.success(c);
    }


    @PutMapping
    public Result update(@RequestBody dept d){
        log.info("更新部门");
        deptService.update(d);
        return Result.success();
    }
}
