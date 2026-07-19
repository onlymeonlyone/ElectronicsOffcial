package com.example.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import java.time.LocalDateTime;

@Table("user_like")
public class UserLike {

    @Id
    private Long id;
    @Column("target_type")
    private Integer targetType;
    @Column("target_id")
    private Long targetId;
    @Column("user_id")
    private Long userId;
    @Column("created_at")
    private LocalDateTime createdAt;

    public UserLike() {}

    public UserLike(Integer targetType, Long targetId, Long userId) {
        this.targetType = targetType;
        this.targetId = targetId;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getTargetType() {
        return targetType;
    }

    public void setTargetType(Integer targetType) {
        this.targetType = targetType;
    }

    public Long getTargetId() {
        return targetId;
    }

    public void setTargetId(Long targetId) {
        this.targetId = targetId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
