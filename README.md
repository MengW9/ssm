# ssm

经典 **SSM**（Spring + Spring MVC + MyBatis）框架集成搭建示例。

## 技术栈

- Spring（Core / Context / WebMVC / JDBC / AOP / ORM）
- MyBatis & `mybatis-spring`
- Druid 连接池 + MySQL
- Jackson / Commons FileUpload / Log4j / Lombok
- Servlet / JSP / JSTL + JUnit

## 目录结构

```text
.
├── pom.xml                # Maven 依赖配置
├── db/ssm.sql             # 初始化数据库脚本
├── src/main/              # 源码、Mapper 与 Spring 配置文件
└── src/test/              # 测试代码
```

## 使用步骤

1. 在 MySQL 中执行 `db/ssm.sql` 初始化库表并修改数据源配置。
2. 执行 `mvn clean package` 打包后部署至 Tomcat 运行。
