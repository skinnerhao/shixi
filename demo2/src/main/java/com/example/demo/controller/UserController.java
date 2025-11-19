package com.example.demo.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.common.Result;
import com.example.demo.entity.User;
import com.example.demo.entity.UserQueryDTO;
import com.example.demo.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/api/user")
@Api(tags = "用户管理接口")
public class UserController {
    @Resource
    private UserService userService;
    // 在Controller中调用示例
    @GetMapping("/users")
    public Result<IPage<User>> getUsers(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            UserQueryDTO queryDTO) {

        Page<User> page = new Page<>(current, size);
        IPage<User> userPage = userService.getUserPage(page, queryDTO);
        if (userPage == null || userPage.getTotal() == 0) {
            return Result.fail("没有查询到数据");
        }
        return Result.success(userPage);
    }

    @GetMapping("/balance/threshold/reward")
    @ApiOperation("对资金超过指定金额进行嘉奖")
    public Result<Boolean> rewardBalance(
            @ApiParam(value = "金额", required = true) @RequestParam Double threshold,
            @ApiParam(value = "奖励金额", required = true)@RequestParam Double reward) {
        if (threshold <= 0 || reward <= 0) {
            return Result.fail("金额和奖金不能为负数");
        }
        try {
            boolean success = userService.updateBalance(threshold, reward);
            return success ? Result.success(true) : Result.fail("添加用户失败");
        } catch (RuntimeException e) {
                return Result.fail(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    @ApiOperation("根据ID获取用户信息")
    public Result<User> getUserById(
            @ApiParam(value = "用户ID", required = true) @PathVariable Long id) {
        User user = userService.getById(id);
        return Result.success(user);
    }

    @PostMapping
    @ApiOperation("添加用户")
    public Result<Boolean> addUser(@RequestBody User user) {
        boolean success = userService.addUser(user);
        return success ? Result.success(true) : Result.fail("添加用户失败");
    }

    @PutMapping
    @ApiOperation("更新用户")
    public Result<Boolean> updateUser(@RequestBody User user) {
        boolean success = userService.updateUser(user);
        return success ? Result.success(true) : Result.fail("更新用户失败");
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除用户")
    public Result<Boolean> deleteUser(
            @ApiParam(value = "用户ID", required = true) @PathVariable Long id) {
        boolean success = userService.deleteUser(id);
        return success ? Result.success(true) : Result.fail("删除用户失败");
    }

    @PutMapping("/deduction/money")
    @ApiOperation("用户余额扣除")
    public Result<Boolean> deductMoney(
            @ApiParam(value = "用户ID", required = false) @RequestParam Long  id,
            @ApiParam(value = "用户姓名", required = false) @RequestParam String name,
            @ApiParam(value = "扣除金额", required = true) @RequestParam Double money) {
       try {
           boolean success = userService.deductBalance(id, money);
           return success ? Result.success(true) : Result.fail("扣除用户余额失败");
       } catch (RuntimeException e) {
           return Result.fail(e.getMessage());
       }
    }
}
