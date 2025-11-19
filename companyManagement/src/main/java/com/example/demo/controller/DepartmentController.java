package com.example.demo.controller;


import com.example.demo.component.Result;
import com.example.demo.entity.Department;
import com.example.demo.service.DepartmentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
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
@RequestMapping("/department")
@Api(tags = "部门管理接口")
public class DepartmentController {
    @Resource
    private DepartmentService departmentService;

    //查询所有部门岗位
    @GetMapping("/list")
    @ApiOperation("查询所有部门岗位")
    public Result<List<Department> >list(){
        try{
            List<Department> allDepartment = departmentService.list();
            return Result.success(allDepartment);
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }

    }
    //根据id查询岗位
    @GetMapping("/info/{id}")
    @ApiOperation("根据id查询岗位")
    public Result<Department> info(@ApiParam (value = "部门id",required = true)@PathVariable Integer id) {
        try{
            Department department = departmentService.getDepartment(id);
            return Result.success(department);
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }
    //添加部门岗位
// 添加部门
    @PostMapping("/save")
    @ApiOperation("添加部门")
    public Result<String> save(@RequestBody Department department) {
        try{
            boolean success = departmentService.saveDepartment(department);
            return success ? Result.success("添加成功") : Result.fail("添加失败");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }


    }
    //修改部门岗位
    @PutMapping("/update")
    @ApiOperation("修改部门")
    public Result<String> update(@RequestBody Department department){
        try{
            boolean success = departmentService.updateDepartment(department);
            return success ? Result.success("修改成功") : Result.fail("修改失败");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }
    //删除部门
    @DeleteMapping("/department_delete/{id}")
    @ApiOperation("删除部门")
    public Result<String> delete
    (@ApiParam (value = "部门id",required = true) @PathVariable Integer id){
        try {
            boolean success = departmentService.removeDepartment(id);
            return success ? Result.success("删除成功") : Result.fail("删除失败");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

}
