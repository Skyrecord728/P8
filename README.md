P8 订单管理系统实验报告
一、项目概述

本项目是一个基于 Spring Boot + MyBatis + MySQL​ 的订单管理系统，实现了订单创建、查询等基础功能。项目采用标准的分层架构设计，并通过 Postman 进行接口测试验证。

二、技术栈

技术

	

版本

	

说明




Spring Boot

	

3.2.x

	

主框架




MyBatis

	

3.5.14

	

ORM 框架




MySQL

	

8.0+

	

关系型数据库




ZooKeeper

	

3.8.x

	

分布式协调服务




HikariCP

	

5.0.1

	

数据库连接池




Maven

	

3.8+

	

项目管理工具

三、环境准备与安装
1. 基础环境

JDK 17+

MySQL 8.0+

ZooKeeper 3.8+

2. ZooKeeper 安装与启动
bash
# 下载并解压
tar -zxvf apache-zookeeper-3.8.4-bin.tar.gz -C /opt

# 配置
cd /opt/apache-zookeeper-3.8.4-bin
mkdir zkData
cp conf/zoo_sample.cfg conf/zoo.cfg
# 修改 zoo.cfg 中 dataDir 为绝对路径

# 启动
./bin/zkServer.sh start
./bin/zkCli.sh -server localhost:2181
3. 数据库初始化
sql
CREATE DATABASE p8_order_db CHARACTER SET utf8mb4;

USE p8_order_db;

CREATE TABLE orders (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_no VARCHAR(64) NOT NULL UNIQUE,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    user_id INT NOT NULL,
    status INT DEFAULT 0,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 解决订单号过长问题的关键步骤
ALTER TABLE orders MODIFY COLUMN order_no VARCHAR(64);
四、项目配置
application.yml
yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/p8_order_db?useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: your_password
    driver-class-name: com.mysql.cj.jdbc.Driver

mybatis:
  mapper-locations: classpath:mapper/*.xml
  type-aliases-package: com.example.p8.entity
五、API 接口测试
1. 创建订单（POST）

⚠️ 重要：正确的请求方式

✅ 推荐方式：JSON Body

URL: http://localhost:8080/orders

Method: POST

Headers: Content-Type: application/json

Body (raw):

json
{
  "userId": 100,
  "productId": 1,
  "quantity": 2
}
❌ 常见错误
MissingServletRequestParameterException: Required request parameter 'productId' is not present

原因：后端使用 @RequestParam但参数放在了 Body 中。

解决方案：

将参数移至 URL：http://localhost:8080/orders?productId=1&quantity=2&userId=100

或修改后端代码使用 @RequestBody

2. 预期响应
json
{
  "code": 200,
  "message": "success",
  "data": "b3eb910c-2c3e-4295-872f-27bea49971c7"
}
六、遇到的问题与解决方案
问题 1：Data too long for column 'order_no'

现象：

com.mysql.cj.jdbc.exceptions.MysqlDataTruncation: Data truncation: Data too long for column 'order_no'

原因：UUID 订单号长度为 36 位，超过数据库字段限制。

解决方案：

sql
ALTER TABLE orders MODIFY COLUMN order_no VARCHAR(64);
问题 2：参数缺失异常

现象：

MissingServletRequestParameterException: Required request parameter 'productId'

原因：HTTP 请求参数位置不匹配。

解决方案：

方案一：Postman 使用 Params 标签传参

方案二：后端改为 @RequestBody接收 JSON

七、项目结构
P8/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/p8/
│   │   │       ├── controller/
│   │   │       │   └── OrderController.java
│   │   │       ├── service/
│   │   │       │   └── OrderService.java
│   │   │       ├── mapper/
│   │   │       │   └── OrderMapper.java
│   │   │       └── entity/
│   │   │           └── Order.java
│   │   └── resources/
│   │       ├── mapper/
│   │       │   └── OrderMapper.xml
│   │       └── application.yml
│   └── test/
│       └── java/
│           └── OrderServiceTest.java
└── pom.xml
八、测试验证清单

[ ] ZooKeeper 启动成功

[ ] MySQL 连接正常

[ ] 订单表创建成功

[ ] 创建订单接口返回 200

[ ] 数据库成功插入订单记录

[ ] 订单号无截断

九、实验总结

通过本次实验，掌握了：

Spring Boot + MyBatis 整合开发流程

MySQL 字段长度设计与优化

RESTful API 设计规范与参数传递方式

分布式协调服务 ZooKeeper 的基础使用

Postman 接口测试的正确姿势

实验日期：2026-05-05

实验环境：Windows/Linux + JDK 17 + MySQL 8.0 + Spring Boot 3.2
