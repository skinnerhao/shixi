package com.example.demo.service;

import com.example.demo.entity.Department;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author author
 * @since 2025-11-05
 */

public interface DepartmentService extends IService<Department> {
     boolean saveDepartment(Department department);
    boolean updateDepartment(Department department);
    Department getDepartment(Integer id);
    boolean removeDepartment(Integer id);

}
