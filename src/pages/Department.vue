<!-- =====================================================
     Department.vue - 部门介绍页面
     =====================================================
     说明：展示协会各部门信息，点击卡片可查看部门详情

     使用的 Element Plus 组件：
     - el-row / el-col: 栅格布局（响应式网格）
     - el-card: 卡片组件，使用 shadow="hover" 悬停效果
     - el-icon: 图标组件
     - el-dialog: 弹窗组件
===================================================== -->

<template>
  <div class="department-page">

    <!-- =====================================================
         页面头部横幅
         =====================================================
         使用背景图片 + 渐变遮罩 + 白色文字
    -->
    <header class="department-header">
      <div class="header-overlay"></div>
      <div class="header-content">
        <h1>组织架构</h1>
        <p>持续传承 · 协同合作 · 共同成长</p>
      </div>
    </header>

    <!-- =====================================================
         主内容区域
         =====================================================
    -->
    <main class="department-main">
      <div class="container">

        <section class="departments-section">
          <!-- 使用 section-title 全局样式类 -->
          <h2 class="section-title">部门介绍</h2>
          <div class="section-divider"></div>

          <!-- 第一行：前 3 个部门 -->
          <!-- el-row :gutter="20" 列间距 20px -->
          <!-- justify="center" 内容居中 -->
          <el-row :gutter="20" class="mb-20">
            <el-col
              :xs="24"
              :sm="12"
              :md="8"
              v-for="(dept, index) in departments.slice(0, 3)"
              :key="index"
            >
              <!-- el-card 卡片组件 -->
              <!-- shadow="hover" 鼠标悬停时显示阴影 -->
              <!-- @click="openDialog(dept)" 点击打开详情弹窗 -->
              <el-card
                class="department-card"
                shadow="hover"
                @click="openDialog(dept)"
              >
                <!-- 卡片图标区域 - 使用渐变背景 -->
                <div class="card-icon" :style="{ background: getGradient(index) }">
                  <el-icon><component :is="getIconComponent(index)" /></el-icon>
                </div>
                <!-- 部门名称 -->
                <h4>{{ dept.name }}</h4>
              </el-card>
            </el-col>
          </el-row>

          <!-- 第二行：后 2 个部门（居中显示） -->
          <el-row :gutter="20" justify="center" class="mb-20">
            <el-col
              :xs="24"
              :sm="12"
              :md="8"
              v-for="(dept, index) in departments.slice(3)"
              :key="index + 3"
            >
              <el-card
                class="department-card"
                shadow="hover"
                @click="openDialog(dept)"
              >
                <div class="card-icon" :style="{ background: getGradient(index + 3) }">
                  <el-icon><component :is="getIconComponent(index + 3)" /></el-icon>
                </div>
                <h4>{{ dept.name }}</h4>
              </el-card>
            </el-col>
          </el-row>
        </section>

      </div>
    </main>

    <!-- =====================================================
         部门详情弹窗
         =====================================================
         el-dialog: 弹窗组件
         v-model="dialogVisible" 控制显示/隐藏
         :title="currentDept.name" 动态设置弹窗标题
         width="500px" 弹窗宽度
         center 居中显示
    -->
    <el-dialog
      v-model="dialogVisible"
      :title="currentDept.name"
      width="500px"
      center
    >
      <div class="dialog-content">
        <!-- 部门图标 - 使用与卡片相同的渐变背景 -->
        <div class="dialog-icon" :style="{ background: getGradient(currentIndex) }">
          <el-icon><component :is="getIconComponent(currentIndex)" /></el-icon>
        </div>
        <!-- 部门描述 -->
        <p class="dialog-desc">{{ currentDept.desc }}</p>
      </div>
    </el-dialog>

  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'

// 从 Element Plus 图标库导入图标组件
import {
  Lightning,    // 闪电 - 技术部
  Microphone,   // 麦克风 - 研发部
  Connection,   // 连接 - 竞赛部
  Document,     // 文档 - 秘书部
  Platform      // 平台 - 软件部
} from '@element-plus/icons-vue'

// 部门数据 - 使用 reactive 保持响应式
const departments = reactive([
  {
    name: '技术部',
    icon: 'icon-training',
    desc: '负责协会技术培训、基础电路教学和硬件开发指导。'
  },
  {
    name: '研发部',
    icon: 'icon-promotion',
    desc: '负责协会的研发工作，包括材料采购等。'
  },
  {
    name: '竞赛部',
    icon: 'icon-partnership',
    desc: '负责协会的竞赛活动，包括赛事寻找、参赛组织、赛事评审等。'
  },
  {
    name: '秘书部',
    icon: 'icon-secretary',
    desc: '协会秘书处，负责协会事务的日常管理，公众号运营，经费管理等。'
  },
  {
    name: '软件部',
    icon: 'icon-software',
    desc: '负责协会的软件开发工作，本网站开发、开设软件课程等。'
  }
])

// 弹窗状态
const dialogVisible = ref(false)   // 弹窗是否显示
const currentDept = ref({})        // 当前查看的部门对象
const currentIndex = ref(0)        // 当前部门在数组中的索引

// 打开部门详情弹窗
// 参数：dept - 部门对象
const openDialog = (dept) => {
  currentDept.value = dept
  currentIndex.value = departments.findIndex(d => d.name === dept.name)
  dialogVisible.value = true
}

// 根据索引返回渐变背景色
// 使用主色系列的渐变，不同部门略有差异
const getGradient = (index) => {
  const gradients = [
    'linear-gradient(135deg, var(--el-color-primary), var(--el-color-primary-light-5))',
    'linear-gradient(135deg, var(--el-color-primary-light-5), var(--el-color-primary))',
    'linear-gradient(135deg, var(--el-color-primary-light-3), var(--el-color-primary))',
    'linear-gradient(135deg, var(--el-color-primary-light-5), var(--el-color-primary-light-3))',
    'linear-gradient(135deg, var(--el-color-primary), var(--el-color-primary-light-3))'
  ]
  return gradients[index % gradients.length]
}

// 根据索引返回对应的图标组件
const getIconComponent = (index) => {
  const icons = [Lightning, Microphone, Connection, Document, Platform]
  return icons[index % icons.length]
}
</script>

<style scoped>
/* =====================================================
   部门页面容器
   =====================================================
   使用 Element Plus 的页面背景色变量
*/
.department-page {
  min-height: 100vh;
  background: var(--el-bg-color-page);  /* Element Plus 页面背景色 */
}

/* =====================================================
   页面头部横幅样式
   ===================================================== */
.department-header {
  position: relative;
  height: 300px;
  background-image: url('https://placeholder.pics/svg/1200x400/1A2A6C/FFFFFF/Department-Header');
  background-size: cover;
  background-position: center;
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
  color: #fff;
}

/* 渐变遮罩层 - 半透明主色覆盖 */
.header-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg,
    rgba(26, 42, 108, 0.8),    /* var(--el-color-primary) */
    rgba(58, 123, 213, 0.8)    /* var(--el-color-primary-light-5) */
  );
}

/* 头部内容 - 相对定位在遮罩层上方 */
.header-content {
  position: relative;
  z-index: 2;
}

.header-content h1 {
  font-size: 3rem;
  font-weight: bold;
  margin-bottom: 1rem;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.5);
}

.header-content p {
  font-size: 1.2rem;
  opacity: 0.9;
}

/* =====================================================
   主内容区域
   ===================================================== */
.department-main {
  padding: 3rem 0;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 2rem;
}

/* =====================================================
   部门卡片样式
   =====================================================
   说明：使用 el-card 组件，这里只覆盖必要的样式
*/
.department-card {
  height: 100%;
  padding: 1.5rem;
  border-radius: var(--el-border-radius-small);  /* 使用全局圆角变量 */
  transition: all var(--el-transition-duration); /* Element Plus 过渡时间 */
  text-align: center;
  background: var(--el-bg-color);  /* Element Plus 背景色 */
  cursor: pointer;                 /* 鼠标指针变为手型 */
}

/* 悬停效果 - 向上移动 + 阴影 */
.department-card:hover {
  transform: translateY(-4px);
  box-shadow: var(--el-box-shadow);  /* Element Plus 阴影 */
}

/* 卡片图标 - 圆形渐变背景 */
.card-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;              /* 圆形 */
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 1.5rem;
  color: #fff;                     /* 白色图标 */
  font-size: 1.5rem;
}

/* 部门名称 */
.department-card h4 {
  color: var(--el-color-primary);  /* 使用主色 */
  margin: 1rem 0 0.5rem;
  font-size: 1.3rem;
}

/* =====================================================
   弹窗内容样式
   ===================================================== */
.dialog-icon {
  width: 70px;
  height: 70px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 1.5rem;
  color: #fff;
  font-size: 1.8rem;
}

.dialog-desc {
  color: var(--el-text-color-regular);  /* Element Plus 正文颜色 */
  font-size: 1.1rem;
  line-height: 1.8;
}

/* 底部间距 */
.mb-20 {
  margin-bottom: 20px;
}

/* =====================================================
   响应式适配
   ===================================================== */
@media (max-width: 768px) {
  .header-content h1 {
    font-size: 2.2rem;
  }

  .department-main {
    padding: 2rem 0;
  }
}
</style>
