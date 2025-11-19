package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.entity.User;
import com.example.demo.entity.UserQueryDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface  UserMapper extends BaseMapper<User> {
    /**
     * 分页查询用户列表（包含地区信息
     *
     * @param page 分页参数
     * @param queryDTO 查询条件
     * @return 用户分页列表
     */


    IPage<User> selectUserPage(IPage<User> page, @Param("user") UserQueryDTO queryDTO);



    int deductBalance(@Param("id") Long  id, @Param("money") Double  money);

}
