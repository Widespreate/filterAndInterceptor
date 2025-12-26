# Spring Boot Demo Project

基于 Spring Boot 3.2.5 + MyBatis-Plus 的用户管理 RESTful API 项目。

## 技术栈

| 技术 | 版本 | 说明 |
|-----|------|-----|
| Spring Boot | 3.2.5 | 应用框架 |
| MyBatis-Plus | 3.5.5 | ORM 框架 |
| MySQL | 8.0+ | 数据库 |
| Lombok | - | 简化代码 |
| SpringDoc OpenAPI | 2.3.0 | API 文档 |

## 项目结构

```
demo/
├── src/main/java/com/example/demo/
│   ├── config/                 # 配置类
│   │   ├── InterceptorConfig.java    # 拦截器配置
│   │   ├── MyBatisPlusConfig.java    # MyBatis-Plus 配置
│   │   └── SwaggerConfig.java        # Swagger 配置
│   ├── controller/             # 控制器层
│   │   └── UserController.java       # 用户接口
│   ├── entity/                 # 实体类
│   │   └── User.java                 # 用户实体
│   ├── filter/                 # Servlet 过滤器
│   │   ├── AuthFilter.java           # 认证过滤器
│   │   ├── LoggingFilter.java        # 日志过滤器
│   │   └── MyFilter.java             # 示例过滤器
│   ├── mapper/                 # 数据访问层
│   │   └── UserMapper.java           # 用户 Mapper
│   ├── myinterceptor/          # Spring MVC 拦截器
│   │   ├── AuthInterceptor.java      # 认证拦截器
│   │   ├── LoggingInterceptor.java   # 日志拦截器
│   │   └── TestIntercepter.java      # 示例拦截器
│   ├── service/                # 服务层
│   │   ├── UserService.java          # 服务接口
│   │   └── impl/
│   │       └── UserServiceImpl.java  # 服务实现
│   └── DemoApplication.java    # 启动类
└── src/main/resources/
    └── application.yml              # 配置文件
```

## 功能特性

### 1. 用户 CRUD API
- 创建用户
- 根据 ID 查询用户
- 查询所有用户
- 更新用户
- 删除用户

### 2. MyBatis-Plus 集成
- 自动生成 CRUD 方法
- 分页插件支持
- 自动驼峰转换

### 3. Swagger API 文档
- 自动生成 API 文档
- 接口测试

### 4. Filter 过滤器
- **LoggingFilter**: 请求日志记录
- **AuthFilter**: Token 认证

### 5. Interceptor 拦截器
- **LoggingInterceptor**: 请求日志记录
- **AuthInterceptor**: Token 认证

## API 接口

| 方法 | 路径 | 说明 | 参数 |
|-----|------|-----|------|
| POST | `/api/users` | 创建用户 | JSON body |
| GET | `/api/users/{id}` | 查询用户 | path id |
| GET | `/api/users` | 查询所有 | - |
| PUT | `/api/users` | 更新用户 | JSON body (含id) |
| DELETE | `/api/users/{id}` | 删除用户 | path id |

### 请求示例

**创建用户**
```bash
POST /api/users
Content-Type: application/json

{
    "name": "张三",
    "email": "zhangsan@example.com",
    "age": 25
}
```

**更新用户**
```bash
PUT /api/users
Content-Type: application/json

{
    "id": 1,
    "name": "张三",
    "email": "zhangsan@example.com",
    "age": 26
}
```

**查询用户**
```bash
GET /api/users/1
```

**删除用户**
```bash
DELETE /api/users/1
```

## 配置说明

### application.yml

```yaml
spring:
  application:
    name: demo
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/test?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: admin
    driver-class-name: com.mysql.cj.jdbc.Driver

mybatis-plus:
  mapper-locations: classpath*:/mapper/**/*.xml
  type-aliases-package: com.example.demo.entity
  configuration:
    map-underscore-to-camel-case: true
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl
```

### 数据库配置

- 数据库: `test`
- 表名: `user`
- 驱动: `com.mysql.cj.jdbc.Driver`

## 启动项目

### 方式一：Maven 命令
```bash
mvn spring-boot:run
```

### 方式二：打包运行
```bash
mvn package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

## Swagger 文档

访问地址: **http://localhost:8080/swagger-ui.html**

## Filter 与 Interceptor 执行顺序

```
请求到达:
  → LoggingFilter (Filter)
  → AuthFilter (Filter)
  → LoggingInterceptor (Interceptor)
  → AuthInterceptor (Interceptor)
  → Controller

响应返回:
  → AuthInterceptor (Interceptor)
  → LoggingInterceptor (Interceptor)
  → AuthFilter (Filter)
  → LoggingFilter (Filter)
```

## Filter 与 Interceptor 的区别

Filter 和 Interceptor 都是用于请求预处理和后处理的组件，但它们属于不同的层次，有各自的适用场景。

### Filter（过滤器）

**定义：** Filter 是 Servlet 规范的一部分，属于 Servlet 容器层面的组件。

**特点：**
- 基于 Servlet 规范实现
- 在 Servlet 容器（如 Tomcat）中执行
- 可以拦截所有请求（包括静态资源）
- 执行顺序由 FilterRegistrationBean 或 @WebFilter 的 order 决定

**核心方法：**
```java
public interface Filter {
    void init(FilterConfig config);          // 初始化
    void doFilter(ServletRequest, ServletResponse, FilterChain); // 过滤逻辑
    void destroy();                          // 销毁
}
```

**适用场景：**
- 请求编码处理（CharacterEncodingFilter）
- 压缩响应（GzipFilter）
- 缓存控制
- 跨域处理（CORS）
- 安全认证前的预处理
- 记录所有请求日志

**示例场景：**
```
1. 请求到达 Tomcat
2. Filter 拦截请求（如日志、编码、压缩）
3. 到达 Spring MVC
4. Controller 处理
5. Filter 处理响应（如压缩、修改 header）
6. 返回客户端
```

### Interceptor（拦截器）

**定义：** Interceptor 是 Spring MVC 框架提供的组件，只作用于 Spring MVC 请求。

**特点：**
- 基于 Spring MVC 框架实现
- 在 DispatcherServlet 之后执行
- 只能拦截 Spring MVC 路由的请求
- 可以访问 Spring 容器中的 bean
- 执行顺序由 order() 方法或注册顺序决定

**核心方法：**
```java
public interface HandlerInterceptor {
    boolean preHandle(HttpServletRequest, HttpServletResponse, Object handler); // 预处理
    void postHandle(HttpServletRequest, HttpServletResponse, Object handler, ModelAndView); // 后处理
    void afterCompletion(HttpServletRequest, HttpServletResponse, Object handler, Exception ex); // 完成处理
}
```

**适用场景：**
- 用户认证和授权
- 权限验证
- 记录业务相关日志
- 性能监控
- 统一错误处理
- 视图相关的操作

**示例场景：**
```
1. 请求到达 DispatcherServlet
2. Interceptor.preHandle 执行（如认证检查）
3. Controller 处理业务
4. Interceptor.postHandle 执行（如修改 ModelAndView）
5. Interceptor.afterCompletion 执行（如清理资源、记录耗时）
6. 返回视图或数据
```

### 核心区别对比

| 特性 | Filter | Interceptor |
|-----|--------|-------------|
| **所属层次** | Servlet 容器层 | Spring MVC 框架层 |
| **作用范围** | 所有请求（静态资源、Servlet、Spring MVC） | 仅 Spring MVC 路由 |
| **依赖** | Servlet API | Spring MVC API |
| **访问数据** | ServletRequest、ServletResponse | HandlerMethod、ModelAndView |
| **可访问 Spring Bean** | 否（需额外配置） | 是 |
| **执行时机** | 在 Spring 之前 | 在 Controller 前后 |
| **配置方式** | FilterRegistrationBean、@WebFilter | WebMvcConfigurer、@Component |

### 实际应用建议

**使用 Filter 的场景：**
- 全局性的请求处理（编码、压缩、跨域）
- 不需要 Spring 上下文资源的操作
- 对所有请求（包括静态资源）生效
- 与 Servlet 规范相关的功能

**使用 Interceptor 的场景：**
- 需要 Spring 容器中的 service 或 dao
- 与业务逻辑相关的认证授权
- 需要访问 HandlerMethod（如方法参数注解）
- 视图相关的操作或日志记录
- 性能监控（统计 Controller 执行时间）

### 执行流程图

```
客户端请求
     ↓
┌─────────────────────────────────────┐
│          Tomcat 容器层               │
│  1. Filter 链执行（可多个）          │
│     - LoggingFilter                 │
│     - AuthFilter                    │
│     - CharacterEncodingFilter       │
└─────────────────────────────────────┘
     ↓
┌─────────────────────────────────────┐
│       DispatcherServlet             │
│  2. Interceptor 链执行（可多个）     │
│     - LoggingInterceptor (preHandle)│
│     - AuthInterceptor (preHandle)   │
└─────────────────────────────────────┘
     ↓
┌─────────────────────────────────────┐
│         Controller 层               │
│  3. 业务逻辑处理                     │
└─────────────────────────────────────┘
     ↓
┌─────────────────────────────────────┐
│       DispatcherServlet             │
│  4. Interceptor 链执行              │
│     - AuthInterceptor (postHandle)  │
│     - LoggingInterceptor (postHandle)│
│  5. Interceptor.afterCompletion     │
└─────────────────────────────────────┘
     ↓
┌─────────────────────────────────────┐
│          Tomcat 容器层               │
│  6. Filter 链反向执行                │
│     - AuthFilter (doFilter)         │
│     - LoggingFilter (doFilter)      │
└─────────────────────────────────────┘
     ↓
客户端响应
```

### 认证授权实战建议

**推荐组合使用：**
1. **Filter**：处理跨域、编码、日志（底层通用功能）
2. **Interceptor**：处理认证授权、权限校验（需要 Spring 上下文）

**认证流程示例：**
```
请求 → LoggingFilter(记录日志) → AuthFilter(跨域处理)
    → LoggingInterceptor(完整请求日志) → AuthInterceptor(检查Token)
    → Controller → AuthInterceptor(后续处理)
    → LoggingInterceptor(记录耗时) → AuthFilter → 响应
```

## License

MIT
