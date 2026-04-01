# 学生在线学习辅导系统 (Student Learning Project)

## 项目简介

学生在线学习辅导系统是一个基于 Spring Boot 的多模块 Web 应用，提供题库管理、试卷组卷、在线答题、学习记录、错题本等功能。

## 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 2.7.15 | 基础框架 |
| MyBatis-Plus | 3.5.5 | ORM框架 |
| MySQL | 8.0 | 数据库 |
| Apache Shiro | 1.12.0 | 安全框架 |
| JWT | 0.9.1 | 令牌认证 |
| Swagger | 3.0.0 | API文档 |
| Lombok | 1.18.28 | 代码简化 |
| Hutool | 5.8.20 | 工具库 |
| Jasypt | 3.0.5 | 配置加密 |

## 项目结构

```
student-learning-project/
├── pom.xml                              # 父POM，统一管理依赖版本
├── README.md                            # 项目说明文档
│
├── db/                                  # 数据库脚本
│   ├── 01_schema.sql                    # 数据库表结构
│   └── 02_seed.sql                      # 初始化数据
│
├── student-learning-common/             # 公共工具模块
│   ├── pom.xml
│   └── src/main/java/com/hancu/student/learning/common/
│       ├── exception/                   # 异常定义
│       │   ├── Result.java              # 统一响应类
│       │   └── BusinessException.java   # 业务异常类
│       └── util/                        # 工具类
│           ├── JwtUtils.java            # JWT工具类
│           └── JasyptEncryptor.java     # 密码加密工具
│
├── student-learning-biz/            # 服务层模块
│   ├── pom.xml
│   └── src/main/java/com/hancu/student/learning/biz/
│       ├── entity/                      # 实体类
│       │   ├── SysUser.java             # 系统用户
│       │   ├── StudentProfile.java      # 学生档案
│       │   ├── SchoolClass.java         # 班级
│       │   ├── Subject.java             # 学科
│       │   ├── KnowledgePoint.java      # 知识点
│       │   ├── Question.java            # 题目
│       │   ├── QuestionOption.java      # 题目选项
│       │   ├── QuestionAnswer.java      # 题目答案
│       │   ├── Paper.java               # 试卷
│       │   ├── PaperQuestion.java       # 试卷题目关系
│       │   ├── LearningSession.java     # 学习会话
│       │   └── WrongQuestionBook.java   # 错题本
│       ├── mapper/                      # MyBatis Mapper接口
│       │   ├── SysUserMapper.java
│       │   ├── SubjectMapper.java
│       │   ├── KnowledgePointMapper.java
│       │   ├── QuestionMapper.java
│       │   ├── QuestionOptionMapper.java
│       │   ├── QuestionAnswerMapper.java
│       │   ├── PaperMapper.java
│       │   ├── PaperQuestionMapper.java
│       │   ├── LearningSessionMapper.java
│       │   └── WrongQuestionBookMapper.java
│       └── service/                     # 业务服务层
│           ├── SysUserService.java
│           ├── SubjectService.java
│           ├── KnowledgePointService.java
│           ├── QuestionService.java
│           ├── PaperService.java
│           ├── LearningSessionService.java
│           └── WrongQuestionBookService.java
│
└── student-learning-rest/               # REST API模块 (启动模块)
    ├── pom.xml
    └── src/main/
        ├── java/com/hancu/student/learning/rest/
        │   ├── StudentLearningApplication.java  # 启动类
        │   ├── config/                   # 配置类
        │   │   ├── ShiroConfig.java      # Shiro配置
        │   │   ├── UserRealm.java        # Shiro自定义Realm
        │   │   ├── JwtFilter.java        # JWT过滤器
        │   │   ├── JwtToken.java         # JWT Token封装
        │   │   ├── SwaggerConfig.java    # Swagger配置
        │   │   ├── CorsConfig.java       # 跨域配置
        │   │   └── GlobalExceptionHandler.java  # 全局异常处理
        │       └── controller/               # REST控制器
        │       ├── AuthController.java       # 认证接口
        │       ├── UserController.java       # 用户管理接口
        │       ├── QuestionController.java   # 题目管理
        │       ├── PaperController.java      # 试卷管理
        │       ├── KnowledgePointController.java  # 知识点管理
        │       └── LearningController.java   # 学习接口
        └── resources/
            ├── application.yml           # 应用配置
            └── mapper/                   # MyBatis XML映射文件
                ├── SysUserMapper.xml
                ├── SubjectMapper.xml
                ├── KnowledgePointMapper.xml
                ├── QuestionMapper.xml
                ├── QuestionOptionMapper.xml
                ├── QuestionAnswerMapper.xml
                ├── PaperMapper.xml
                ├── PaperQuestionMapper.xml
                ├── LearningSessionMapper.xml
                └── WrongQuestionBookMapper.xml
```

## 模块说明

| 模块 | 包名 | 说明 |
|------|------|------|
| student-learning-common | com.hancu.student.learning.common | 公共工具模块，包含通用工具类、统一响应、异常定义 |
| student-learning-biz | com.hancu.student.learning.biz | 服务层模块，包含实体类、Mapper接口、Service业务逻辑 |
| student-learning-rest | com.hancu.student.learning.rest | REST API模块，包含控制器、配置类，是项目启动入口 |

## 快速开始

### 1. 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+

### 2. 数据库初始化

```sql
CREATE DATABASE IF NOT EXISTS student_learning DEFAULT CHARACTER SET utf8mb4;
USE student_learning;
-- 执行 db/01_schema.sql 和 db/02_seed.sql
```

### 3. 修改配置

编辑 `student-learning-rest/src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/student_learning?...
    username: root
    password: your_password
```

### 4. 编译运行

```bash
# 编译项目
mvn clean install -DskipTests

# 运行项目
cd student-learning-rest
mvn spring-boot:run
```

### 5. 访问服务

- 服务地址: http://localhost:8080/study_system
- Swagger文档: http://localhost:8080/study_system/swagger-ui/index.html
- API文档: http://localhost:8080/study_system/v3/api-docs

## 数据库设计

### 核心表

| 表名 | 说明 |
|------|------|
| sys_user | 系统用户表 |
| school_class | 班级表 |
| student_profile | 学生档案表 |
| subject | 学科表 |
| knowledge_point | 知识点表 |
| question | 题目主表 |
| question_option | 题目选项表 |
| question_answer | 题目答案表 |
| paper | 试卷表 |
| paper_question | 试卷题目关系表 |
| learning_session | 学习会话表 |
| wrong_question_book | 错题本 |

## 用户角色

| 角色 | 说明 |
|------|------|
| ADMIN | 管理员，拥有所有权限 |
| TEACHER | 教师，可管理题目、试卷、查看学生情况 |
| STUDENT | 学生，可参加考试、查看学习记录、管理错题本 |