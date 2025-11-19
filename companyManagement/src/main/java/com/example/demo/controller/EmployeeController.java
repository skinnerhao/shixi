package com.example.demo.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.component.Result;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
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
@RequestMapping("/employee")
public class EmployeeController {
    @Resource
    private EmployeeService employeeService;

    @PostMapping("/Save")
    @ApiOperation("员工入职登记")
    public Result<String> save(@RequestBody Employee employee)    {
        try {
            boolean success = employeeService.saveEmployee(employee);
            return success ? Result.success("员工入职成功"): Result.fail("员工入职失败");
        }catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    @PostMapping("/Update")
    @ApiOperation("员工信息修改")
    public Result<String> update(@RequestBody Employee employee){
        try {
            boolean success = employeeService.updateEmployee(employee);
            return success ? Result.success("员工信息修改成功") : Result.fail("员工信息修改失败");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }
    //查询员工详细信息
    @GetMapping("/info/{id}")
    @ApiOperation("查询员工详细信息")
    public Result<Employee> info(@ApiParam(value = "员工id",required = true) @PathVariable Integer id) {
        try {
            Employee employee = employeeService.getEmployee(id);
                return  Result.success(employee);
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }

    }

    //员工分页查询（支持名字和部门筛选）
    @GetMapping("/list")
    @ApiOperation("员工分页查询（支持名字和部门筛选）")
    public Result<IPage<Employee>> list(
            @ApiParam(value = "当前页数", required = true)
            @RequestParam Integer current,
            @ApiParam(value = "当前大小", required = true)
            @RequestParam Integer size,
            @ApiParam(value = "员工姓名")
            @RequestParam(required = false) String username,
            @ApiParam(value = "部门名称")
            @RequestParam(required = false) String deptName
    )
    {
        try {

            IPage<Employee> page = new Page<>(current, size);
            IPage<Employee> result = employeeService.getPage(page,username, deptName);
            return result != null ? Result.success(result) : Result.fail("没有查询到员工信息");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    //员工离职状态变更
    @PostMapping("/quit/{id}/{status}")
    @ApiOperation("员工离职状态变更")
    public Result<String> quit(@PathVariable Integer id, @PathVariable Integer status) {
        try {
            boolean success = employeeService.quitEmployee(id, status);
            return success ? Result.success("员工离职成功") : Result.fail("员工离职失败");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }
    //批量导入员工
    @PostMapping("/batch")
    @ApiOperation("批量导入员工")
    public Result<String> batch(@RequestBody List<Employee> employeeList) {
        try {
            boolean success = employeeService.saveOrUpdateBatch(employeeList);
            return success ? Result.success("批量导入员工成功") : Result.fail("批量导入员工失败");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }






}
