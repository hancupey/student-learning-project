-- 学习题库/学习辅导 App 数据库设计（MySQL 8）
-- 建库后执行本脚本：
--   CREATE DATABASE IF NOT EXISTS student_learning DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
--   USE student_learning;

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- =========================
-- 1. 用户与组织
-- =========================

CREATE TABLE IF NOT EXISTS sys_user (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    username          VARCHAR(50) NOT NULL UNIQUE COMMENT '登录用户名',
    password_hash     VARCHAR(128) NOT NULL COMMENT '密码哈希',
    real_name         VARCHAR(50) NOT NULL COMMENT '姓名',
    role              VARCHAR(20) NOT NULL COMMENT '角色: STUDENT/TEACHER/ADMIN',
    phone             VARCHAR(20) NULL COMMENT '手机号',
    email             VARCHAR(100) NULL COMMENT '邮箱',
    status            TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1启用 0禁用',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_user_role_status (role, status)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '系统用户表';

CREATE TABLE IF NOT EXISTS school_class (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    class_code        VARCHAR(30) NOT NULL UNIQUE COMMENT '班级编码',
    class_name        VARCHAR(100) NOT NULL COMMENT '班级名称',
    grade_level       TINYINT NOT NULL COMMENT '年级: 1-12',
    teacher_id        BIGINT NULL COMMENT '班主任ID',
    status            TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1启用 0停用',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_class_teacher FOREIGN KEY (teacher_id) REFERENCES sys_user (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '班级表';

CREATE TABLE IF NOT EXISTS student_profile (
    user_id            BIGINT PRIMARY KEY COMMENT '学生用户ID',
    student_no         VARCHAR(30) NOT NULL UNIQUE COMMENT '学号',
    class_id           BIGINT NOT NULL COMMENT '班级ID',
    enroll_year        YEAR NULL COMMENT '入学年份',
    created_at         DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at         DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_student_user FOREIGN KEY (user_id) REFERENCES sys_user (id),
    CONSTRAINT fk_student_class FOREIGN KEY (class_id) REFERENCES school_class (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '学生档案表';

-- =========================
-- 2. 学科/知识点/题库
-- =========================

CREATE TABLE IF NOT EXISTS subject (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    subject_code      VARCHAR(30) NOT NULL UNIQUE COMMENT '学科编码',
    subject_name      VARCHAR(50) NOT NULL COMMENT '学科名称',
    status            TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1启用 0停用',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '学科表';

CREATE TABLE IF NOT EXISTS knowledge_point (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    subject_id        BIGINT NOT NULL COMMENT '学科ID',
    parent_id         BIGINT NULL COMMENT '父知识点ID',
    kp_code           VARCHAR(50) NOT NULL UNIQUE COMMENT '知识点编码',
    kp_name           VARCHAR(100) NOT NULL COMMENT '知识点名称',
    level_no          TINYINT NOT NULL DEFAULT 1 COMMENT '层级',
    sort_no           INT NOT NULL DEFAULT 0 COMMENT '排序号',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_kp_subject FOREIGN KEY (subject_id) REFERENCES subject (id),
    CONSTRAINT fk_kp_parent FOREIGN KEY (parent_id) REFERENCES knowledge_point (id),
    INDEX idx_kp_subject_parent (subject_id, parent_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '知识点表';

CREATE TABLE IF NOT EXISTS question (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    subject_id        BIGINT NOT NULL COMMENT '学科ID',
    kp_id             BIGINT NULL COMMENT '知识点ID',
    question_type     VARCHAR(20) NOT NULL COMMENT '题型: SINGLE/MULTI/JUDGE/FILL/SHORT',
    stem              TEXT NOT NULL COMMENT '题干',
    analysis          TEXT NULL COMMENT '解析',
    difficulty        TINYINT NOT NULL DEFAULT 3 COMMENT '难度: 1-5',
    score             DECIMAL(5,2) NOT NULL DEFAULT 1.00 COMMENT '建议分值',
    source            VARCHAR(100) NULL COMMENT '题目来源',
    status            TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1可用 0停用',
    created_by        BIGINT NOT NULL COMMENT '创建人',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_question_subject FOREIGN KEY (subject_id) REFERENCES subject (id),
    CONSTRAINT fk_question_kp FOREIGN KEY (kp_id) REFERENCES knowledge_point (id),
    CONSTRAINT fk_question_creator FOREIGN KEY (created_by) REFERENCES sys_user (id),
    INDEX idx_question_subject_type (subject_id, question_type),
    INDEX idx_question_kp_diff (kp_id, difficulty),
    INDEX idx_question_status (status)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '题目主表';

CREATE TABLE IF NOT EXISTS question_option (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    question_id       BIGINT NOT NULL COMMENT '题目ID',
    option_label      VARCHAR(5) NOT NULL COMMENT '选项标记: A/B/C/D',
    option_content    TEXT NOT NULL COMMENT '选项内容',
    is_correct        TINYINT NOT NULL DEFAULT 0 COMMENT '是否正确: 1是 0否',
    sort_no           TINYINT NOT NULL DEFAULT 1 COMMENT '排序号',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    CONSTRAINT fk_qo_question FOREIGN KEY (question_id) REFERENCES question (id) ON DELETE CASCADE,
    UNIQUE KEY uk_qo_question_label (question_id, option_label),
    INDEX idx_qo_question (question_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '题目选项表';

CREATE TABLE IF NOT EXISTS question_answer (
    question_id       BIGINT PRIMARY KEY COMMENT '题目ID',
    answer_text       TEXT NOT NULL COMMENT '标准答案（选择题可存A|B格式）',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_qa_question FOREIGN KEY (question_id) REFERENCES question (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '题目标准答案表';

-- =========================
-- 3. 试卷/作业/发布
-- =========================

CREATE TABLE IF NOT EXISTS paper (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    paper_code        VARCHAR(50) NOT NULL UNIQUE COMMENT '试卷编码',
    paper_name        VARCHAR(200) NOT NULL COMMENT '试卷名称',
    subject_id        BIGINT NOT NULL COMMENT '学科ID',
    total_score       DECIMAL(6,2) NOT NULL DEFAULT 0.00 COMMENT '总分',
    duration_min      INT NOT NULL DEFAULT 0 COMMENT '建议时长(分钟)',
    status            TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1启用 0停用',
    created_by        BIGINT NOT NULL COMMENT '创建人',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_paper_subject FOREIGN KEY (subject_id) REFERENCES subject (id),
    CONSTRAINT fk_paper_creator FOREIGN KEY (created_by) REFERENCES sys_user (id),
    INDEX idx_paper_subject_status (subject_id, status)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '试卷表';

CREATE TABLE IF NOT EXISTS paper_question (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    paper_id          BIGINT NOT NULL COMMENT '试卷ID',
    question_id       BIGINT NOT NULL COMMENT '题目ID',
    score             DECIMAL(5,2) NOT NULL DEFAULT 1.00 COMMENT '本题分值',
    sort_no           INT NOT NULL DEFAULT 1 COMMENT '题目顺序',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    CONSTRAINT fk_pq_paper FOREIGN KEY (paper_id) REFERENCES paper (id) ON DELETE CASCADE,
    CONSTRAINT fk_pq_question FOREIGN KEY (question_id) REFERENCES question (id),
    UNIQUE KEY uk_pq_paper_question (paper_id, question_id),
    INDEX idx_pq_paper_sort (paper_id, sort_no)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '试卷题目关系表';

CREATE TABLE IF NOT EXISTS assignment (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    assignment_code   VARCHAR(50) NOT NULL UNIQUE COMMENT '作业编码',
    assignment_name   VARCHAR(200) NOT NULL COMMENT '作业名称',
    class_id          BIGINT NOT NULL COMMENT '班级ID',
    paper_id          BIGINT NOT NULL COMMENT '试卷ID',
    teacher_id        BIGINT NOT NULL COMMENT '发布教师ID',
    publish_time      DATETIME NOT NULL COMMENT '发布时间',
    deadline_time     DATETIME NOT NULL COMMENT '截止时间',
    allow_redo        TINYINT NOT NULL DEFAULT 0 COMMENT '是否允许重做: 1是 0否',
    status            TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1进行中 2已截止 0已关闭',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_asg_class FOREIGN KEY (class_id) REFERENCES school_class (id),
    CONSTRAINT fk_asg_paper FOREIGN KEY (paper_id) REFERENCES paper (id),
    CONSTRAINT fk_asg_teacher FOREIGN KEY (teacher_id) REFERENCES sys_user (id),
    INDEX idx_asg_class_status (class_id, status),
    INDEX idx_asg_deadline (deadline_time)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '作业发布表';

CREATE TABLE IF NOT EXISTS assignment_student (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    assignment_id     BIGINT NOT NULL COMMENT '作业ID',
    student_id        BIGINT NOT NULL COMMENT '学生ID(sys_user.id)',
    attempt_no        INT NOT NULL DEFAULT 1 COMMENT '第几次作答',
    start_time        DATETIME NULL COMMENT '开始时间',
    submit_time       DATETIME NULL COMMENT '提交时间',
    objective_score   DECIMAL(6,2) NOT NULL DEFAULT 0.00 COMMENT '客观题得分',
    subjective_score  DECIMAL(6,2) NOT NULL DEFAULT 0.00 COMMENT '主观题得分',
    total_score       DECIMAL(6,2) NOT NULL DEFAULT 0.00 COMMENT '总得分',
    progress_pct      DECIMAL(5,2) NOT NULL DEFAULT 0.00 COMMENT '完成度百分比',
    status            TINYINT NOT NULL DEFAULT 0 COMMENT '状态: 0未开始 1进行中 2已提交 3已批改',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_as_student_asg FOREIGN KEY (assignment_id) REFERENCES assignment (id) ON DELETE CASCADE,
    CONSTRAINT fk_as_student_user FOREIGN KEY (student_id) REFERENCES sys_user (id),
    UNIQUE KEY uk_as_student_attempt (assignment_id, student_id, attempt_no),
    INDEX idx_as_student_status (student_id, status)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '学生作业实例表';

CREATE TABLE IF NOT EXISTS answer_record (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    assignment_student_id BIGINT NOT NULL COMMENT '学生作业实例ID',
    question_id       BIGINT NOT NULL COMMENT '题目ID',
    answer_content    TEXT NULL COMMENT '学生答案',
    is_correct        TINYINT NULL COMMENT '是否正确(客观题): 1是 0否',
    earned_score      DECIMAL(5,2) NOT NULL DEFAULT 0.00 COMMENT '得分',
    reviewed_by       BIGINT NULL COMMENT '批改人',
    reviewed_at       DATETIME NULL COMMENT '批改时间',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_ar_as FOREIGN KEY (assignment_student_id) REFERENCES assignment_student (id) ON DELETE CASCADE,
    CONSTRAINT fk_ar_question FOREIGN KEY (question_id) REFERENCES question (id),
    CONSTRAINT fk_ar_reviewer FOREIGN KEY (reviewed_by) REFERENCES sys_user (id),
    UNIQUE KEY uk_ar_as_question (assignment_student_id, question_id),
    INDEX idx_ar_question (question_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '答题记录表';

-- =========================
-- 4. 学习轨迹/错题
-- =========================

CREATE TABLE IF NOT EXISTS learning_session (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    student_id        BIGINT NOT NULL COMMENT '学生ID',
    subject_id        BIGINT NOT NULL COMMENT '学科ID',
    session_type      VARCHAR(20) NOT NULL COMMENT '学习类型: PRACTICE/REVIEW/EXAM',
    started_at        DATETIME NOT NULL COMMENT '开始时间',
    ended_at          DATETIME NULL COMMENT '结束时间',
    total_questions   INT NOT NULL DEFAULT 0 COMMENT '总题数',
    correct_count     INT NOT NULL DEFAULT 0 COMMENT '正确数',
    accuracy_rate     DECIMAL(5,2) NOT NULL DEFAULT 0.00 COMMENT '正确率%',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    CONSTRAINT fk_ls_student FOREIGN KEY (student_id) REFERENCES sys_user (id),
    CONSTRAINT fk_ls_subject FOREIGN KEY (subject_id) REFERENCES subject (id),
    INDEX idx_ls_student_subject_time (student_id, subject_id, started_at)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '学习会话表';

CREATE TABLE IF NOT EXISTS wrong_question_book (
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    student_id        BIGINT NOT NULL COMMENT '学生ID',
    question_id       BIGINT NOT NULL COMMENT '题目ID',
    first_wrong_time  DATETIME NOT NULL COMMENT '首次做错时间',
    latest_wrong_time DATETIME NOT NULL COMMENT '最近做错时间',
    wrong_count       INT NOT NULL DEFAULT 1 COMMENT '累计错题次数',
    mastered          TINYINT NOT NULL DEFAULT 0 COMMENT '是否掌握: 1已掌握 0未掌握',
    created_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_wqb_student FOREIGN KEY (student_id) REFERENCES sys_user (id),
    CONSTRAINT fk_wqb_question FOREIGN KEY (question_id) REFERENCES question (id),
    UNIQUE KEY uk_wqb_student_question (student_id, question_id),
    INDEX idx_wqb_student_mastered (student_id, mastered)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '错题本';

SET FOREIGN_KEY_CHECKS = 1;
