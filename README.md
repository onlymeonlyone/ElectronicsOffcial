# ElectronicsOffcial — 电子科技协会官网

## 生产部署

```shell
cp .env.example .env          # 编辑 .env 修改密码
docker compose up -d --build
```

访问 `http://localhost`。

## 本地开发

```shell
# 启动 MySQL
cd backend && docker compose -f docker-compose.dev.yml up -d

# 启动后端
cd backend && mvn spring-boot:run

# 启动前端
npm install && npm run dev
```

浏览器访问 `http://localhost:5173`。
