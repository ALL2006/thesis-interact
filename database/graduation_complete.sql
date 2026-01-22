-- =============================================
-- 毕业设计课题管理系统 - 完整数据库脚本
-- 数据库版本: MySQL 8.0+
-- 字符集: utf8mb4
-- =============================================

USE graduation;

-- =============================================
-- 用户表 (已存在，跳过创建)
-- =============================================

-- =============================================
-- 课题表 (已存在，跳过创建)
-- =============================================

-- =============================================
-- 选课表
-- =============================================
CREATE TABLE IF NOT EXISTS selection (
    selection_id INT PRIMARY KEY AUTO_INCREMENT,
    project_id INT NOT NULL,
    student_id INT NOT NULL,
    status ENUM('pending','approved','rejected','cancelled') DEFAULT 'pending',
    select_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_student (student_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- 答辩表
-- =============================================
CREATE TABLE IF NOT EXISTS defense (
    defense_id INT PRIMARY KEY AUTO_INCREMENT,
    project_id INT NOT NULL,
    student_id INT NOT NULL,
    defense_date DATE,
    defense_time TIME,
    defense_room VARCHAR(50),
    score DECIMAL(5,2),
    comment TEXT,
    status ENUM('scheduled','completed','absent') DEFAULT 'scheduled',
    INDEX idx_student (student_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- 进度表
-- =============================================
CREATE TABLE IF NOT EXISTS progress (
    progress_id INT PRIMARY KEY AUTO_INCREMENT,
    selection_id INT NOT NULL,
    week_number INT NOT NULL,
    content TEXT,
    teacher_comment TEXT,
    submit_time TIMESTAMP NULL,
    review_time TIMESTAMP NULL,
    INDEX idx_selection (selection_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- 文档表
-- =============================================
CREATE TABLE IF NOT EXISTS document (
    document_id INT PRIMARY KEY AUTO_INCREMENT,
    selection_id INT NOT NULL,
    doc_type ENUM('proposal','midterm','thesis','other') NOT NULL,
    file_name VARCHAR(255),
    file_path VARCHAR(500),
    upload_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('draft','submitted','reviewed') DEFAULT 'draft',
    INDEX idx_selection (selection_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- 插入选课数据
-- =============================================
INSERT INTO selection (project_id, student_id, status, select_time) VALUES
(1, 5, 'approved', '2024-12-01 10:00:00'),
(3, 1, 'approved', '2024-12-01 11:00:00'),
(2, 3, 'pending', '2024-12-02 09:00:00'),
(5, 2, 'pending', '2024-12-02 10:00:00'),
(6, 7, 'approved', '2024-12-03 09:00:00'),
(8, 4, 'pending', '2024-12-03 10:00:00'),
(9, 6, 'approved', '2024-12-04 09:00:00'),
(10, 8, 'pending', '2024-12-04 10:00:00');

-- =============================================
-- 插入答辩数据
-- =============================================
INSERT INTO defense (project_id, student_id, defense_date, defense_time, defense_room, status) VALUES
(1, 5, '2025-06-15', '09:00:00', 'A101', 'scheduled'),
(3, 1, '2025-06-15', '09:30:00', 'A101', 'scheduled'),
(6, 7, '2025-06-15', '10:00:00', 'A102', 'scheduled'),
(9, 6, '2025-06-15', '10:30:00', 'A102', 'scheduled');

-- =============================================
-- 插入进度数据
-- =============================================
INSERT INTO progress (selection_id, week_number, content, submit_time, review_time, teacher_comment) VALUES
(1, 1, '第一周：熟悉Spring Boot框架，搭建项目基础架构，完成数据库设计。', '2024-12-05 10:00:00', '2024-12-05 15:00:00', '架构设计合理，继续推进。'),
(1, 2, '第二周：完成用户模块和图书模块的开发，实现基本的增删改查功能。', '2024-12-12 10:00:00', '2024-12-12 16:00:00', '功能实现完整，注意代码规范。'),
(2, 1, '第一周：学习微信小程序开发框架，熟悉组件和API，完成项目搭建。', '2024-12-10 10:00:00', '2024-12-10 14:00:00', '基础扎实，可以开始功能开发。'),
(2, 2, '第二周：完成校园资讯和失物招领模块，实现前后端数据交互。', '2024-12-17 10:00:00', '2024-12-17 15:00:00', '功能正常运行，继续加油。');

-- =============================================
-- 插入文档数据
-- =============================================
INSERT INTO document (selection_id, doc_type, file_name, status) VALUES
(1, 'proposal', '开题报告.pdf', 'reviewed'),
(1, 'midterm', '中期检查.pdf', 'submitted'),
(2, 'proposal', '开题报告.docx', 'reviewed');

-- =============================================
-- 完成数据导入
-- =============================================
