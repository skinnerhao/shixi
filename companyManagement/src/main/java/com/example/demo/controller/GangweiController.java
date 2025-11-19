package com.example.demo.controller;


import com.example.demo.component.Result;
import com.example.demo.entity.Gangwei;
import com.example.demo.service.GangweiService;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author author
 * @since 2025-11-05
 */
@RestController
@RequestMapping("/gangwei")
public class GangweiController {
    @Resource
    private GangweiService gangweiService;

    //岗位新增
    @PostMapping("/save")
    @ApiOperation("岗位新增")
    public Result<String> save(@RequestBody Gangwei gangwei) {
        try {
            boolean success = gangweiService.saveGangwei(gangwei);
            return success ? Result.success("岗位新增成功") : Result.fail("岗位新增失败");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }
    //岗位修改
    @PutMapping("/update")
    @ApiOperation("岗位修改")
    public Result<String> update(@RequestBody Gangwei gangwei) {
        try {
            boolean success = gangweiService.updateGangwei(gangwei);
            return success ? Result.success("岗位修改成功") : Result.fail("岗位修改失败");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }
    //岗位列表查询
    @GetMapping("/list")
    @ApiOperation("岗位列表查询")
    public Result<List<Gangwei>> list(){
        try{
            List<Gangwei> list = gangweiService.list();
            return Result.success(list);
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }
    @DeleteMapping("/delete/{id}")
    @ApiOperation("岗位删除")
    public Result<String> delete(@PathVariable Integer id) {
        try {
            boolean success = gangweiService.deleteGangwei(id);
            return success ? Result.success("岗位删除成功") : Result.fail("岗位删除失败");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

}
