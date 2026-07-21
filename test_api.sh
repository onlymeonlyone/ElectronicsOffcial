#!/bin/bash
case "$1" in
  init)
    docker compose exec -T mysql mysql -uroot -p159357 forum << 'SQL'
CREATE TABLE all_user (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  nickname VARCHAR(50) COMMENT '昵称',
  avatar VARCHAR(255) DEFAULT '' COMMENT '头像',
  role VARCHAR(20) DEFAULT 'USER' COMMENT '权限(USER/ADMIN)',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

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

CREATE TABLE user_like (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  target_type TINYINT NOT NULL COMMENT '1=帖子 2=评论',
  target_id BIGINT NOT NULL COMMENT '目标id',
  user_id BIGINT NOT NULL COMMENT '点赞者id',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uk_target_user (target_type, target_id, user_id),
  FOREIGN KEY (user_id) REFERENCES all_user(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
SQL
    echo "Tables created"
    ;;
  test)
    echo '=== LOGIN ==='
    RESP=$(curl -s -X POST http://localhost/api/auth/login -H 'Content-Type: application/json' -d '{"username":"testuser","password":"test1234"}')
    echo "$RESP"
    if echo "$RESP" | grep -q '"code":200'; then
      TOKEN=$(echo "$RESP" | python3 -c 'import sys,json; print(json.load(sys.stdin)["data"])')
      echo "TOKEN: OK"
      echo '=== /me ==='
      curl -s -H "Authorization: Bearer $TOKEN" http://localhost/api/auth/me
    else
      echo '=== REGISTER first ==='
      curl -s -X POST http://localhost/api/auth/register -H 'Content-Type: application/json' -d '{"username":"testuser","password":"test1234","nickname":"tester"}'
      echo ''
      echo '=== LOGIN retry ==='
      RESP=$(curl -s -X POST http://localhost/api/auth/login -H 'Content-Type: application/json' -d '{"username":"testuser","password":"test1234"}')
      echo "$RESP"
      TOKEN=$(echo "$RESP" | python3 -c 'import sys,json; print(json.load(sys.stdin)["data"])')
      echo "TOKEN: OK"
      echo '=== /me ==='
      curl -s -H "Authorization: Bearer $TOKEN" http://localhost/api/auth/me
    fi
    ;;
  *)
    echo "Usage: $0 init|test"
    ;;
esac
