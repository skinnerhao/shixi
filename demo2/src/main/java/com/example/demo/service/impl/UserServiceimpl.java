package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.entity.User;
import com.example.demo.entity.UserQueryDTO;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class UserServiceimpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Override
    public IPage<User> getUserPage(Page<User> page, UserQueryDTO queryDTO) {

        return this.baseMapper.selectUserPage(page, queryDTO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addUser(User user) {
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());
        return this.save(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateUser(User user) {
        user.setUpdateTime(new Date());
        return this.updateById(user);
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean deleteUser(Long id) {
        return this.removeById(id);
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean deductBalance(Long id,  Double money) {
        if (id == null) {
            throw new RuntimeException("输入用户id");
        }
        User user = this.getById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        if(money == null || money <= 0){
            throw new RuntimeException("输入有效金额");
        }
        if (user.getBalance()<money) {
            throw new RuntimeException("余额不足");
        }

        int result = baseMapper.deductBalance(user.getId(),money);
        if (result <= 0) {
            throw new RuntimeException("扣除余额失败");
        }

        return true;
    }
    @Override
    @Transactional(rollbackFor = {java.lang.Exception.class})
    //对资金超过指定金额进行嘉奖money操作
    public boolean updateBalance(Double threshold,  Double reward) {
        if (threshold == null || threshold <= 0) {
            throw new RuntimeException("输入有效金额");
        }
        if (reward == null || reward <= 0) {
            throw new RuntimeException("输入有效金额");
        }
        LambdaQueryWrapper<User> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.ge(User::getBalance, threshold);
        List<User> users = this.list(lambdaQueryWrapper);
        if (users == null || users.isEmpty()) {
            throw new RuntimeException("没有满足条件的用户");
        }
       for (User user: users){
           user.setBalance((user.getBalance()+reward));
           user.setUpdateTime(new Date());
       }

        return this.updateBatchById(users);

    }


}
