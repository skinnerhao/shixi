package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.Emus.EmployeeStatus;
import com.example.demo.component.Result;
import com.example.demo.entity.Employee;
import com.example.demo.mapper.EmployeeMapper;
import com.example.demo.service.EmployeeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author author
 * @since 2025-11-05
 */
@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee> implements EmployeeService {
    //员工分页查询（支持名字和部门筛选）
    @Override
    @Transactional(rollbackFor = Exception.class)
    public IPage<Employee> getPage(IPage<Employee> page, String username, String deptName){
        if (page.getCurrent() <= 0 || page.getSize() <= 0 ||  page.getSize()> 100) {
            throw new RuntimeException("分页参数无效");
        }
        if ((username == null || username.trim().isEmpty()) &&
                (deptName == null || deptName.trim().isEmpty())){
            throw new RuntimeException("请输入用户名或者部门名称");
        }

       IPage<Employee> result = baseMapper.getPage(page,username,deptName);
        if (result == null || result.getTotal() == 0){
            throw new RuntimeException("没有查询到该信息");
        }
        return result;
    }

    //修改员工在职状态

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean quitEmployee(Integer id, Integer  status) {
        Employee employee = this.getById(id);
        if (employee == null ){
            throw new RuntimeException("员工不存在");
        }
        if (status == null || status < 0 || status > 2){
            throw new RuntimeException("无效的在职状态");
        }
        employee.setStatus(EmployeeStatus.getvalues(status));
        return this.updateById(employee);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveEmployee(Employee employee) {
        employee.setCreatTime(LocalDateTime.now());
        employee.setUpdateTime(LocalDateTime.now());
        return this.save(employee);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean updateEmployee(Employee employee) {
        employee.setUpdateTime(LocalDateTime.now());
        return this.updateById(employee);
    }

    //员工详情查询
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Employee  getEmployee(Integer id) {
        Employee employee = this.getById(id);
        if (employee == null ){
            throw new RuntimeException("员工不存在");
        }
        return employee;
    }


}
