---
AIGC:
    Label: "1"
    ContentProducer: 001191110102MACQD9K64018705
    ProduceID: 2064206354986948_0/project_7659336412587737363-files/百望入职Day1/学习材料/W0/user-crud-demo/README.md
    ReservedCode1: ""
    ContentPropagator: 001191110102MACQD9K64028705
    PropagateID: 2064206354986948#1783950016891
    ReservedCode2: ""
---
# user-crud-demo

> Spring Boot 3 + MyBatis-Plus + MySQL 8 用户 CRUD 入门 Demo
> 出自夏至 · 2026-07-12 W0 速成

## 技术栈

- Spring Boot 3.3.5
- MyBatis-Plus 3.5.7
- MySQL 8.0
- JDK 17
- Maven
- Lombok
- JUnit 5

## 快速开始

### 1. 准备 MySQL

```bash
mysql -u root -p < sql/init.sql
```

### 2. 改密码

修改 `src/main/resources/application.yml` 中的 `spring.datasource.password`

### 3. 启动

```bash
mvn spring-boot:run
```

访问：http://localhost:8080/api/users

### 4. 接口测试

```bash
# 查全部
curl http://localhost:8080/api/users

# 查单个
curl http://localhost:8080/api/users/1

# 新增
curl -X POST -H "Content-Type: application/json" \
  -d '{"name":"赵六","age":26,"email":"zhaoliu@baiwang.com"}' \
  http://localhost:8080/api/users

# 修改
curl -X PUT -H "Content-Type: application/json" \
  -d '{"name":"赵六-改","age":27}' \
  http://localhost:8080/api/users/5

# 删除
curl -X DELETE http://localhost:8080/api/users/5
```

### 5. 跑单测

```bash
mvn test
```

## 目录结构

```
user-crud-demo/
├── pom.xml
├── sql/
│   └── init.sql
└── src/
    ├── main/
    │   ├── java/com/baiwang/usercrud/
    │   │   ├── UserCrudDemoApplication.java
    │   │   ├── controller/UserController.java
    │   │   ├── service/UserService.java
    │   │   ├── service/impl/UserServiceImpl.java
    │   │   ├── mapper/UserMapper.java
    │   │   ├── entity/User.java
    │   │   └── config/MyBatisPlusConfig.java
    │   └── resources/
    │       └── application.yml
    └── test/
        └── java/com/baiwang/usercrud/service/
            └── UserServiceTest.java
```

## API 一览

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | /api/users | 查全部用户 |
| GET | /api/users/{id} | 查单个用户 |
| POST | /api/users | 新增用户 |
| PUT | /api/users/{id} | 修改用户 |
| DELETE | /api/users/{id} | 删除用户（逻辑删除） |

## 学到了什么

- Spring Boot 项目结构（Controller → Service → Mapper → Entity）
- MyBatis-Plus 通用 CRUD（继承 BaseMapper + IService）
- 逻辑删除（@TableLogic）
- 分页插件配置
- JUnit 5 单测写法
- application.yml 配置

---

> 本内容由 Coze AI 生成，请遵循相关法律法规及《人工智能生成合成内容标识办法》使用与传播。
