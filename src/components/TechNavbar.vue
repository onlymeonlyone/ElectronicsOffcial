<!-- =====================================================
     TechNavbar.vue - 技术风格导航栏
     =====================================================
     说明：使用 Element Plus 的 el-menu 组件实现导航

     功能：
     1. el-menu 水平菜单，居中显示三个页面链接
     2. el-switch 暗色模式切换按钮，右上角
===================================================== -->

<template>
  <!-- 导航栏容器 -->
  <nav class="tech-navbar">

    <!-- 使用 el-menu 实现导航菜单（居中显示） -->
    <!-- :ellipsis="false" 禁用菜单项折叠 -->
    <!-- :router="true" 启用路由模式 -->
    <el-menu
      mode="horizontal"
      :ellipsis="false"
      :router="true"
      background-color="transparent"
      text-color="#fff"
      active-text-color="#fff"
      :default-active="$route.path"
      class="nav-menu"
    >
      <el-menu-item index="/home">
        <el-icon><HomeFilled /></el-icon>
        <span>首页</span>
      </el-menu-item>

      <el-menu-item index="/departments">
        <el-icon><OfficeBuilding /></el-icon>
        <span>部门</span>
      </el-menu-item>

      <el-menu-item index="/about">
        <el-icon><InfoFilled /></el-icon>
        <span>关于</span>
      </el-menu-item>
    </el-menu>

    <!-- 暗色模式切换 - el-switch -->
    <!-- v-model="isDark" 绑定状态 -->
    <!-- @change="toggleDark" 切换时调用函数 -->
    <!-- :active-action-icon="Moon" 开启时显示月亮图标 -->
    <!-- :inactive-action-icon="Sunny" 关闭时显示太阳图标 -->
    <div class="dark-toggle">
      <el-switch
        v-model="isDark"
        @change="toggleDark"
        :active-action-icon="Moon"
        :inactive-action-icon="Sunny"
        inline-prompt
        style="--el-switch-on-color: #1a1a2e; --el-switch-off-color: #ffeaa7;"
      />
    </div>

  </nav>
</template>

<script setup>
import { ref, onMounted } from 'vue'
// 从 Element Plus 图标库导入图标
import { HomeFilled, OfficeBuilding, InfoFilled, Moon, Sunny } from '@element-plus/icons-vue'

/* =====================================================
   暗色模式状态管理
   =====================================================
   原理：Element Plus 暗色模式通过给 <html> 添加 class="dark" 实现
   暗色模式 CSS 变量已在 main.ts 中引入
*/

// isDark: 当前是否为暗色模式（从 localStorage 读取初始值）
const isDark = ref(localStorage.getItem('theme') === 'dark')

// toggleDark: 切换暗色模式
// 参数：val - switch 的当前值（true=开启暗色，false=关闭暗色）
const toggleDark = (val) => {
  if (val) {
    // 开启暗色：给 <html> 添加 class="dark"
    document.documentElement.classList.add('dark')
    localStorage.setItem('theme', 'dark')
  } else {
    // 关闭暗色：移除 <html> 的 class="dark"
    document.documentElement.classList.remove('dark')
    localStorage.setItem('theme', 'light')
  }
}

// 组件挂载时，确保初始状态与 localStorage 一致
onMounted(() => {
  if (isDark.value) {
    document.documentElement.classList.add('dark')
  } else {
    document.documentElement.classList.remove('dark')
  }
})
</script>

<style scoped>
/* =====================================================
   导航栏容器样式
   ===================================================== */
.tech-navbar {
  background: linear-gradient(135deg, var(--el-color-primary), var(--el-color-primary-light-5));
  color: #fff;
  padding: 0 20px;
  box-shadow: var(--el-box-shadow-light);
  position: sticky;
  top: 0;
  z-index: 1000;
  border-radius: 0 0 var(--el-border-radius-small) var(--el-border-radius-small);
  margin: 0 20px;

  /* 弹性布局 - 菜单居中，按钮靠右 */
  display: flex;
  align-items: center;
}

/* =====================================================
   el-menu 菜单样式
   =====================================================
   flex: 1 占满剩余宽度
   justify-content: center 菜单项居中
*/
.nav-menu {
  background-color: transparent !important;
  border: none;
  flex: 1;
  justify-content: center;
}

/* 菜单项样式 */
:deep(.el-menu-item) {
  font-size: 1rem;
  height: 60px;
  color: #fff !important;

  &:hover {
    background-color: rgba(255, 255, 255, 0.15) !important;
  }

  &.is-active {
    background-color: rgba(255, 255, 255, 0.2) !important;
    font-weight: bold;
  }
}

/* =====================================================
   暗色模式切换按钮
   =====================================================
   固定在导航栏右侧
*/
.dark-toggle {
  margin-left: 16px;         /* 与菜单的间距 */
  flex-shrink: 0;            /* 防止被压缩 */
}

/* =====================================================
   响应式适配
   ===================================================== */
@media (max-width: 768px) {
  .tech-navbar {
    margin: 0;
    border-radius: 0;
    padding: 0 10px;
  }

  .dark-toggle {
    margin-left: 8px;
  }
}
</style>
