# P8 订单管理系统 README

## 📌 项目简介

P8 是一个基于 **Spring Boot + MyBatis + MySQL** 构建的订单管理系统，支持订单创建与查询等基础功能。项目采用经典三层架构（Controller / Service / Mapper），结构清晰，适合作为入门级后端项目或比赛项目基础模板。

---

## 🚀 技术栈

| 技术          | 版本     | 说明    |
| ----------- | ------ | ----- |
| Spring Boot | 3.2.x  | 主框架   |
| MyBatis     | 3.5.14 | 持久层框架 |
| MySQL       | 8.0+   | 数据库   |
| ZooKeeper   | 3.8.x  | 分布式协调 |
| HikariCP    | 5.0.1  | 连接池   |
| Maven       | 3.8+   | 构建工具  |

---

## ⚙️ 环境要求

* JDK 17+
* MySQL 8.0+
* ZooKeeper 3.8+

---

## 🛠️ 环境搭建

### 1️⃣ 启动 ZooKeeper

```bash
tar -zxvf apache-zookeeper-3.8.4-bin.tar.gz -C /opt
cd /opt/apache-zookeeper-3.8.4-bin
mkdir zkData
cp conf/zoo_sample.cfg conf/zoo.cfg
# 修改 dataDir 路径
./bin/zkServer.sh start
```

---

### 2️⃣ 初始化数据库

```sql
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
```

👉 关键点：
**订单号必须使用 VARCHAR(64)，否则 UUID 会报错**

---

## ⚙️ 项目配置

`application.yml`

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/p8_order_db?useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: your_password
    driver-class-name: com.mysql.cj.jdbc.Driver

mybatis:
  mapper-locations: classpath:mapper/*.xml
  type-aliases-package: com.example.p8.entity
```

---

## 📡 API 使用说明

### 创建订单

**POST** `/orders`

#### ✅ 推荐方式（JSON）

Headers：

```
Content-Type: application/json
```

Body：

```json
{
  "userId": 100,
  "productId": 1,
  "quantity": 2
}
```

---

### 返回示例

```json
{
  "code": 200,
  "message": "success",
  "data": "b3eb910c-2c3e-4295-872f-27bea49971c7"
}
```

---

### ❌ 常见错误

#### 参数缺失

```
MissingServletRequestParameterException
```

📌 原因：使用了 `@RequestParam` 却传 JSON

✅ 解决：

* 改用 `@RequestBody`
* 或用 URL 参数传递

---

## 🧱 项目结构

```
P8/
├── src/
│   ├── main/
│   │   ├── java/com/example/p8/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── mapper/
│   │   │   └── entity/
│   │   └── resources/
│   │       ├── mapper/
│   │       └── application.yml
│   └── test/
└── pom.xml
```

---

## ⚠️ 常见问题

### 1️⃣ 订单号过长报错

```
Data too long for column 'order_no'
```

📌 原因：UUID 长度 36 位，字段太短

✅ 解决：

```sql
ALTER TABLE orders MODIFY COLUMN order_no VARCHAR(64);
```

---

### 2️⃣ 接口参数无法接收

📌 原因：参数传递方式不一致

✅ 解决：

* 使用 `@RequestBody`
* 或改为 URL 参数

---

## ✅ 测试清单

* [ ] ZooKeeper 启动成功
* [ ] MySQL 连接成功
* [ ] 表创建成功
* [ ] 接口返回 200
* [ ] 数据入库成功
* [ ] 无订单号截断问题

---

## 📚 项目收获

通过本项目你可以掌握：

* Spring Boot + MyBatis 整合开发
* RESTful API 设计
* MySQL 字段设计优化
* 分布式基础组件 ZooKeeper
* 接口测试（Postman）

---

## 🧪 运行方式

```bash
mvn clean install
mvn spring-boot:run
```

访问：

```
http://localhost:8080/orders
```

---

## 📅 实验信息

* 实验日期：2026-05-05
* 环境：Windows / Linux + JDK 17 + MySQL 8

---

## ✨ 后续优化方向（建议加分点）

* 使用雪花算法生成订单号
* 引入 Kafka 实现异步处理
* 拆分库存 / 积分微服务
* 实现分布式事务（最终一致性）

---

## 📌 总结

这是一个标准的后端入门 + 比赛级基础项目，结构清晰，可扩展性强。
如果继续优化，可以直接升级为**微服务架构项目**。

---
