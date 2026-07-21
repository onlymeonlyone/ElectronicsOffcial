<template>
  <div class="post-detail-page">
    <div v-if="loading" class="loading-state">
      <el-icon class="is-loading" :size="32"><Loading /></el-icon>
      <p>加载中...</p>
    </div>

    <div v-else-if="!post" class="empty-state">
      <el-icon :size="48"><ChatLineSquare /></el-icon>
      <p>帖子不存在</p>
      <el-button type="primary" @click="goBack">返回论坛</el-button>
    </div>

    <template v-else>
      <el-button text class="back-btn" @click="goBack">
        <el-icon><ArrowLeft /></el-icon>
返回
      </el-button>

      <el-card class="post-card">
        <div v-if="post.title || post.isPinned" class="post-title-row">
          <el-tag v-if="post.isPinned" type="warning" size="small">置顶</el-tag>
          <h1 v-if="post.title" class="post-title">{{ post.title }}</h1>
        </div>

        <div class="post-meta">
          <span class="meta-item">
            <el-icon><User /></el-icon>
            {{ post.authorName }}
          </span>
          <span class="meta-item">
            <el-icon><Clock /></el-icon>
            {{ formatTime(post.createdAt) }}
          </span>
        </div>

        <el-divider v-if="post.title" />

        <div class="post-body">{{ post.content }}</div>
      </el-card>

      <div class="comments-section">
        <div class="comments-header">
          <h3 class="comments-title">评论 ({{ comments.length }})</h3>
          <div class="comment-sort-group">
            <el-button text class="sort-btn" @click="cycleCommentSort">
              {{ commentSortLabel }}
            </el-button>
          </div>
        </div>

        <div v-if="comments.length === 0" class="empty-comments">
          <p>暂无评论，来发表第一条吧</p>
        </div>

        <div v-for="comment in comments" :key="comment.id" class="comment-item">
          <el-card shadow="never" class="comment-card">
            <div class="comment-meta">
              <span class="comment-author">
                <el-icon><User /></el-icon>
                {{ comment.authorName }} #{{ comment.floorNumber }}
                <el-tag v-if="comment.isPinned" type="warning" size="small">置顶</el-tag>
              </span>
              <span>{{ formatTime(comment.createdAt) }}</span>
            </div>
            <p class="comment-content">{{ comment.content }}</p>
            <div class="comment-footer">
              <el-button
                text
                :type="comment.liked ? 'warning' : 'default'"
                size="small"
                @click="handleCommentLike(comment)"
              >
                <el-icon><StarFilled /></el-icon>
                {{ comment.likeCount }}
              </el-button>
              <el-dropdown
                v-if="canManageComment(comment)"
                trigger="click"
                @command="(cmd: string) => handleCommentCommand(cmd, comment)"
              >
                <el-button text class="more-btn" @click.stop>
                  <el-icon><MoreFilled /></el-icon>
                </el-button>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item
                      v-if="isPostAuthor || isAdmin"
                      command="togglePinComment"
                    >
                      {{ comment.isPinned ? '取消置顶' : '置顶' }}
                    </el-dropdown-item>
                    <el-dropdown-item
                      v-if="isAdmin || Number(currentUserId) === comment.authorId"
                      command="deleteComment"
                    >
                      删除
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </div>
          </el-card>
        </div>
      </div>

      <div class="bottom-bar">
        <el-button
          text
          :type="liked ? 'warning' : 'default'"
          class="like-btn"
          @click="handleLike"
        >
          <el-icon><StarFilled /></el-icon>
          {{ post.likeCount }}
        </el-button>
        <el-input
          v-model="newComment"
          placeholder="写下你的评论..."
          maxlength="2000"
          class="comment-input"
          @keyup.enter="handleAddComment"
        />
        <el-button
          type="primary"
          :loading="commentLoading"
          :disabled="!newComment.trim()"
          class="send-btn"
          @click="handleAddComment"
        >
          发送
        </el-button>
      </div>
    </template>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Loading, ChatLineSquare, ArrowLeft, User, Clock, StarFilled, MoreFilled } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getPost, getComments, addComment, toggleLike, togglePinComment, deleteComment } from '@/api/forum'
import type { PostItem, CommentItem } from '@/api/forum'

const route = useRoute()
const router = useRouter()

const post = ref<PostItem | null>(null)
const comments = ref<CommentItem[]>([])
const loading = ref(true)
const liked = ref(false)
const newComment = ref('')
const commentLoading = ref(false)
const token = ref(localStorage.getItem('token') || '')
const currentUserId = ref(localStorage.getItem('userId') || '')
const currentUserRole = ref(localStorage.getItem('userRole') || '')
const commentSortField = ref('createdAt')
const commentSortDir = ref('desc')

const commentSortCycle = [
  { field: 'createdAt', dir: 'desc', label: '时间↓' },
  { field: 'createdAt', dir: 'asc', label: '时间↑' },
  { field: 'likeCount', dir: 'desc', label: '点赞↓' },
  { field: 'likeCount', dir: 'asc', label: '点赞↑' },
]
const commentSortIndex = ref(0)

const commentSortLabel = computed(() => commentSortCycle[commentSortIndex.value].label)
const isAdmin = computed(() => currentUserRole.value === 'ADMIN')
const isPostAuthor = computed(() => post.value && Number(currentUserId.value) === post.value.authorId)

watch(() => post.value?.liked, (val) => {
  if (val !== undefined) liked.value = val
}, { immediate: true })

function canManageComment(comment: CommentItem) {
  return isAdmin.value || isPostAuthor.value || Number(currentUserId.value) === comment.authorId
}

const postId = Number(route.params.id)

onMounted(async () => {
  await Promise.all([fetchPost(), fetchComments()])
  loading.value = false
})

async function fetchPost() {
  try {
    const res = await getPost(postId)
    post.value = res.data
  } catch {
    post.value = null
  }
}

async function fetchComments() {
  try {
    const res = await getComments(postId, { sortField: commentSortField.value, sortDir: commentSortDir.value })
    comments.value = res.data
  } catch {
    comments.value = []
  }
}

function cycleCommentSort() {
  commentSortIndex.value = (commentSortIndex.value + 1) % commentSortCycle.length
  const s = commentSortCycle[commentSortIndex.value]
  commentSortField.value = s.field
  commentSortDir.value = s.dir
  fetchComments()
}

async function handleLike() {
  if (!token.value) {
    ElMessage.warning('请先登录')
    return
  }
  try {
    const res = await toggleLike(1, postId)
    const { liked: newLiked, likeCount } = res.data
    liked.value = newLiked
    if (post.value) {
      post.value.likeCount = likeCount
      post.value.liked = newLiked
    }
  } catch { /* ignore */ }
}

async function handleCommentLike(comment: CommentItem) {
  if (!token.value) {
    ElMessage.warning('请先登录')
    return
  }
  try {
    const res = await toggleLike(2, comment.id)
    const { liked: newLiked, likeCount } = res.data
    comment.liked = newLiked
    comment.likeCount = likeCount
  } catch { /* ignore */ }
}

async function handleAddComment() {
  if (!token.value) {
    ElMessage.warning('请先登录')
    return
  }
  if (!newComment.value.trim()) return
  commentLoading.value = true
  try {
    await addComment(postId, { content: newComment.value })
    newComment.value = ''
    ElMessage.success('评论成功')
    fetchComments()
    fetchPost()
  } catch (e: any) {
    ElMessage.error(e?.message || '评论失败')
  } finally {
    commentLoading.value = false
  }
}

function handleCommentCommand(cmd: string, comment: CommentItem) {
  if (cmd === 'togglePinComment') handleTogglePinComment(comment)
  else if (cmd === 'deleteComment') handleDeleteComment(comment)
}

async function handleTogglePinComment(comment: CommentItem) {
  try {
    await togglePinComment(postId, comment.id)
    ElMessage.success(comment.isPinned ? '已取消置顶' : '已置顶')
    fetchComments()
  } catch (e: any) {
    ElMessage.error(e?.message || '操作失败')
  }
}

async function handleDeleteComment(comment: CommentItem) {
  try {
    await ElMessageBox.confirm('确定删除该评论？', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await deleteComment(postId, comment.id)
    ElMessage.success('已删除')
    fetchComments()
    fetchPost()
  } catch { /* ignore cancel */ }
}

function goBack() {
  router.push('/forum')
}

function formatTime(t: string) {
  if (!t) return ''
  return new Date(t).toLocaleString('zh-CN')
}
</script>

<style scoped>
.post-detail-page {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
  padding-bottom: 80px;
}

.loading-state,
.empty-state {
  text-align: center;
  padding: 60px 20px;
  color: var(--el-text-color-secondary);
}

.empty-state p {
  margin-top: 12px;
  margin-bottom: 16px;
}

.back-btn {
  margin-bottom: 16px;
}

.post-card {
  margin-bottom: 24px;
}

.post-title-row {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
}

.post-title {
  margin: 0;
  font-size: 1.4rem;
  color: var(--el-text-color-primary);
}

.post-meta {
  display: flex;
  gap: 16px;
  font-size: 0.85rem;
  color: var(--el-text-color-secondary);
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 4px;
}

.post-body {
  font-size: 1rem;
  line-height: 1.8;
  white-space: pre-wrap;
  color: var(--el-text-color-primary);
}

.comments-section {
  margin-top: 24px;
}

.comments-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.comments-title {
  font-size: 1.1rem;
  color: var(--el-text-color-primary);
  margin: 0;
}

.comment-sort-group {
  display: flex;
  gap: 4px;
}

.sort-btn {
  font-size: 0.85rem;
  color: var(--el-text-color-secondary);
}

.empty-comments {
  text-align: center;
  padding: 40px 20px;
  color: var(--el-text-color-secondary);
}

.comment-item {
  margin-bottom: 12px;
}

.comment-card {
  background: var(--el-fill-color-lighter);
}

.comment-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
  font-size: 0.85rem;
  color: var(--el-text-color-secondary);
}

.comment-author {
  display: flex;
  align-items: center;
  gap: 4px;
}

.comment-content {
  margin: 0;
  font-size: 0.95rem;
  line-height: 1.6;
  white-space: pre-wrap;
  color: var(--el-text-color-primary);
}

.comment-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 8px;
}

.more-btn {
  padding: 4px;
  font-size: 1rem;
}

.bottom-bar {
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 12px;
  background: var(--el-bg-color);
  border-top: 1px solid var(--el-border-color-lighter);
  box-shadow: 0 -2px 8px rgba(0, 0, 0, 0.06);
  z-index: 100;
}

.like-btn {
  flex-shrink: 0;
}

.comment-input {
  flex: 1;
}

.send-btn {
  flex-shrink: 0;
}

@media (max-width: 768px) {
  .post-detail-page {
    padding: 12px;
    padding-bottom: 72px;
  }

  .post-title {
    font-size: 1.2rem;
  }

  .bottom-bar {
    padding: 6px 8px;
  }
}
</style>
