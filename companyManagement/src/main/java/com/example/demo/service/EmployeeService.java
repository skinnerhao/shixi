package com.example.demo.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.entity.Employee;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author author
 * @since 2025-11-05
 */
public interface EmployeeService extends IService<Employee> {

    IPage<Employee> getPage(IPage<Employee> page, String username, String deptName);


    //员工更改状态
   boolean quitEmployee(Integer id, Integer  status);


    boolean updateEmployee(Employee employee);

    //员工入职
    boolean saveEmployee(Employee employee);



    Employee getEmployee(Integer id);
}
