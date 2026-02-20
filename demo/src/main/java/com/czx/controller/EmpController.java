package com.czx.controller;

import com.czx.service.EmpService;
import com.czx.uuu.Emp;
import com.czx.uuu.PageResult;
import com.czx.uuu.Result;
import com.czx.uuu.input;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@RestController
@Slf4j
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;

    @GetMapping
    public Result getsep(input e) {
        PageResult<Emp> e1=empService.Getsep(e);
        return Result.success(e1);
    }
    @PostMapping
    public Result add(@RequestBody Emp e) {//@RequestBody json格式的参数为了封装到Emp对象中必须加入这个注解
        log.info("添加员工{}",e);//表示将HTTP请求体中的JSON数据自动转换并填充到 Emp 对象中
        empService.add(e);
        return Result.success();
    }
    @DeleteMapping
    public Result delete(Integer[] id) {
        log.info("删除员工{}", Arrays.toString( id));
        empService.delete(id);
        return Result.success();
    }

    @GetMapping("/{id}")//emps/{id}不是emps? id
    public Result find(@PathVariable Integer id) {//@PathVariable 路径参数必须加这个注解
        log.info("查询员工{}",id);
        Emp e=empService.findone(id);
        return Result.success(e);
    }

    @PutMapping
    public Result update(@RequestBody Emp e) {
        log.info("更新员工{}",e);
        empService.update(e);
        return Result.success();
    }

}
