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
SHOW TABLES;
EXIT;
```

#### 启动 Spring Boot

```shell
cd backend
mvn spring-boot:run
```

#### 启动前端

```shell
npm run dev
```

浏览器访问 http://localhost:5173/forum 进入论坛。

---

## 数据库结构

```sql
-- 用户表
CREATE TABLE all_user (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  nickname VARCHAR(50) COMMENT '昵称',
  avatar VARCHAR(255) DEFAULT '' COMMENT '头像',
  role VARCHAR(20) DEFAULT 'USER' COMMENT '权限(USER/ADMIN)',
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
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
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
  FOREIGN KEY (post_id) REFERENCES post(id) ON DELETE CASCADE,
  FOREIGN KEY (author_id) REFERENCES all_user(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 点赞记录表
CREATE TABLE user_like (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  target_type TINYINT NOT NULL COMMENT '1=帖子 2=评论',
  target_id BIGINT NOT NULL COMMENT '目标id',
  user_id BIGINT NOT NULL COMMENT '点赞者id',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uk_target_user (target_type, target_id, user_id),
  FOREIGN KEY (user_id) REFERENCES all_user(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

---

## 代码结构

```
ElectronicsOffcial/
├── docker-compose.yml                   生产编排
├── Dockerfile                           前端镜像（Node → nginx）
├── nginx.conf                           nginx SPA fallback + /api 代理
├── .env.example                         生产环境变量模板
├── src/
│   ├── main.ts
│   ├── App.vue
│   ├── api/
│   │   └── forum.ts                   论坛 API 封装 (axios + Token + TypeScript 类型)
│   ├── assets/
│   │   ├── global.css
│   │   ├── images/
│   │   └── videos/
│   ├── components/
│   │   ├── Layout.vue
│   │   ├── TechNavbar.vue
│   │   └── Footer.vue
│   ├── pages/
│   │   ├── Home.vue
│   │   ├── Department.vue
│   │   ├── About.vue
│   │   ├── Forum.vue                   帖子列表 + 登录/注册/发帖弹窗
│   │   └── ForumPost.vue               帖子详情 + 评论区
│   └── router/
│       └── index.ts
└── backend/
    ├── .env
    ├── docker-compose.dev.yml
    ├── Dockerfile
    ├── pom.xml
    └── src/main/
        ├── resources/
        │   └── application.yml
        └── java/xyz/dzkjxh/
            ├── MyApplication.java
            ├── entity/
            │   ├── AllUser.java
            │   ├── Post.java
            │   ├── Comment.java
            │   └── UserLike.java
            ├── dto/
            │   ├── LoginRequest.java
            │   ├── RegisterRequest.java
            │   ├── PostRequest.java
            │   ├── CommentRequest.java
            │   ├── Result.java            统一响应 { code, message, data }
            │   ├── PostVO.java            帖子响应（含 authorName, liked）
            │   └── CommentVO.java         评论响应（含 authorName, floorNumber, liked）
            ├── mapper/
            │   ├── UserMapper.java
            │   ├── PostMapper.java
            │   ├── CommentMapper.java
            │   └── UserLikeMapper.java
            ├── service/
            │   ├── AuthService.java
            │   ├── PostService.java
            │   ├── CommentService.java
            │   ├── LikeService.java
            │   └── impl/
            │       ├── AuthServiceImpl.java
            │       ├── PostServiceImpl.java
            │       ├── CommentServiceImpl.java
            │       └── LikeServiceImpl.java
            ├── controller/
            │   ├── AuthController.java
            │   ├── PostController.java
            │   ├── CommentController.java
            │   └── LikeController.java
            └── config/
                ├── JwtUtil.java
                ├── JwtFilter.java
                ├── SecurityConfig.java
                └── GlobalExceptionHandler.java
```

---

## Entity 层

每个类对应一个数据库表，使用 Spring Data JDBC 的 `@Table` / `@Id` / `@Column` 注解。

| Entity | 表 | 备注 |
|--------|------|------|
| `AllUser` | `all_user` | 用户 |
| `Post` | `post` | 帖子 |
| `Comment` | `comment` | 评论 |
| `UserLike` | `user_like` | 点赞记录 |

---

## DTO 层

| DTO | 用途 |
|-----|------|
| `LoginRequest` | 登录请求 `{ username, password }` |
| `RegisterRequest` | 注册请求 `{ username, password, nickname }` |
| `PostRequest` | 发帖请求（title 可选, content 必填） |
| `CommentRequest` | 评论请求（content 必填, max=2000） |
| `Result` | 统一响应 `{ code: 200/400, message, data }` |
| `PostVO` | 帖子响应 — 比 Entity 多 `authorName`（nickname ?? username）和 `liked`（当前用户是否已点赞） |
| `CommentVO` | 评论响应 — 比 Entity 多 `authorName`, `floorNumber`（按创建时间升序编号, 不受排序影响）, `liked` |

---

## Mapper 层

| Mapper | 继承 | 额外方法 |
|--------|------|----------|
| `UserMapper` | `CrudRepository<AllUser, Long>` | `findByUsername(String)` 精确查 |
| `PostMapper` | `PagingAndSortingRepository<Post, Long>` | `searchByTitleOrContent(String keyword)` 标题/内容模糊搜索（不用 Sort, 排序改为内存实现） |
| `CommentMapper` | `PagingAndSortingRepository<Comment, Long>` | `findByPostId(Long, Sort)` 查评论列表, `countByPostId(Long)` 统计某帖评论数 |
| `UserLikeMapper` | `CrudRepository<UserLike, Long>` | `findByTargetTypeAndTargetIdAndUserId(...)` 查是否已赞, `deleteByTargetTypeAndTargetIdAndUserId(...)` 取消赞 |

`targetType`: 1=帖子, 2=评论

---

## 认证机制 (JWT + BCrypt + Spring Security)

| 组件 | 说明 |
|------|------|
| `JwtUtil` | HMAC-SHA 密钥, 7天过期, `generateToken(userId, role)` + `validateToken(token)`. JWT payload 含 `sub=userId` + `role` claim |
| `JwtFilter` | `OncePerRequestFilter`. `/api/auth/login` + `/api/auth/register` 直接放行. `GET /api/posts/**` 如有 token 则静默解析（设 `userId`/`role` attribute, 不强制 401）. 其余路径强制 Bearer token 验证并设 `SecurityContext` |
| `SecurityConfig` | CSRF 禁用, stateless session. 公开路径: `/api/auth/login`, `/api/auth/register`, `GET /api/posts/**`. 其余需认证. 注册 `BCryptPasswordEncoder` + 空 `InMemoryUserDetailsManager` |
| `AuthServiceImpl` | 注册: BCrypt 加密 → 入库. 登录: BCrypt 比对 → 返回 JWT（token 中 role 取自数据库实际值, 非硬编码） |

---

## Service 层

### `AuthServiceImpl`
- `register(RegisterRequest)` → 查重 → BCrypt → 入库
- `login(LoginRequest)` → 查用户 → BCrypt.matches → `jwtUtil.generateToken(id, user.getRole())`
- `getUser(Long userId)` → 返回用户信息（隐藏密码）
- `updateNickname(Long userId, String nickname)` → 修改昵称

### `PostServiceImpl`
- `listPosts(sortField, sortDir, currentUserId)` → 查全部 → **内存排序**（置顶优先, 再按 sortField+sortDir）
- `searchPosts(keyword, sortField, sortDir, currentUserId)` → 模糊搜索 → 内存排序
- `getPost(id, currentUserId)` → 查帖子 + 填充 authorName + liked + 实时评论数
- `createPost(PostRequest, authorId)` → 创建帖子
- `togglePin(postId)` → 切换置顶
- `deletePost(postId, userId)` → 物理删除（校验: 管理员或发帖人）

内存排序规则：置顶帖始终在前 → 多个置顶帖之间按指定字段排序 → 非置顶帖之间按指定字段排序。评论数实时从 `comment` 表 `COUNT(*)` 获取，排序和显示使用同一份数据。

### `CommentServiceImpl`
- `listComments(postId, sortField, sortDir, currentUserId)` → 查评论 → 内存排序 → 计算楼层号（按 createdAt 升序, 不受排序影响）→ 填充 authorName + liked
- `addComment(postId, CommentRequest, authorId)` → 添加评论（评论数由后续 `countByPostId` 实时计算, 不做 Counter 增减）
- `togglePin(commentId, userId)` → 切换置顶（校验: 帖子发帖人或管理员）
- `deleteComment(commentId, userId)` → 物理删除（校验: 评论作者或管理员）

### `LikeServiceImpl`
- `toggleLike(targetType, targetId, userId)` → 已赞则删除记录（-1 like_count），未赞则插入记录（+1 like_count），同步更新 Post/Comment 的 `like_count`. 返回 `{ liked: boolean, likeCount: number }`

---

## Controller 层

| Controller | 方法 | 说明 | 认证 |
|------------|------|------|------|
| **AuthController** | `POST /api/auth/register` | 注册 | 公开 |
| | `POST /api/auth/login` | 登录, 返回 JWT token | 公开 |
| | `GET /api/auth/me` | 获取当前用户信息 | 需要 token |
| | `PUT /api/auth/nickname` | 修改昵称 | 需要 token |
| **PostController** | `GET /api/posts?sortField=&sortDir=&title=` | 帖子列表（支持搜索+排序） | 公开 (有 token 时返回 liked 状态) |
| | `GET /api/posts/{id}` | 帖子详情 | 公开 |
| | `POST /api/posts` | 发帖 | 需要 token |
| | `PUT /api/posts/{id}/pin` | 置顶/取消置顶（仅管理员） | 需要 token |
| | `DELETE /api/posts/{id}` | 删除帖子（管理员或发帖人） | 需要 token |
| **CommentController** | `GET /api/posts/{postId}/comments?sortField=&sortDir=` | 评论列表 | 公开 (有 token 时返回 liked 状态) |
| | `POST /api/posts/{postId}/comments` | 发表评论 | 需要 token |
| | `PUT /api/posts/{postId}/comments/{commentId}/pin` | 置顶评论（发帖人或管理员） | 需要 token |
| | `DELETE /api/posts/{postId}/comments/{commentId}` | 删除评论（评论作者或管理员） | 需要 token |
| **LikeController** | `POST /api/likes?targetType=&targetId=` | 切换点赞/取消赞 | 需要 token |

排序参数: `sortField` ∈ { createdAt, likeCount, commentCount } (评论无 commentCount), `sortDir` ∈ { asc, desc }. 默认 `createdAt,desc`.

---

## 前端

### `src/api/forum.ts` — API 封装

自动附加 Bearer token, 401 时清除本地存储, 所有接口返回类型化 `ApiResult<T>`.

导出的类型:
```typescript
PostItem { id, title, content, authorId, authorName, isPinned, likeCount, commentCount, createdAt, updatedAt, liked }
CommentItem { id, content, postId, authorId, authorName, floorNumber, isPinned, likeCount, createdAt, liked }
UserInfo { id, username, nickname, avatar, role, createdAt }
LikeResult { liked: boolean, likeCount: number }
```

导出的函数: `login`, `register`, `getMe`, `updateNickname`, `getPosts`, `getPost`, `createPost`, `togglePinPost`, `deletePost`, `getComments`, `addComment`, `togglePinComment`, `deleteComment`, `toggleLike`.

### `src/pages/Forum.vue` — 帖子列表页

功能:
- 搜索栏 (`GET /api/posts?title=`)
- 排序按钮: 单按钮 6 状态循环 `时间↓ → 时间↑ → 点赞↓ → 点赞↑ → 评论↓ → 评论↑`
- 帖子卡片: 标题/内容预览, 点赞按钮, 评论数, 三点菜单（置顶/删除）
- 登录/注册/发帖/改昵称弹窗 (el-dialog)
- 登录/注册后存储 `token` + `userId` + `userRole` + `displayName` 到 localStorage
- 无标题帖显示置顶标签但不显示空标题
- 三点菜单: 含置顶（仅管理员可见）和删除（管理员或发帖人可见），点击弹出确认框

存储的 localStorage key:
- `token` — JWT token
- `userId` — 当前用户 ID
- `userRole` — 当前用户角色 (USER/ADMIN)
- `displayName` — 昵称或用户名

### `src/pages/ForumPost.vue` — 帖子详情页

功能:
- 帖子正文 + 作者名 + 发帖时间（始终显示, 不依赖 title）
- 评论排序按钮: 单按钮 4 状态循环 `时间↓ → 时间↑ → 点赞↓ → 点赞↑`
- 评论卡片: 作者名 + #楼层号 + 置顶标签 + 内容 + 点赞按钮 + 三点菜单
- 底部固定栏: 点赞按钮 + 评论输入框 + 发送按钮
- 三点菜单: 含置顶（发帖人或管理员可见）和删除（评论作者或管理员可见），点击弹出确认框

### 路由

```
/forum        → Forum.vue
/forum/:id    → ForumPost.vue
```

`TechNavbar.vue` 中添加了"论坛"菜单项 (index=`/forum`). `vite.config.ts` 配置了 `/api` → `localhost:8080` 代理.

---

## 排序实现细节

**后端**: 全部使用 Java `Comparator` 内存排序，不依赖 Spring Data JDBC 的 `Sort`（避免属性名→列名映射不可靠问题）。

排序算法:
1. 先按 `isPinned DESC`（置顶帖在前）
2. 再按用户指定的字段和方向排序
3. 多个置顶帖之间、多个非置顶帖之间各自排序

评论排序同理，置顶评论始终在列表最前。

**前端**: 排序状态用单按钮循环切换，`const sortIndex = ref(0)` (响应式)，`computed(() => sortCycle[sortIndex.value].label)` 实时更新按钮文字。

---

## 权限模型

| 操作 | 权限 |
|------|------|
| 浏览帖子/评论 | 公开 |
| 发帖/评论 | 登录用户 |
| 点赞/取消赞 | 登录用户 |
| 置顶帖子 | 管理员 |
| 删除帖子 | 管理员 或 帖子作者 |
| 置顶评论 | 管理员 或 帖子作者 |
| 删除评论 | 管理员 或 评论作者 |
| 管理评论（三点菜单可见） | 管理员 或 帖子作者 或 评论作者 |

管理后台: 无独立 API — 直接 SQL 修改 `all_user.role = 'ADMIN'` 提升权限。

---

## 已知特殊处理

- **评论始终显示时间**: 不随排序切换而变化显示位置
- **帖子/评论点赞图标**: 进入页面时从服务端 `liked` 字段初始化，点击后从 `toggleLike` 返回值更新
- **评论数始终与 DB 同步**: 每次查询时通过 `COUNT(*) FROM comment WHERE post_id=:id` 实时计算
- **JWT 角色**: login 时从数据库读取实际 role 写入 token，不再硬编码 `"user"`

---

## Docker 部署

### 文件

| 文件 | 用途 |
|------|------|
| `docker-compose.yml` | 生产编排：mysql + backend + frontend |
| `backend/Dockerfile` | Maven → JDK 21 JRE 多阶段构建 |
| `Dockerfile` | Node 20 构建 Vue → nginx 运行时 |
| `nginx.conf` | SPA fallback + `/api/` → `backend:8080` 代理 |
| `.env` | `MYSQL_ROOT_PASSWORD`（git 忽略） |

### 架构

```
docker compose up -d --build
  ├── frontend (nginx + Vue SPA, port 80, 暴露宿主机)
  ├── backend  (Spring Boot, port 8080, 内部通信)
  └── mysql    (MySQL 8.0, port 3306, 内部通信)
```

### 关键配置

- backend 的 `spring.datasource.url` 在容器内通过 `SPRING_DATASOURCE_URL` 环境变量覆盖为 `jdbc:mysql://mysql:3306/forum`（利用 Docker DNS 解析 service name）
- MySQL 健康检查通过后才启动 backend（`depends_on condition: service_healthy`）
- nginx `try_files $uri /index.html` 处理 Vue Router history 模式
- 数据持久化：`mysql_data` named volume
