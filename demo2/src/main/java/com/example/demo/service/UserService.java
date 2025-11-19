package com.example.demo.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.entity.User;
import com.example.demo.entity.UserQueryDTO;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户服务接口
 */
public interface UserService extends IService<User> {

    /**
     * 分页查询用户列表
     * @param page 分页参数
     * @param queryDTO 查询条件
     * @return 用户分页列表
     */
    IPage<User> getUserPage(Page<User> page, UserQueryDTO queryDTO);

    /**
     * 添加用户
     * @param user 用户信息
     * @return 是否成功
     */
    boolean addUser(User user);

    /**
     * 更新用户
     * @param user 用户信息
     * @return 是否成功
     */
    boolean updateUser(User user);

    /**
     * 删除用户
     * @param id 用户ID
     * @return 是否成功
     */
    boolean deleteUser(Long id);

    boolean updateBalance(Double threshold, Double reward);
    /**
     * 用户对资金超过5000的采取嘉奖100
     * @param id 用户ID
     * @param money 扣除金额
     * @return 是否成功
     */





    boolean deductBalance(Long id, Double money);
    /**
     * 扣除用户余额
     * @param id 用户ID
     * @param money 扣除金额
     * @return 是否成功
     */
}

