-- =============================================
-- 毕业设计课题管理系统 - 协作交流版 数据库脚本
-- 数据库版本: MySQL 8.0+
-- 字符集: utf8mb4
-- =============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS graduation_db_collab
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE graduation_db_collab;

-- =============================================
-- 删除已存在的表（按依赖顺序）
-- =============================================
DROP TABLE IF EXISTS group_member;
DROP TABLE IF EXISTS project_group;
DROP TABLE IF EXISTS appointment;
DROP TABLE IF EXISTS forum_post;
DROP TABLE IF EXISTS document;
DROP TABLE IF EXISTS defense;
DROP TABLE IF EXISTS progress;
DROP TABLE IF EXISTS selection;
DROP TABLE IF EXISTS project;
DROP TABLE IF EXISTS user;

-- =============================================
-- 用户表
-- =============================================
CREATE TABLE user (
    user_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) UNIQUE NOT NULL COMMENT '用户名',
    password VARCHAR(32) NOT NULL COMMENT '密码(MD5加密)',
    real_name VARCHAR(100) NOT NULL COMMENT '真实姓名',
    role ENUM('admin','teacher','student') NOT NULL COMMENT '角色: admin-管理员, teacher-教师, student-学生',
    major VARCHAR(100) COMMENT '专业',
    class_name VARCHAR(50) COMMENT '班级',
    phone VARCHAR(20) COMMENT '电话',
    email VARCHAR(100) COMMENT '邮箱',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_username (username),
    INDEX idx_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- =============================================
-- 课题表
-- =============================================
CREATE TABLE project (
    project_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '课题ID',
    title VARCHAR(200) NOT NULL COMMENT '课题标题',
    description TEXT COMMENT '课题描述',
    teacher_id INT NOT NULL COMMENT '指导教师ID',
    category VARCHAR(50) COMMENT '课题分类',
    difficulty ENUM('easy','medium','hard') DEFAULT 'medium' COMMENT '难度: easy-简单, medium-中等, hard-困难',
    max_students INT DEFAULT 1 COMMENT '最大学生数',
    current_students INT DEFAULT 0 COMMENT '当前学生数',
    status ENUM('draft','published','closed','completed') DEFAULT 'draft' COMMENT '状态: draft-草稿, published-已发布, closed-已关闭, completed-已完成',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (teacher_id) REFERENCES user(user_id) ON DELETE CASCADE,
    INDEX idx_status (status),
    INDEX idx_teacher (teacher_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='课题表';

-- =============================================
-- 选课表
-- =============================================
CREATE TABLE selection (
    selection_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '选题ID',
    project_id INT NOT NULL COMMENT '课题ID',
    student_id INT NOT NULL COMMENT '学生ID',
    status ENUM('pending','approved','rejected','cancelled') DEFAULT 'pending' COMMENT '状态: pending-待审核, approved-已批准, rejected-已拒绝, cancelled-已取消',
    select_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '选课时间',
    FOREIGN KEY (project_id) REFERENCES project(project_id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES user(user_id) ON DELETE CASCADE,
    UNIQUE KEY uk_student_project (student_id, project_id),
    INDEX idx_student (student_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='选课表';

-- =============================================
-- 进度表
-- =============================================
CREATE TABLE progress (
    progress_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '进度ID',
    selection_id INT NOT NULL COMMENT '选题ID',
    week_number INT NOT NULL COMMENT '周数',
    content TEXT COMMENT '周报内容',
    teacher_comment TEXT COMMENT '教师评语',
    submit_time TIMESTAMP NULL COMMENT '提交时间',
    review_time TIMESTAMP NULL COMMENT '批阅时间',
    FOREIGN KEY (selection_id) REFERENCES selection(selection_id) ON DELETE CASCADE,
    INDEX idx_selection (selection_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='进度表';

-- =============================================
-- 答辩表
-- =============================================
CREATE TABLE defense (
    defense_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '答辩ID',
    project_id INT NOT NULL COMMENT '课题ID',
    student_id INT NOT NULL COMMENT '学生ID',
    defense_date DATE COMMENT '答辩日期',
    defense_time TIME COMMENT '答辩时间',
    defense_room VARCHAR(50) COMMENT '答辩教室',
    score DECIMAL(5,2) COMMENT '答辩成绩',
    comment TEXT COMMENT '答辩评语',
    status ENUM('scheduled','completed','absent') DEFAULT 'scheduled' COMMENT '状态: scheduled-已安排, completed-已完成, absent-缺席',
    FOREIGN KEY (project_id) REFERENCES project(project_id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES user(user_id) ON DELETE CASCADE,
    INDEX idx_student (student_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='答辩表';

-- =============================================
-- 文档表
-- =============================================
CREATE TABLE document (
    document_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '文档ID',
    selection_id INT NOT NULL COMMENT '选题ID',
    doc_type ENUM('proposal','midterm','thesis','other') NOT NULL COMMENT '文档类型: proposal-开题报告, midterm-中期检查, thesis-论文, other-其他',
    file_name VARCHAR(255) COMMENT '文件名',
    file_path VARCHAR(500) COMMENT '文件路径',
    upload_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '上传时间',
    status ENUM('draft','submitted','reviewed') DEFAULT 'draft' COMMENT '状态: draft-草稿, submitted-已提交, reviewed-已批阅',
    FOREIGN KEY (selection_id) REFERENCES selection(selection_id) ON DELETE CASCADE,
    INDEX idx_selection (selection_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文档表';

-- =============================================
-- 论坛帖子表 (新增)
-- =============================================
CREATE TABLE forum_post (
    post_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '帖子ID',
    project_id INT NOT NULL COMMENT '课题ID',
    user_id INT NOT NULL COMMENT '发帖人ID',
    title VARCHAR(200) COMMENT '标题',
    content TEXT NOT NULL COMMENT '内容',
    parent_id INT DEFAULT NULL COMMENT '父帖子ID（用于回复）',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (project_id) REFERENCES project(project_id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES user(user_id) ON DELETE CASCADE,
    FOREIGN KEY (parent_id) REFERENCES forum_post(post_id) ON DELETE CASCADE,
    INDEX idx_project (project_id),
    INDEX idx_user (user_id),
    INDEX idx_parent (parent_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='论坛帖子表';

-- =============================================
-- 项目小组表 (新增)
-- =============================================
CREATE TABLE project_group (
    group_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '小组ID',
    project_id INT NOT NULL COMMENT '课题ID',
    leader_id INT NOT NULL COMMENT '组长ID',
    group_name VARCHAR(100) COMMENT '小组名称',
    max_members INT DEFAULT 3 COMMENT '最大成员数',
    description TEXT COMMENT '小组描述',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (project_id) REFERENCES project(project_id) ON DELETE CASCADE,
    FOREIGN KEY (leader_id) REFERENCES user(user_id) ON DELETE CASCADE,
    INDEX idx_project (project_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='项目小组表';

-- =============================================
-- 小组成员表 (新增)
-- =============================================
CREATE TABLE group_member (
    gm_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '成员ID',
    group_id INT NOT NULL COMMENT '小组ID',
    student_id INT NOT NULL COMMENT '学生ID',
    role VARCHAR(50) DEFAULT 'member' COMMENT '角色: leader-组长, member-成员',
    join_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '加入时间',
    FOREIGN KEY (group_id) REFERENCES project_group(group_id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES user(user_id) ON DELETE CASCADE,
    UNIQUE KEY uk_student_group (student_id, group_id),
    INDEX idx_group (group_id),
    INDEX idx_student (student_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='小组成员表';

-- =============================================
-- 预约表 (新增)
-- =============================================
CREATE TABLE appointment (
    apt_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '预约ID',
    teacher_id INT NOT NULL COMMENT '教师ID',
    student_id INT NOT NULL COMMENT '学生ID',
    apt_date DATE NOT NULL COMMENT '预约日期',
    apt_time TIME NOT NULL COMMENT '预约时间',
    duration INT DEFAULT 30 COMMENT '时长（分钟）',
    status ENUM('pending','confirmed','cancelled','completed') DEFAULT 'pending' COMMENT '状态',
    notes TEXT COMMENT '备注说明',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (teacher_id) REFERENCES user(user_id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES user(user_id) ON DELETE CASCADE,
    INDEX idx_teacher (teacher_id),
    INDEX idx_student (student_id),
    INDEX idx_datetime (apt_date, apt_time),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='预约表';

-- =============================================
-- 初始数据
-- =============================================

-- 插入管理员账号 (密码: admin)
INSERT INTO user (username, password, real_name, role, phone, email) VALUES
('admin', '21232f297a57a5a743894a0e4a801fc3', '系统管理员', 'admin', '13800000001', 'admin@school.edu.cn');

-- 插入教师账号 (密码: admin)
INSERT INTO user (username, password, real_name, role, major, phone, email) VALUES
('teacher1', '21232f297a57a5a743894a0e4a801fc3', '张教授', 'teacher', '计算机科学与技术', '13800000002', 'zhang@school.edu.cn'),
('teacher2', '21232f297a57a5a743894a0e4a801fc3', '李老师', 'teacher', '软件工程', '13800000003', 'li@school.edu.cn'),
('teacher3', '21232f297a57a5a743894a0e4a801fc3', '王副教授', 'teacher', '人工智能', '13800000004', 'wang@school.edu.cn');

-- 插入学生账号 (密码: admin)
INSERT INTO user (username, password, real_name, role, major, class_name, phone, email) VALUES
('student1', '21232f297a57a5a743894a0e4a801fc3', '刘同学', 'student', '计算机科学与技术', '计科2101', '13900000001', 'liu@student.edu.cn'),
('student2', '21232f297a57a5a743894a0e4a801fc3', '陈同学', 'student', '软件工程', '软工2101', '13900000002', 'chen@student.edu.cn'),
('student3', '21232f297a57a5a743894a0e4a801fc3', '杨同学', 'student', '人工智能', '智能2101', '13900000003', 'yang@student.edu.cn'),
('student4', '21232f297a57a5a743894a0e4a801fc3', '赵同学', 'student', '计算机科学与技术', '计科2101', '13900000004', 'zhao@student.edu.cn'),
('student5', '21232f297a57a5a743894a0e4a801fc3', '黄同学', 'student', '软件工程', '软工2101', '13900000005', 'huang@student.edu.cn');

-- 插入示例课题
INSERT INTO project (title, description, teacher_id, category, difficulty, max_students, status) VALUES
('基于Spring Boot的图书管理系统设计与实现', '采用Spring Boot+Vue技术栈，设计并实现一个功能完善的图书管理系统，包括图书借阅、读者管理、统计分析等功能。', 2, 'Web开发', 'medium', 2, 'published'),
('深度学习在图像识别中的应用研究', '研究卷积神经网络在图像分类中的应用，使用TensorFlow或PyTorch框架实现，并在公开数据集上进行验证。', 4, '人工智能', 'hard', 1, 'published'),
('基于微信小程序的校园服务平台开发', '开发一个校园服务类微信小程序，包括校园资讯、失物招领、二手交易等功能模块。', 3, '移动开发', 'medium', 2, 'published'),
('企业级CRM客户关系管理系统', '基于Java Web技术开发一套企业级CRM系统，包含客户管理、销售管理、数据报表等功能。', 2, '企业管理', 'medium', 1, 'published'),
('推荐算法研究与实现', '研究协同过滤、内容推荐等推荐算法，并在电影推荐场景中进行实现和对比分析。', 4, '数据科学', 'hard', 1, 'published'),
('在线考试系统设计与实现', '设计并实现一个在线考试系统，支持题库管理、自动组卷、在线答题、自动阅卷等功能。', 3, 'Web开发', 'medium', 2, 'published'),
('物联网智能家居控制系统', '基于物联网技术设计智能家居控制系统，实现远程控制、传感器数据采集、场景联动等功能。', 2, '物联网', 'hard', 1, 'published'),
('基于区块链的电子投票系统', '研究区块链技术在电子投票领域的应用，设计一个安全、透明的电子投票系统。', 4, '区块链', 'hard', 1, 'published');

-- 插入示例选课记录（部分已批准，部分待审核）
INSERT INTO selection (project_id, student_id, status, select_time) VALUES
(1, 5, 'approved', '2024-12-01 10:00:00'),
(3, 1, 'approved', '2024-12-01 11:00:00'),
(2, 3, 'pending', '2024-12-02 09:00:00'),
(5, 2, 'pending', '2024-12-02 10:00:00');

-- 插入示例进度记录
INSERT INTO progress (selection_id, week_number, content, submit_time, review_time, teacher_comment) VALUES
(1, 1, '第一周：熟悉Spring Boot框架，搭建项目基础架构，完成数据库设计。', '2024-12-05 10:00:00', '2024-12-05 15:00:00', '架构设计合理，继续推进。'),
(1, 2, '第二周：完成用户模块和图书模块的开发，实现基本的增删改查功能。', '2024-12-12 10:00:00', '2024-12-12 16:00:00', '功能实现完整，注意代码规范。'),
(1, 3, '第三周：完善借阅功能，添加图书检索和分类浏览功能，优化前端页面。', '2024-12-19 10:00:00', '2024-12-19 15:30:00', '界面美观度有所提升，建议加强异常处理。'),
(2, 1, '第一周：学习微信小程序开发框架，熟悉组件和API，完成项目搭建。', '2024-12-10 10:00:00', '2024-12-10 14:00:00', '基础扎实，可以开始功能开发。'),
(2, 2, '第二周：完成校园资讯和失物招领模块，实现前后端数据交互。', '2024-12-17 10:00:00', '2024-12-17 15:00:00', '功能正常运行，继续加油。');

-- 插入示例答辩安排
INSERT INTO defense (project_id, student_id, defense_date, defense_time, defense_room, status) VALUES
(1, 5, '2025-06-15', '09:00:00', 'A101', 'scheduled'),
(3, 1, '2025-06-15', '09:30:00', 'A101', 'scheduled');

-- 插入示例文档记录
INSERT INTO document (selection_id, doc_type, file_name, status) VALUES
(1, 'proposal', '开题报告_黄同学.pdf', 'reviewed'),
(1, 'midterm', '中期检查_黄同学.pdf', 'submitted'),
(2, 'proposal', '开题报告_刘同学.docx', 'reviewed');

-- =============================================
-- 新增功能初始数据
-- =============================================

-- 插入示例论坛帖子
INSERT INTO forum_post (project_id, user_id, title, content, parent_id) VALUES
(1, 5, '关于数据库设计的问题', '老师，我在设计图书分类表的时候，不确定应该用无限分类还是固定层级，请问有什么建议吗？', NULL),
(1, 2, '回复: 关于数据库设计的问题', '对于图书分类，建议使用固定层级结构即可，通常3级分类足够：一级分类（如计算机、文学）、二级分类（如编程、小说）、三级分类（如Java、科幻小说）。这样查询更简单高效。', 1),
(3, 1, '微信小程序授权登录问题', '在实现微信授权登录时遇到了一些问题，获取用户信息接口返回的数据不完整，请问如何解决？', NULL),
(1, 5, 'Re: 关于数据库设计的问题', '谢谢老师的建议，我会按照固定层级来设计数据库结构。', 2);

-- 插入示例项目小组
INSERT INTO project_group (project_id, leader_id, group_name, max_members, description) VALUES
(1, 5, '图书管理系统开发组', 3, '共同开发基于Spring Boot的图书管理系统'),
(3, 1, '校园服务平台小组', 2, '微信小程序校园服务开发');

-- 插入示例小组成员
INSERT INTO group_member (group_id, student_id, role) VALUES
(1, 5, 'leader'),
(1, 4, 'member'),
(2, 1, 'leader');

-- 插入示例预约记录
INSERT INTO appointment (teacher_id, student_id, apt_date, apt_time, duration, status, notes) VALUES
(2, 5, '2025-01-25', '10:00:00', 30, 'confirmed', '讨论数据库设计方案'),
(3, 1, '2025-01-26', '14:00:00', 30, 'pending', '咨询微信小程序开发问题'),
(2, 3, '2025-01-27', '09:00:00', 45, 'pending', '请教深度学习相关问题');

-- =============================================
-- 默认账号密码: admin
-- 管理员: admin / admin
-- 教师: teacher1, teacher2, teacher3 / admin
-- 学生: student1, student2, student3, student4, student5 / admin
-- =============================================
