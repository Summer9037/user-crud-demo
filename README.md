# User CRUD Demo

> 一个用于练习 Spring Boot 3、MyBatis-Plus 与 MySQL 的 RESTful CRUD 示例项目。

## 技术栈

- Spring Boot 3.3.5
- MyBatis-Plus 3.5.7
- MySQL 8.0
- JDK 17
- Maven
- Lombok
- JUnit 5

## 功能

- 用户的新增、查询、更新与逻辑删除
- MyBatis-Plus 通用 CRUD 与分页配置
- JUnit 5 服务层测试
- 基于 YAML 的应用与数据源配置

## 快速开始

### 1. 初始化数据库

```bash
mysql -u root -p < sql/init.sql
```

### 2. 配置本地数据库凭据

本项目不会在仓库中保存数据库密码。启动前，请设置环境变量：

```powershell
$env:DB_USERNAME = "root"       # 可选，默认值为 root
$env:DB_PASSWORD = "你的本地MySQL密码"
```

macOS / Linux：

```bash
export DB_USERNAME=root
export DB_PASSWORD='你的本地MySQL密码'
```

### 3. 启动应用

```bash
mvn spring-boot:run
```

服务默认运行在 `http://localhost:8080`。

### 4. 调用接口

```bash
# 查询全部用户
curl http://localhost:8080/api/users

# 查询单个用户
curl http://localhost:8080/api/users/1

# 创建用户
curl -X POST -H "Content-Type: application/json" \
  -d '{"name":"赵六","age":26,"email":"zhaoliu@example.com"}' \
  http://localhost:8080/api/users

# 更新用户
curl -X PUT -H "Content-Type: application/json" \
  -d '{"name":"赵六-改","age":27}' \
  http://localhost:8080/api/users/5

# 删除用户
curl -X DELETE http://localhost:8080/api/users/5
```

### 5. 运行测试

```bash
mvn test
```

## API 一览

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | /api/users | 查询全部用户 |
| GET | /api/users/{id} | 查询单个用户 |
| POST | /api/users | 新增用户 |
| PUT | /api/users/{id} | 更新用户 |
| DELETE | /api/users/{id} | 逻辑删除用户 |

## 项目结构

```text
user-crud-demo/
├── pom.xml
├── sql/
│   └── init.sql
└── src/
    ├── main/
    │   ├── java/
    │   └── resources/
    │       └── application.yml
    └── test/
```

## 学习要点

- 分层设计：Controller → Service → Mapper → Entity
- MyBatis-Plus 的 `BaseMapper`、`IService` 与逻辑删除
- JUnit 5 测试
- 使用环境变量管理本地数据库凭据

> 这是一个学习演示项目，不建议直接用于生产环境。
