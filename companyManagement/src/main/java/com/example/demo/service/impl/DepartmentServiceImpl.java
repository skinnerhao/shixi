package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.entity.Department;
import com.example.demo.entity.Employee;
import com.example.demo.mapper.DepartmentMapper;
import com.example.demo.mapper.EmployeeMapper;
import com.example.demo.service.DepartmentService;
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
@Service
@Data
public class DepartmentServiceImpl extends ServiceImpl<DepartmentMapper, Department> implements DepartmentService {
    @Resource
    private DepartmentMapper departmentMapper;
    @Resource
    private EmployeeMapper employeeMapper; // 注入 EmployeeMapper 实例
    //部门添加
      @Override
      @Transactional(rollbackFor = Exception.class)
      public boolean saveDepartment(Department department) {
          department.setCreatTime(LocalDateTime.now());
          department.setUpdateTime(LocalDateTime.now());
          return save(department);
      }
      //部门修改
      @Override
      @Transactional(rollbackFor = Exception.class)
      public boolean updateDepartment(Department department) {
          department.setUpdateTime(LocalDateTime.now());
          return updateById(department);
      }
      //根据id查部门
      @Override
      @Transactional(rollbackFor = Exception.class)
      public Department getDepartment(Integer id) {
          Department department = getById(id);
          if (department == null ){
              throw new RuntimeException("部门不存在");
          }
          return department;
      }
      //删除部门，部门有人的时候无法删除
      @Override
      @Transactional(rollbackFor = Exception.class)
      public boolean removeDepartment(Integer id) {
          Department department = getById(id);
          if (department == null ){
              throw new RuntimeException("部门不存在");
          }
          QueryWrapper<Employee> queryWrapper = new QueryWrapper<>();
          queryWrapper.eq("dept_code",department.getDeptCode());
          Long count = employeeMapper.selectCount(queryWrapper);
          if(count > 0){
              throw new RuntimeException("部门有员工，无法删除");
          }
          return removeById(id);
      }
}
