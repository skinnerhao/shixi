CREATE DATABASE IF NOT EXISTS user_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;//设置默认字符集，支持更多Unicode字符，设置排序规则
USE user_system;
CREATE TABLE IF NOT EXISTS `region` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '区域ID',
  `name` varchar(255) NOT NULL COMMENT '区域名称',
  `code` varchar(255) NOT NULL COMMENT '区域编码',
    `parent_id` bigint(20)  DEFAULT NULL COMMENT '父级区域ID',
    `level` int(11) NOT NULL COMMENT '区域等级',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` tinyint(1) DEFAULT '0' COMMENT '是否删除（0：未删除，1：已删除）',

  PRIMARY KEY (`id`),
  UNIQUE KEY `us_code` (`code`),/*唯一索引*/
  KEY `us_parent_id` (`parent_id`)/*字段创建普通索引提高父子级关联查询效率*/
)ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='区域表';/*使用InnoDB引擎支持事务和外键*/


CREATE TABLE IF NOT EXISTS `user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(255) NOT NULL COMMENT '用户名',
  `gender` tinyint(1) NOT NULL COMMENT '性别（0：女，1：男）',
  `birth_date` date DEFAULT NULL COMMENT '出生日期',
  `province_id` bigint(20) DEFAULT NULL COMMENT '省份 ID',
   `city_id` bigint(20) DEFAULT NULL COMMENT '城市 ID',
    `district_id` bigint(20) DEFAULT NULL COMMENT '区县 ID',
  `address` varchar(255) DEFAULT NULL COMMENT '详细地址',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
 `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '是否删除（0：未删除，1：已删除）',

    PRIMARY KEY (`id`),
    KEY `us_province_id` (`province_id`),
    KEY `us_city_id` (`city_id`),
    KEY `us_district_id` (`district_id`)
  )ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='区域表';

-- 添加些测试数据
INSERT INTO region (name, code, parent_id, level) VALUES
('北京', '110000',NULL, 1),
('天津', '120000',  NULL, 1),
('河北', '130000', NULL, 1),
('山西', '140000', NULL, 1),
('内蒙古', '150000', NULL, 1),
('辽宁', '210000', NULL, 1),
('吉林', '220000', NULL, 1);
INSERT INTO region (name, code, parent_id, level) VALUES
('北京', '110100', 110000, 2);
INSERT INTO region (name, code, parent_id, level) VALUES
 ('东城区', '110101', 110100, 3),
('海淀区', '110105', 110100, 3),
('朝阳区', '110106', 110100, 3);

USE user_system;
INSERT INTO user (username, gender, birth_date, province_id, city_id, district_id, address , balance ,deleted) VALUES
('张三', 1, '1990-01-01', 110100, 110101, 11010101, '北京东城区', 200.00, 1),
('李四', 0, '1991-01-01', 110100, 110101, 11010101, '北京东城区',200.00,0),
('王五', 1, '1992-01-01', 110100, 110101, 11010101, '北京东城区', 200.00,0);


-- 创建h2_user表

-- 创建h2_user表
CREATE TABLE `h2_user` (
                           id BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
                           name VARCHAR(255) NOT NULL COMMENT '用户姓名',
                           email VARCHAR(255) DEFAULT NULL COMMENT '用户邮箱',
                           age INT DEFAULT NULL COMMENT '用户年龄',
                           PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='H2用户表';

-- 插入测试数据
INSERT INTO `h2_user` (name, email, age) VALUES
                                             ('张三', 'zhangsan@example.com', 25),
                                             ('李四', 'lisi@example.com', 30),
                                             ('王五', 'wangwu@invalid', 28),
                                             ('赵六', 'zhaoliu@example.com', 35),
                                             ('钱七', 'qianqi', 22),
                                             ('孙八', 'sunba@example.com', 27),
                                             ('周九', 'zhoujiu@example.com', 31),
                                             ('吴十', 'wushi@example.com', 29),
                                             ('郑十一', 'zhengshiyi@example.com', 26),
                                             ('王十二', 'wangshier', 33);

Alter TABLE  `user`
ADD COLUMN `balance` decimal(10,2) NOT NULL DEFAULT 0.00 COMMENT '用户余额';

ALTER TABLE `user`
ADD COLUMN `Status` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否冻结（0：正常，1：异常）';

ALTER TABLE user ADD COLUMN version INT DEFAULT 0;
