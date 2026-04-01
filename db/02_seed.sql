-- 最小初始化数据（MySQL 8）
-- 使用前请先执行 01_schema.sql
-- 注意：示例密码哈希仅用于开发演示，请在生产环境替换

SET NAMES utf8mb4;

INSERT INTO sys_user (username, password_hash, real_name, role, status)
VALUES
('admin', 'e10adc3949ba59abbe56e057f20f883e', '系统管理员', 'ADMIN', 1),
('teacher_zhang', 'e10adc3949ba59abbe56e057f20f883e', '张老师', 'TEACHER', 1),
('stu_li', 'e10adc3949ba59abbe56e057f20f883e', '李同学', 'STUDENT', 1)
ON DUPLICATE KEY UPDATE
updated_at = CURRENT_TIMESTAMP;

INSERT INTO school_class (class_code, class_name, grade_level, teacher_id, status)
SELECT 'C2026-01', '2026级1班', 7, u.id, 1
FROM sys_user u
WHERE u.username = 'teacher_zhang'
ON DUPLICATE KEY UPDATE
updated_at = CURRENT_TIMESTAMP;

INSERT INTO student_profile (user_id, student_no, class_id, enroll_year)
SELECT stu.id, 'S20260001', c.id, 2026
FROM sys_user stu
JOIN school_class c ON c.class_code = 'C2026-01'
WHERE stu.username = 'stu_li'
ON DUPLICATE KEY UPDATE
updated_at = CURRENT_TIMESTAMP;

INSERT INTO subject (subject_code, subject_name, status)
VALUES
('MATH', '数学', 1),
('CHN', '语文', 1),
('ENG', '英语', 1)
ON DUPLICATE KEY UPDATE
updated_at = CURRENT_TIMESTAMP;
