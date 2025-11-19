package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.entity.Employee;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.Employee;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-11-05
 */
public interface EmployeeMapper extends BaseMapper<Employee> {

    IPage<Employee> getPage(IPage<Employee> page, @Param("username") String username, @Param("deptName") String deptName);
}
