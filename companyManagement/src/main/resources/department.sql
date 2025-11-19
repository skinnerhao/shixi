
    -- 创建数据库
CREATE DATABASE companyManagement DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

# --创建部门表
CREATE TABLE department (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '部门id',
    dept_name VARCHAR(255) NOT NULL COMMENT '部门名称',
    dept_code VARCHAR(255) NOT NULL COMMENT '部门编码(唯一)',
    management_id BIGINT COMMENT '部门经理id(关联员工id)',
    creat_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX `idx_dept_code` (`dept_code`)
);

-- 创建职位表
CREATE TABLE gangwei (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '职位id',
    position_name VARCHAR(255) NOT NULL COMMENT '职位名称',
    position_code VARCHAR(255) NOT NULL COMMENT '职位编码',
    dept_code VARCHAR(255) NOT NULL COMMENT '所属部门编码',
    creat_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_position_code(`position_code`),
    INDEX idx_dept_code(`dept_code`)
);
-- 创建员工表
CREATE TABLE employee(
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '员工id',
    employee_code VARCHAR(255) NOT NULL COMMENT '员工编码(唯一)',
    username VARCHAR(255) NOT NULL COMMENT '员工姓名',
    position_name VARCHAR(255) NOT NULL COMMENT '职位名称',
    position_code VARCHAR(255) NOT NULL COMMENT '职位编码',
    dept_code VARCHAR(255) NOT NULL COMMENT '部门编码',
    dept_name VARCHAR(255) NOT NULL COMMENT '部门名称',
    creat_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    status TINYINT(2) DEFAULT 0 COMMENT '员工状态（0：在职，1：离职，2休假）',
    phone_number VARCHAR(255) COMMENT '手机号',
    email VARCHAR(255) COMMENT '邮箱',
    INDEX idx_employee_code(`employee_code`),
    INDEX idx_dept_code(`dept_code`),
    INDEX idx_position_code(`position_code`)

);

    INSERT INTO department (dept_name, dept_code, management_id) VALUES
                                                                     ('人力资源部', 'HR001', 1),
                                                                     ('技术部', 'IT001', 2),
                                                                     ('财务部', 'FIN001', 3),
                                                                     ('市场部', 'MKT001', 4),
                                                                     ('运营部', 'OPS001', 5);
    INSERT INTO gangwei (position_name, position_code, dept_code) VALUES
                                                                      ('人事经理', 'HRM001', 'HR001'),
                                                                      ('Java开发工程师', 'JDEV001', 'IT001'),
                                                                      ('前端开发工程师', 'FDEV001', 'IT001'),
                                                                      ('财务经理', 'FINM001', 'FIN001'),
                                                                      ('市场专员', 'MKTS001', 'MKT001'),
                                                                      ('运营专员', 'OPSS001', 'OPS001');
    INSERT INTO employee (employee_code, username, position_name, position_code, dept_code, dept_name, status, phone_number, email) VALUES
                                                                                                                                        ('EMP001', '张三', '人事经理', 'HRM001', 'HR001', '人力资源部', 0, '13800138001', 'zhangsan@company.com'),
                                                                                                                                        ('EMP002', '李四', 'Java开发工程师', 'JDEV001', 'IT001', '技术部', 0, '13800138002', 'lisi@company.com'),
                                                                                                                                     ('EMP003', '王五', '前端开发工程师', 'FDEV001', 'IT001', '技术部', 0, '13800138003', 'wangwu@company.com'),
                                                                                                                                  ('EMP004', '赵六', '财务经理', 'FINM001', 'FIN001', '财务部', 0, '13800138004', 'zhaoliu@company.com'),
                                                                                                                                        ('EMP005', '钱七', '市场专员', 'MKTS001', 'MKT001', '市场部', 0, '13800138005', 'qianqi@company.com'),
                                                                                                                                        ('EMP006', '孙八', '运营专员', 'OPSS001', 'OPS001', '运营部', 1, '13800138006', 'sunba@company.com');
    ALTER TABLE employee MODIFY COLUMN status TINYINT(2) DEFAULT 0 COMMENT '员工状态（0：在职，1：离职，2休假）';

