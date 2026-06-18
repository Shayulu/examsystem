# **在线考试系统**

本项目是一个基于 Java 开发的在线考试系统，采用了 **Spring Boot** 框架构建后端，结合 **Vue.js** 搭建前端页面。数据库使用 MySQL，数据访问层集成了 MyBatis，项目通过 Maven 进行依赖管理。

------

## **功能特点**

- **用户管理**：支持管理员、教师、学生的角色管理。
- **课程管理**：包括课程类别、课程信息的创建和管理。
- **考试管理**：支持考试及成绩查询。
- **权限控制**：不同角色拥有独立的权限和操作范围。
- **响应式前端**：前端页面基于 Vue.js 构建，界面不美观，支持多端访问。

------

## **技术栈**

- 后端

  ：

  - Java
  - Spring Boot
  - MyBatis

- 前端

  ：

  - Vue.js

- 数据库

  ：

  - MySQL

- 项目构建

  ：

  - Maven

------

## **运行步骤**

### 1. 初始化数据库

1. 使用 MySQL Workbench 或其他工具运行 `springboot.sql`，初始化数据库。

2. 确保数据库名为 

   ```
   springboot
   ```

   ，并在 

   ```
   application.yml
   ```

    中正确配置：

   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://127.0.0.1:3306/springboot?useUnicode=true&characterEncoding=utf-8&serverTimezone=GMT%2B8
       username: root
       password: yourpassword
   ```

### 2. 启动后端服务

```bash
mvn spring-boot:run
```

### 3. 启动前端服务

在浏览器中打开（管理页面）：
```
http://localhost:8080/springboot/admin/dist/index.html#/login
```

在浏览器中打开（主页面）：
```
http://localhost:8080/springboot/front/dist/index.html
```

------

## **常见问题**

1. 启动时出现 `Table 'springboot.users' doesn't exist` 错误
   - 请确保已运行 `springboot.sql` 初始化数据库。

------

## **许可证 (Copyleft)**

本项目不仅供学习使用，还许可商业用途，但不建议。

