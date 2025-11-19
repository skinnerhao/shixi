package com.example.demo.mapper;

// H2UserMapper.java
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.entity.H2User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.session.ResultHandler;


@Mapper
public interface H2UserMapper extends BaseMapper<H2User> {

    // 自定义方法支持ResultHandler
    void selectAllWithHandler(ResultHandler<H2User> handler);

    // 分页查询支持ResultHandler
    void selectPageWithHandler(IPage<H2User> page, ResultHandler<H2User> handler);
}

