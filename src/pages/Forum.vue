<template>
  <div class="forum-page">
    <div class="forum-header">
      <div class="header-row">
        <el-input
          v-model="searchQuery"
          placeholder="搜索帖子..."
          clearable
          class="search-input"
          @keyup.enter="handleSearch"
        >
          <template #prefix>
            <el-icon><Search /></el-icon>
          </template>
        </el-input>

        <div class="header-actions">
          <el-button type="primary" :icon="Plus" circle @click="showCreateDialog = true" />
          <template v-if="token">
            <el-button text @click="openNicknameDialog">
              <el-icon><User /></el-icon>
              {{ displayName }}
            </el-button>
            <el-button text @click="handleLogout">退出</el-button>
          </template>
          <template v-else>
            <el-button text @click="showLoginDialog = true">登录</el-button>
            <el-button text @click="showRegisterDialog = true">注册</el-button>
          </template>
        </div>
      </div>
      <div class="sort-row">
        <el-button text class="sort-btn" @click="cycleSort">
          {{ sortLabel }}
        </el-button>
      </div>
    </div>

    <div v-if="loading" class="loading-state">
      <el-icon class="is-loading" :size="32"><Loading /></el-icon>
      <p>加载中...</p>
    </div>

    <div v-else-if="posts.length === 0" class="empty-state">
      <el-icon :size="48"><ChatLineSquare /></el-icon>
      <p>暂无帖子</p>
    </div>

    <template v-else>
      <div v-for="post in posts" :key="post.id" class="post-card" @click="goToPost(post.id)">
        <el-card shadow="hover" class="post-item">
          <div v-if="post.title || post.isPinned" class="post-title-row">
            <el-tag v-if="post.isPinned" type="warning" size="small" class="pin-tag">置顶</el-tag>
            <h3 v-if="post.title" class="post-title">{{ post.title }}</h3>
          </div>
          <p class="post-excerpt">{{ post.content.slice(0, 120) }}{{ post.content.length > 120 ? '...' : '' }}</p>
          <div class="post-footer">
            <el-button text :type="likedPosts.has(post.id) ? 'warning' : 'default'" @click.stop="handleLike(post.id)">
              <el-icon><StarFilled /></el-icon>
              {{ post.likeCount }}
            </el-button>
            <span class="comment-count">
              <el-icon><ChatLineSquare /></el-icon>
              {{ post.commentCount }}
            </span>
            <el-dropdown
              v-if="canManagePost(post)"
              trigger="click"
              @command="(cmd: string) => handlePostCommand(cmd, post)"
              @click.stop
            >
              <el-button text class="more-btn" @click.stop>
                <el-icon><MoreFilled /></el-icon>
              </el-button>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item v-if="isAdmin" command="togglePinPost">
                    {{ post.isPinned ? '取消置顶' : '置顶' }}
                  </el-dropdown-item>
                  <el-dropdown-item
                    v-if="isAdmin || Number(userId) === post.authorId"
                    command="deletePost"
                  >
                    删除
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </el-card>
      </div>
    </template>

    <el-dialog v-model="showLoginDialog" title="登录" width="400px" :close-on-click-modal="false">
      <el-form ref="loginFormRef" :model="loginForm" :rules="loginRules" label-width="0">
        <el-form-item prop="username">
          <el-input v-model="loginForm.username" placeholder="用户名" :prefix-icon="User" />
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="loginForm.password" type="password" placeholder="密码" :prefix-icon="Lock" show-password />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="dialog-btn" :loading="loginLoading" @click="handleLogin">
            登录
          </el-button>
        </el-form-item>
      </el-form>
      <div class="dialog-footer-text">
        还没有账号？
        <el-link type="primary" @click="switchToRegister">立即注册</el-link>
      </div>
    </el-dialog>

    <el-dialog v-model="showRegisterDialog" title="注册" width="400px" :close-on-click-modal="false">
      <el-form ref="registerFormRef" :model="registerForm" :rules="registerRules" label-width="0">
        <el-form-item prop="username">
          <el-input v-model="registerForm.username" placeholder="用户名" :prefix-icon="User" />
        </el-form-item>
        <el-form-item prop="nickname">
          <el-input v-model="registerForm.nickname" placeholder="昵称" :prefix-icon="User" />
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="registerForm.password" type="password" placeholder="密码" :prefix-icon="Lock" show-password />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="dialog-btn" :loading="registerLoading" @click="handleRegister">
            注册
          </el-button>
        </el-form-item>
      </el-form>
      <div class="dialog-footer-text">
        已有账号？
        <el-link type="primary" @click="switchToLogin">立即登录</el-link>
      </div>
    </el-dialog>

    <el-dialog v-model="showCreateDialog" title="发帖" width="600px" :close-on-click-modal="false">
      <el-form ref="createFormRef" :model="createForm" :rules="createRules" label-width="0">
        <el-form-item prop="title">
          <el-input v-model="createForm.title" placeholder="标题" maxlength="200" />
        </el-form-item>
        <el-form-item prop="content">
          <el-input
            v-model="createForm.content"
            type="textarea"
            :rows="8"
            placeholder="内容"
            maxlength="50000"
            show-word-limit
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="dialog-btn" :loading="createLoading" @click="handleCreatePost">
            发布
          </el-button>
        </el-form-item>
      </el-form>
    </el-dialog>

    <el-dialog v-model="showNicknameDialog" title="修改昵称" width="400px" :close-on-click-modal="false">
      <el-input v-model="nicknameForm" placeholder="输入新昵称" maxlength="50" />
      <template #footer>
        <el-button @click="showNicknameDialog = false">取消</el-button>
        <el-button type="primary" :loading="nicknameLoading" @click="handleUpdateNickname">
          保存
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'
import {
  Search, Loading, ChatLineSquare, User, Clock, StarFilled, Lock, Plus, MoreFilled
} from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'
import { getPosts, createPost, login, register, toggleLike, getMe, updateNickname, togglePinPost, deletePost } from '@/api/forum'
import type { PostItem, UserInfo } from '@/api/forum'

const router = useRouter()

const posts = ref<PostItem[]>([])
const loading = ref(true)
const searchQuery = ref('')
const likedPosts = ref(new Set<number>())
const token = ref(localStorage.getItem('token') || '')
const userId = ref(localStorage.getItem('userId') || '')
const userRole = ref(localStorage.getItem('userRole') || '')
const displayName = ref(localStorage.getItem('displayName') || '')
const pendingCreate = ref(false)
const sortField = ref('createdAt')
const sortDir = ref('desc')

const sortCycle = [
  { field: 'createdAt', dir: 'desc', label: '时间↓' },
  { field: 'createdAt', dir: 'asc', label: '时间↑' },
  { field: 'likeCount', dir: 'desc', label: '点赞↓' },
  { field: 'likeCount', dir: 'asc', label: '点赞↑' },
  { field: 'commentCount', dir: 'desc', label: '评论↓' },
  { field: 'commentCount', dir: 'asc', label: '评论↑' },
]
const sortIndex = ref(0)

const sortLabel = computed(() => sortCycle[sortIndex.value].label)
const isAdmin = computed(() => userRole.value === 'ADMIN')

function canManagePost(post: PostItem) {
  return isAdmin.value || Number(userId.value) === post.authorId
}

onMounted(() => {
  fetchPosts()
  if (token.value) fetchMe()
})

async function fetchMe() {
  try {
    const res = await getMe()
    const u: UserInfo = res.data
    displayName.value = u.nickname || u.username
    userId.value = String(u.id)
    userRole.value = u.role || 'USER'
    localStorage.setItem('displayName', displayName.value)
    localStorage.setItem('userId', userId.value)
    localStorage.setItem('userRole', userRole.value)
  } catch {
    token.value = ''
    localStorage.removeItem('token')
    localStorage.removeItem('userId')
    localStorage.removeItem('userRole')
    localStorage.removeItem('displayName')
  }
}

async function fetchPosts(title?: string) {
  loading.value = true
  try {
    const params: any = { sortField: sortField.value, sortDir: sortDir.value }
    if (title) params.title = title
    const res = await getPosts(params)
    posts.value = res.data
    const liked = new Set<number>()
    res.data.forEach((p: PostItem) => { if (p.liked) liked.add(p.id) })
    likedPosts.value = liked
  } catch {
    posts.value = []
  } finally {
    loading.value = false
  }
}

function cycleSort() {
  sortIndex.value = (sortIndex.value + 1) % sortCycle.length
  const s = sortCycle[sortIndex.value]
  sortField.value = s.field
  sortDir.value = s.dir
  fetchPosts(searchQuery.value || undefined)
}

function handleSearch() {
  fetchPosts(searchQuery.value || undefined)
}

function goToPost(id: number) {
  router.push(`/forum/${id}`)
}

async function handleLike(postId: number) {
  if (!token.value) {
    showLoginDialog.value = true
    return
  }
  try {
    const res = await toggleLike(1, postId)
    const { liked, likeCount } = res.data
    const post = posts.value.find(p => p.id === postId)
    if (post) {
      post.likeCount = likeCount
      post.liked = liked
      if (liked) {
        likedPosts.value.add(postId)
      } else {
        likedPosts.value.delete(postId)
      }
    }
  } catch { /* ignore */ }
}

function handlePostCommand(cmd: string, post: PostItem) {
  if (cmd === 'togglePinPost') handleTogglePinPost(post)
  else if (cmd === 'deletePost') handleDeletePost(post)
}

async function handleTogglePinPost(post: PostItem) {
  try {
    await togglePinPost(post.id)
    ElMessage.success(post.isPinned ? '已取消置顶' : '已置顶')
    fetchPosts(searchQuery.value || undefined)
  } catch (e: any) {
    ElMessage.error(e?.message || '操作失败')
  }
}

async function handleDeletePost(post: PostItem) {
  try {
    await ElMessageBox.confirm('确定删除该帖子？', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await deletePost(post.id)
    ElMessage.success('已删除')
    fetchPosts(searchQuery.value || undefined)
  } catch { /* ignore cancel */ }
}

function handleLogout() {
  token.value = ''
  displayName.value = ''
  userId.value = ''
  userRole.value = ''
  likedPosts.value = new Set()
  localStorage.removeItem('token')
  localStorage.removeItem('displayName')
  localStorage.removeItem('userId')
  localStorage.removeItem('userRole')
  ElMessage.success('已退出')
}

const showLoginDialog = ref(false)
const showRegisterDialog = ref(false)
const showCreateDialog = ref(false)
const showNicknameDialog = ref(false)

const loginLoading = ref(false)
const registerLoading = ref(false)
const createLoading = ref(false)
const nicknameLoading = ref(false)
const nicknameForm = ref('')

const loginFormRef = ref<FormInstance>()
const registerFormRef = ref<FormInstance>()
const createFormRef = ref<FormInstance>()

const loginForm = ref({ username: '', password: '' })
const registerForm = ref({ username: '', password: '', nickname: '' })
const createForm = ref({ title: '', content: '' })

const loginRules: FormRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const registerRules: FormRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const createRules: FormRules = {
  content: [{ required: true, message: '请输入内容', trigger: 'blur' }]
}

async function handleLogin() {
  const valid = await loginFormRef.value?.validate().catch(() => false)
  if (!valid) return
  loginLoading.value = true
  try {
    const res = await login(loginForm.value) as any
    token.value = res.data
    localStorage.setItem('token', res.data)
    showLoginDialog.value = false
    loginForm.value = { username: '', password: '' }
    await fetchMe()
    ElMessage.success('登录成功')
    if (pendingCreate.value) {
      pendingCreate.value = false
      showCreateDialog.value = true
    }
  } catch (e: any) {
    ElMessage.error(e?.message || '登录失败')
  } finally {
    loginLoading.value = false
  }
}

async function handleRegister() {
  const valid = await registerFormRef.value?.validate().catch(() => false)
  if (!valid) return
  registerLoading.value = true
  try {
    await register(registerForm.value)
    showRegisterDialog.value = false
    showLoginDialog.value = true
    registerForm.value = { username: '', password: '', nickname: '' }
    ElMessage.success('注册成功，请登录')
  } catch (e: any) {
    ElMessage.error(e?.message || '注册失败')
  } finally {
    registerLoading.value = false
  }
}

async function handleCreatePost() {
  if (!token.value) {
    showCreateDialog.value = false
    pendingCreate.value = true
    showLoginDialog.value = true
    return
  }
  const valid = await createFormRef.value?.validate().catch(() => false)
  if (!valid) return
  createLoading.value = true
  try {
    await createPost(createForm.value)
    showCreateDialog.value = false
    createForm.value = { title: '', content: '' }
    ElMessage.success('发布成功')
    fetchPosts()
  } catch (e: any) {
    ElMessage.error(e?.message || '发布失败')
  } finally {
    createLoading.value = false
  }
}

function switchToRegister() {
  showLoginDialog.value = false
  showRegisterDialog.value = true
}

function switchToLogin() {
  showRegisterDialog.value = false
  showLoginDialog.value = true
}

function openNicknameDialog() {
  nicknameForm.value = displayName.value
  showNicknameDialog.value = true
}

async function handleUpdateNickname() {
  if (!nicknameForm.value.trim()) return
  nicknameLoading.value = true
  try {
    await updateNickname(nicknameForm.value.trim())
    displayName.value = nicknameForm.value.trim()
    localStorage.setItem('displayName', displayName.value)
    showNicknameDialog.value = false
    ElMessage.success('昵称已更新')
  } catch (e: any) {
    ElMessage.error(e?.message || '修改失败')
  } finally {
    nicknameLoading.value = false
  }
}
</script>

<style scoped>
.forum-page {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}

.forum-header {
  margin-bottom: 20px;
}

.header-row {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-top: 12px;
}

.sort-row {
  display: flex;
  align-items: center;
  gap: 4px;
  margin-top: 8px;
}

.sort-btn {
  font-size: 0.85rem;
  color: var(--el-text-color-secondary);
}

.search-input {
  flex: 1;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 4px;
  flex-shrink: 0;
}

.loading-state,
.empty-state {
  text-align: center;
  padding: 60px 20px;
  color: var(--el-text-color-secondary);
}

.loading-state p,
.empty-state p {
  margin-top: 12px;
}

.post-card {
  margin-bottom: 16px;
  cursor: pointer;
}

.post-item {
  transition: transform 0.2s;
}

.post-item:hover {
  transform: translateY(-2px);
}

.post-title-row {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 8px;
}

.pin-tag {
  flex-shrink: 0;
}

.post-title {
  margin: 0;
  font-size: 1.1rem;
  color: var(--el-text-color-primary);
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.post-excerpt {
  color: var(--el-text-color-secondary);
  font-size: 0.9rem;
  line-height: 1.5;
  margin: 0 0 12px;
}

.post-footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding-top: 8px;
  border-top: 1px solid var(--el-border-color-lighter);
}

.comment-count {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 0.85rem;
  color: var(--el-text-color-secondary);
  margin-left: auto;
  margin-right: 4px;
}

.more-btn {
  padding: 4px;
  font-size: 1rem;
}

.dialog-btn {
  width: 100%;
}

.dialog-footer-text {
  text-align: center;
  margin-top: 12px;
  font-size: 0.9rem;
  color: var(--el-text-color-secondary);
}

@media (max-width: 768px) {
  .forum-page {
    padding: 12px;
  }

  .header-row {
    flex-wrap: wrap;
  }
}
</style>
