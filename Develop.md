## 数据库连接

#### 启动 MySQL 容器

```shell
cd backend
docker compose -f docker-compose.dev.yml up -d
```

#### 验证连接

进入 MySQL 容器

```shell
docker compose -f docker-compose.dev.yml exec mysql mysql -uroot -p159357
```

验证数据库存在

```shell
SHOW DATABASES;
USE forum;
SHOW TABLES;  # 应该为空
EXIT;
```

#### 启动 Spring Boot 验证

```shell
cd backend
mvn spring-boot:run
```

  浏览器访问 http://localhost:8080 看到 "Hello World!" 就说明后端 + MySQL 连通了。

---
## 结构设计

#### 数据库结构

```sql
-- 用户表
CREATE TABLE all_user (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  nickname VARCHAR(50) COMMENT '昵称',
  avatar VARCHAR(255) DEFAULT '' COMMENT '头像',
  role VARCHAR(20) DEFAULT 'USER' COMMENT '权限',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 帖子表
CREATE TABLE post (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(200),
  content TEXT NOT NULL,
  author_id BIGINT NOT NULL,
  is_pinned BOOLEAN DEFAULT FALSE COMMENT '是否置顶',
  like_count INT DEFAULT 0,
  comment_count INT DEFAULT 0,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  INDEX idx_sort (is_pinned DESC, like_count DESC, created_at DESC),
  FOREIGN KEY (author_id) REFERENCES all_user(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 评论表
CREATE TABLE comment (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  content TEXT NOT NULL,
  post_id BIGINT NOT NULL,
  author_id BIGINT NOT NULL COMMENT '评论者id',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  like_count INT DEFAULT 0,
  is_pinned BOOLEAN DEFAULT FALSE,
  INDEX idx_post (post_id, created_at),
  FOREIGN KEY (post_id) REFERENCES post(id) ON DELETE CASCADE,
  FOREIGN KEY (author_id) REFERENCES all_user(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 点赞记录表
CREATE TABLE user_like (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  target_type TINYINT NOT NULL COMMENT '点赞目标类型: 1帖子 2评论',
  target_id BIGINT NOT NULL COMMENT '点赞目标id',
  user_id BIGINT NOT NULL COMMENT '点赞者id',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_user_type (user_id, target_type),
  UNIQUE KEY uk_target_user (target_type, target_id, user_id),
  FOREIGN KEY (user_id) REFERENCES all_user(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

#### 代码结构

```
ElectronicsOffcial/
├── .gitignore
├── env.d.ts
├── index.html
├── package.json
├── package-lock.json
├── pnpm-lock.yaml
├── README.md
├── tsconfig.json
├── tsconfig.app.json
├── tsconfig.node.json
├── vite.config.ts
├── .vscode/
│   └── extensions.json
├── public/                               静态资源
├── src/
│   ├── main.ts                           应用入口
│   ├── App.vue                           根组件（router-view + Footer）
│   ├── assets/							  参与构建的静态资源
│   │   ├── global.css
│   │   ├── images/
│   │   └── videos/
│   ├── components/
│   │   ├── Layout.vue                    布局页面
│   │   ├── TechNavbar.vue                导航栏
│   │   └── Footer.vue                    页脚
│   ├── pages/
│   │   ├── Home.vue                      首页
│   │   ├── Department.vue                部门
│   │   └── About.vue                     关于
│   └── router/
│       └── index.ts                      路由
└── backend/                              后端
    ├── .env                              项目环境变量
    ├── docker-compose.yml                MySQL容器
    ├── pom.xml                           项目依赖
    └── src/main/
        ├── resources/
        │   └── application.yml
        └── java/xyz/dzkjxh/
            ├── MyApplication.java
            ├── entity/                   数据库实体
            ├── mapper/                   数据库操作（MyBatis/JDBC）
            ├── service/
            │   └── impl/                 接口实现
            ├── controller/               API 接口
            ├── dto/                      请求/响应数据格式
            └── config/                   安全配置、JWT 工具
```

#### Entity 层

每个 Java 类对应一个数据库表，字段对应数据库表的一列，创建的对象对应数据库表的一行

`entity/AllUser.java`

`entity/Comment.java`

`entity/Post.java`

`entity/UserLike.java`

使用 Spring Data JDBC 的 @Table(“对应表名”)、@Id//主键、@Column("对应列名,相同不写")     注解

手写所有 getter/setter

#### DTO 层数据格式

`dto/LoginRequest.java`

`dto/RegisterRequest.java`

`dto/PostRequest.java`

`dto/CommentRequest.java`

`dto/Result.java`

  - 统一响应格式：{ code: 200, message: "ok", data: ... }
  - code(int), message(String), data(Object)
  - 提供静态方法：Result.success(data) 和 Result.error(message)

#### Mapper 层

每个 mapper 是一个接口，Spring Data JDBC 自动实现。

`mapper/UserMapper.java`

继承 CrudRepository<AllUser, Long>

额外方法：findByUsername(String username) 精确查询

额外方法：findByUsernameContaining(String keyword) 模糊搜索

`mapper/PostMapper.java`

继承 PagingAndSortingRepository<Post, Long>，自带 findAll(Sort) 支持动态排序

额外方法：findByTitleContaining(String keyword, Sort sort) 标题模糊搜索 + 排序

`mapper/CommentMapper.java`

继承 CrudRepository<Comment, Long> + PagingAndSortingRepository<Comment, Long>

额外方法：findByPostId(Long postId, Sort sort) 评论列表 + 动态排序

`mapper/UserLikeMapper.java`

继承 CrudRepository<UserLike, Long>

额外方法：findByTargetTypeAndTargetIdAndUserId(Integer, Long, Long) → 查是否已点赞

额外方法：countByTargetTypeAndTargetId(Integer, Long) → 统计点赞数

额外方法：deleteByTargetTypeAndTargetIdAndUserId(Integer, Long, Long) → 取消点赞

*Spring Data JDBC 的方法名就是 SQL 的翻译。target_type 区分点赞类型：1=帖子，2=评论。*

---
## 认证机制

**JWT 无状态认证**，密码用 BCrypt 加密存储。

| 组件 | 说明 |
|------|------|
| `config/JwtUtil.java` | HMAC-SHA 密钥，7天过期，`generateToken(userId, role)` + `validateToken(token)` |
| `config/JwtFilter.java` | `OncePerRequestFilter`，跳过公开路径（`/api/auth/**`）和 GET 请求；提取 `Authorization: Bearer xxx` → 验证 → 设置 `SecurityContext` + `request attributes` |
| `config/SecurityConfig.java` | CSRF 禁用，无状态会话，`/api/auth/**` + `GET /api/posts/**` 公开，其余需认证；注册 `BCryptPasswordEncoder` + 空 `InMemoryUserDetailsManager`（防自动生成密码）|
| `service/impl/AuthServiceImpl.java` | 注册：BCrypt 加密后入库；登录：BCrypt 比对 → 返回 JWT token |

**后端当前状态：全部代码已实现 + 编译通过 + 测试通过。**

---
#### Service 层

  文件 1：`service/impl/AuthServiceImpl.java`
   - `register(RegisterRequest)` → 查重 → BCrypt 加密 → 存数据库 → 返回"注册成功"
   - `login(LoginRequest)` → 查用户 → BCrypt.matches 比对 → 返回 JWT token
   - 注入 `UserMapper` + `BCryptPasswordEncoder` + `JwtUtil`

  文件 2：`service/PostServiceImpl.java`
   - `listPosts(Sort sort)` → 动态排序查全部帖子
   - `searchPosts(String keyword, Sort sort)` → 标题/内容模糊搜索 + 动态排序
   - `getPost(Long id)` → 查帖子详情
   - `createPost(PostRequest, Long authorId)` → 创建帖子
   - `togglePin(Long postId)` → 切换置顶状态

  文件 3：`service/CommentServiceImpl.java`
   - `listComments(Long postId, Sort sort)` → 查评论列表，置顶优先 + 动态排序
   - `addComment(Long postId, CommentRequest, Long authorId)` → 添加评论
   - `togglePin(Long commentId, Long userId)` → 置顶/取消置顶评论（仅发帖人有权限）

  文件 4：`service/LikeServiceImpl.java`
   - `toggleLike(Integer targetType, Long targetId, Long userId)` → 切换点赞/取消赞（targetType: 1=帖子, 2=评论），同步更新对应实体表的 `like_count`

  要点：
   - Service 类加 `@Service` 注解
   - 通过构造函数注入 mapper（不用 `@Autowired` 字段注入）

---
#### Controller 层

| Controller | 路径 | 方法 | 认证 |
|------------|------|------|------|
| `AuthController` | `POST /api/auth/register` | authService.register() | ❌ 公开 |
| | `POST /api/auth/login` | authService.login() → 返回 JWT | ❌ 公开 |
| `PostController` | `GET /api/posts?sort=&title=` | postService.listPosts/searchPosts | ❌ 公开 |
| | `GET /api/posts/{id}` | postService.getPost() | ❌ 公开 |
| | `POST /api/posts` | postService.createPost() | ✅ `@RequestAttribute("userId")` |
| | `PUT /api/posts/{id}/pin` | postService.togglePin() | ✅ `@RequestAttribute("userId")` |
| `CommentController` | `GET /api/posts/{postId}/comments?sort=` | commentService.listComments() | ❌ 公开 |
| | `POST /api/posts/{postId}/comments` | commentService.addComment() | ✅ `@RequestAttribute("userId")` |
| | `PUT /api/posts/{postId}/comments/{commentId}/pin` | commentService.togglePin() | ✅ `@RequestAttribute("userId")` |
| `LikeController` | `POST /api/likes?targetType=&targetId=` | likeService.toggleLike() | ✅ `@RequestAttribute("userId")` |

用户 ID 来源：JwtFilter 验证 token 后通过 `request.setAttribute("userId", ...)` 注入，Controller 用 `@RequestAttribute Long userId` 获取。

`config/GlobalExceptionHandler.java`
- `@RestControllerAdvice` 拦截所有异常 → 统一返回 `{ code: 400, message: "错误信息", data: null }`
- 处理类型：`RuntimeException`、`AuthenticationException`（401）、`AccessDeniedException`（403）

---
## 下一步：前端论坛页面

#### 1. API 封装文件 `src/api/forum.js`

```js
import axios from 'axios'

const api = axios.create({ baseURL: 'http://localhost:8080' })

api.interceptors.request.use(config => {
  const token = localStorage.getItem('token')
  if (token) config.headers.Authorization = `Bearer ${token}`
  return config
})

api.interceptors.response.use(
  res => res,
  err => { if (err.response?.status === 401) { localStorage.removeItem('token'); /* 跳转登录 */ } return Promise.reject(err) }
)

export const login = (data) => api.post('/api/auth/login', data).then(r => r.data)
export const register = (data) => api.post('/api/auth/register', data).then(r => r.data)
export const getPosts = (params) => api.get('/api/posts', { params }).then(r => r.data)
export const getPost = (id) => api.get(`/api/posts/${id}`).then(r => r.data)
export const createPost = (data) => api.post('/api/posts', data).then(r => r.data)
export const toggleLike = (targetType, targetId) => api.post('/api/likes', null, { params: { targetType, targetId } }).then(r => r.data)
export const getComments = (postId, params) => api.get(`/api/posts/${postId}/comments`, { params }).then(r => r.data)
export const addComment = (postId, data) => api.post(`/api/posts/${postId}/comments`, data).then(r => r.data)
```

#### 2. 页面

- `Forum.vue` → 帖子列表（el-card + el-pagination + el-button 点赞/发帖）
- `ForumPost.vue` → 帖子详情 + 评论（el-card + el-divider + el-input 评论）
- `登录/注册弹窗` → el-dialog，登录成功存 token 到 localStorage

#### 3. 路由 + 导航

```
/forum        → Forum.vue
/forum/:id    → ForumPost.vue
```

在 `TechNavbar.vue` 的 el-menu 中添加"论坛"菜单项，index 为 `/forum`。

---
## Docker 部署（开发完成后）

  步骤 12.1 — 后端 Dockerfile
  # 构建阶段
  FROM eclipse-temurin:17 AS build
  WORKDIR /app
  COPY pom.xml .
  COPY src ./src
  RUN ./mvnw package -DskipTests

  # 运行阶段
  FROM eclipse-temurin:17-jre
  WORKDIR /app
  COPY --from=build /app/target/*.jar app.jar
  EXPOSE 8080
  ENTRYPOINT ["java", "-jar", "app.jar"]

  步骤 12.2 — 前端 Dockerfile
  FROM node:22-alpine AS build
  WORKDIR /app
  COPY package.json pnpm-lock.yaml ./
  RUN npm install -g pnpm && pnpm install
  COPY . .
  RUN pnpm build

  FROM nginx:alpine
  COPY --from=build /app/dist /usr/share/nginx/html
  COPY nginx.conf /etc/nginx/conf.d/default.conf
  EXPOSE 80

  步骤 12.3 — nginx.conf
  server {
      listen 80;
      location / {
          root /usr/share/nginx/html;
          try_files $uri $uri/ /index.html;
      }
      location /api/ {
          proxy_pass http://backend:8080;
      }
  }

  步骤 12.4 — 根目录 docker-compose.yml（生产环境）
  services:
    frontend:
      build: .
      ports:
        - "80:80"
      depends_on:
        - backend

    backend:
      build: ./backend
      ports:
        - "8080:8080"
      environment:
        - SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/forum
        - SPRING_DATASOURCE_USERNAME=root
        - SPRING_DATASOURCE_PASSWORD=159357
      depends_on:
        mysql:
          condition: service_healthy
    
    mysql:
      image: mysql:8.0
      environment:
        MYSQL_ROOT_PASSWORD: 159357
        MYSQL_DATABASE: forum
      volumes:
        - mysql_data:/var/lib/mysql
      healthcheck:
        test: ["CMD", "mysqladmin", "ping", "-h", "localhost"]
        interval: 10s
        - mysql_data:/var/lib/mysql
      healthcheck:
        test: ["CMD", "mysqladmin", "ping", "-h", "localhost"]
        interval: 10s
        retries: 5

  volumes:
    mysql_data:

  步骤 12.5 — 部署到服务器
  # 在本地打包
  git push  # 推到 GitHub

  # 在服务器上
  git clone 你的仓库
  docker compose up -d --build

---
## 你现在应该做的

开始写前端 Forum 页面。后端全部就绪，`mvn spring-boot:run` 即可启动：
- 注册/登录返回 JWT token
- 帖子/评论列表公开访问
- 发帖/评论/点赞/置顶需要 `Authorization: Bearer <token>` 请求头