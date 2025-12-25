-- ============================================
-- Personnel Management System Database Schema
-- MySQL 5.7+
-- ============================================

drop database personmis;
CREATE DATABASE personmis CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
use personmis;

-- Drop tables if exist (in reverse order of dependencies)
DROP TABLE IF EXISTS `sys_resignation`;
DROP TABLE IF EXISTS `sys_job_transfer`;
DROP TABLE IF EXISTS `sys_probation`;
DROP TABLE IF EXISTS `sys_employee`;
DROP TABLE IF EXISTS `sys_position`;
DROP TABLE IF EXISTS `sys_department`;

-- ============================================
-- 1. Department Management Table
-- ============================================
CREATE TABLE `sys_department` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'Department ID',
    `name` VARCHAR(100) NOT NULL COMMENT 'Department Name',
    `parent_id` BIGINT(20) DEFAULT NULL COMMENT 'Parent Department ID (NULL for root departments)',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT 'Create Time',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update Time',
    PRIMARY KEY (`id`),
    KEY `idx_parent_id` (`parent_id`),
    KEY `idx_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Department Management Table';

-- ============================================
-- 2. Position (Job) Management Table
-- ============================================
CREATE TABLE `sys_position` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'Position ID',
    `name` VARCHAR(100) NOT NULL COMMENT 'Position Name',
    `level` VARCHAR(50) DEFAULT NULL COMMENT 'Position Level (e.g., Junior, Senior, Manager)',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT 'Create Time',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update Time',
    PRIMARY KEY (`id`),
    KEY `idx_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Position Management Table';

-- ============================================
-- 3. Employee Core Data Table
-- ============================================
CREATE TABLE `sys_employee` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'Employee ID',
    `name` VARCHAR(100) NOT NULL COMMENT 'Employee Name',
    `gender` VARCHAR(10) DEFAULT NULL COMMENT 'Gender (Male, Female, Other)',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT 'Phone Number',
    `dept_id` BIGINT(20) DEFAULT NULL COMMENT 'Current Department ID',
    `position_id` BIGINT(20) DEFAULT NULL COMMENT 'Current Position ID',
    `status` VARCHAR(20) NOT NULL DEFAULT 'Probation' COMMENT 'Employee Status: Probation, Active, Resigned',
    `join_date` DATE DEFAULT NULL COMMENT 'Join Date',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT 'Create Time',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update Time',
    PRIMARY KEY (`id`),
    KEY `idx_dept_id` (`dept_id`),
    KEY `idx_position_id` (`position_id`),
    KEY `idx_status` (`status`),
    KEY `idx_join_date` (`join_date`),
    CONSTRAINT `fk_employee_dept` FOREIGN KEY (`dept_id`) REFERENCES `sys_department` (`id`) ON DELETE SET NULL,
    CONSTRAINT `fk_employee_position` FOREIGN KEY (`position_id`) REFERENCES `sys_position` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Employee Core Data Table';

-- ============================================
-- 4. Probation Management Table
-- ============================================
CREATE TABLE `sys_probation` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'Probation Record ID',
    `employee_id` BIGINT(20) NOT NULL COMMENT 'Employee ID',
    `start_date` DATE NOT NULL COMMENT 'Probation Start Date',
    `end_date` DATE NOT NULL COMMENT 'Probation End Date',
    `result` VARCHAR(20) DEFAULT NULL COMMENT 'Probation Result: Pass, Fail, Extended',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT 'Remark',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT 'Create Time',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update Time',
    PRIMARY KEY (`id`),
    KEY `idx_employee_id` (`employee_id`),
    KEY `idx_start_date` (`start_date`),
    KEY `idx_end_date` (`end_date`),
    CONSTRAINT `fk_probation_employee` FOREIGN KEY (`employee_id`) REFERENCES `sys_employee` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Probation Management Table';

-- ============================================
-- 5. Job Transfer History Table
-- ============================================
CREATE TABLE `sys_job_transfer` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'Transfer Record ID',
    `employee_id` BIGINT(20) NOT NULL COMMENT 'Employee ID',
    `old_dept` BIGINT(20) DEFAULT NULL COMMENT 'Old Department ID',
    `new_dept` BIGINT(20) DEFAULT NULL COMMENT 'New Department ID',
    `old_pos` BIGINT(20) DEFAULT NULL COMMENT 'Old Position ID',
    `new_pos` BIGINT(20) DEFAULT NULL COMMENT 'New Position ID',
    `transfer_date` DATE NOT NULL COMMENT 'Transfer Date',
    `reason` VARCHAR(500) DEFAULT NULL COMMENT 'Transfer Reason',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT 'Create Time',
    PRIMARY KEY (`id`),
    KEY `idx_employee_id` (`employee_id`),
    KEY `idx_transfer_date` (`transfer_date`),
    CONSTRAINT `fk_transfer_employee` FOREIGN KEY (`employee_id`) REFERENCES `sys_employee` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_transfer_old_dept` FOREIGN KEY (`old_dept`) REFERENCES `sys_department` (`id`) ON DELETE SET NULL,
    CONSTRAINT `fk_transfer_new_dept` FOREIGN KEY (`new_dept`) REFERENCES `sys_department` (`id`) ON DELETE SET NULL,
    CONSTRAINT `fk_transfer_old_pos` FOREIGN KEY (`old_pos`) REFERENCES `sys_position` (`id`) ON DELETE SET NULL,
    CONSTRAINT `fk_transfer_new_pos` FOREIGN KEY (`new_pos`) REFERENCES `sys_position` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Job Transfer History Table';

-- ============================================
-- 6. Resignation Management Table
-- ============================================
CREATE TABLE `sys_resignation` (
    `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'Resignation Record ID',
    `employee_id` BIGINT(20) NOT NULL COMMENT 'Employee ID',
    `reason` VARCHAR(500) DEFAULT NULL COMMENT 'Resignation Reason',
    `resign_date` DATE NOT NULL COMMENT 'Resignation Date',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT 'Create Time',
    PRIMARY KEY (`id`),
    KEY `idx_employee_id` (`employee_id`),
    KEY `idx_resign_date` (`resign_date`),
    CONSTRAINT `fk_resignation_employee` FOREIGN KEY (`employee_id`) REFERENCES `sys_employee` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Resignation Management Table';

-- ============================================
-- Initial Data (Optional - for testing)
-- ============================================

-- Insert sample departments
INSERT INTO `sys_department` (`id`, `name`, `parent_id`) VALUES
(1, 'Headquarters', NULL),
(2, 'Human Resources', 1),
(3, 'Technology', 1),
(4, 'Finance', 1),
(5, 'Marketing', 1);

-- Insert sample positions
INSERT INTO `sys_position` (`id`, `name`, `level`) VALUES
(1, 'CEO', 'Executive'),
(2, 'CTO', 'Executive'),
(3, 'HR Manager', 'Manager'),
(4, 'Senior Developer', 'Senior'),
(5, 'Junior Developer', 'Junior'),
(6, 'Finance Manager', 'Manager'),
(7, 'Marketing Specialist', 'Junior');

