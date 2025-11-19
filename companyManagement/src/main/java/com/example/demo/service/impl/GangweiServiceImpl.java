package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.entity.Employee;
import com.example.demo.entity.Gangwei;
import com.example.demo.mapper.EmployeeMapper;
import com.example.demo.mapper.GangweiMapper;
import com.example.demo.service.GangweiService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.Data;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author author
 * @since 2025-11-05
 */
@Data
@Service
public class GangweiServiceImpl extends ServiceImpl<GangweiMapper, Gangwei> implements GangweiService {
    @Resource
    private GangweiMapper gangweiMapper;
    @Resource
    private EmployeeMapper employeeMapper;
    @Override
    @Transactional
    public boolean deleteGangwei(Integer id) {
        Gangwei gangwei = getById(id);
        if(gangwei == null){
            throw new RuntimeException("该岗位不存在");
        }
        QueryWrapper<Employee> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("position_code", gangwei.getpositionCode());
        if (employeeMapper.selectCount(queryWrapper) > 0){
            throw new RuntimeException("该岗位有员工，无法删除");
        }
        return removeById(id);
    }
    //岗位添加

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveGangwei(Gangwei gangwei) {
        gangwei.setCreatTime(LocalDateTime.now());
        gangwei.setUpdateTime(LocalDateTime.now());
        return save(gangwei);
    }
    //岗位修改

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateGangwei(Gangwei gangwei) {
        gangwei.setUpdateTime(LocalDateTime.now());
        return updateById(gangwei);
    }
}
