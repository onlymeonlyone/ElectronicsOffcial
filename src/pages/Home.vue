<!-- =====================================================
     Home.vue - 首页组件
     =====================================================
     说明：首页包含轮播图和视频展示

     使用的 Element Plus 组件：
     - el-carousel: 轮播图组件
     - el-carousel-item: 轮播图项
     - el-row / el-col: 栅格布局（响应式网格）
     - el-card: 卡片组件
     - el-dialog: 弹窗组件
     - el-button: 按钮组件
===================================================== -->

<template>
  <div class="home-page">

    <!-- 主内容区 -->
    <main class="main-content">

      <!-- =====================================================
           轮播图区域
           =====================================================
           el-carousel: 轮播图组件
           :interval="5000" 每 5 秒自动切换
           arrow="always" 始终显示左右箭头
           height="400px" 轮播图高度
      -->
      <section class="banner-section">
        <el-carousel :interval="5000" arrow="always" height="400px">
          <el-carousel-item v-for="(item, index) in items" :key="index">
            <img
              :src="item.url"
              class="banner-image"
              :alt="item.alt"
            >
          </el-carousel-item>
        </el-carousel>
      </section>

      <!-- =====================================================
           精品推荐区域
           =====================================================
           使用 el-row 和 el-col 实现响应式网格布局

           el-row :gutter="20" 列之间的间距为 20px
           el-col :xs="12" :sm="8" :md="6" 响应式列宽：
             - xs（手机）: 占 12/24 = 50%
             - sm（平板）: 占 8/24 = 33%
             - md（桌面）: 占 6/24 = 25%

           el-card :body-style="{ padding: '0px' }" 自定义卡片 body 内边距
           shadow="hover" 鼠标悬停时显示阴影
      -->
      <section class="featured-section">
        <h2 class="section-title">精品推荐</h2>

        <!-- el-row 栅格布局 -->
        <el-row :gutter="20">
          <el-col :xs="12" :sm="8" :md="6" v-for="(videoSrc, index) in videos" :key="index">

            <!-- el-card 卡片组件 -->
            <el-card :body-style="{ padding: '0px' }" class="video-card" shadow="hover">

              <!-- 视频播放器 -->
              <video controls class="video-thumbnail" :poster="videofs[index]">
                <source :src="videoSrc" type="video/mp4">
              </video>

              <!-- 卡片内容 -->
              <div style="padding: 14px;">
                <span>优秀作品 {{ index + 1 }}</span>
                <div class="card-footer">
                  <!-- el-button text 表示文字按钮（无边框） -->
                  <el-button type="primary" link @click="openVideoDialog(videoSrc, videofs[index])">
                    查看详情
                  </el-button>
                </div>
              </div>
            </el-card>

          </el-col>
        </el-row>
      </section>

      <!-- =====================================================
           视频放大弹窗
           =====================================================
           el-dialog: 弹窗组件
           v-model="dialogVisible" 控制显示/隐藏
           width="80%" 弹窗宽度为屏幕的 80%
           :show-close="true" 显示关闭按钮
           :close-on-click-modal="true" 点击遮罩层关闭
           :destroy-on-close="true" 关闭时销毁内容（停止视频播放）
           @closed="currentVideo = null" 关闭后清空当前视频
      -->
      <el-dialog
        v-model="dialogVisible"
        width="80%"
        :show-close="true"
        :close-on-click-modal="true"
        :destroy-on-close="true"
        custom-class="video-dialog"
        @closed="currentVideo = null"
      >
        <!-- 自定义弹窗头部标题 -->
        <template #header>
          <h3 style="margin: 0; color: #fff;">作品详情</h3>
        </template>

        <!-- 弹窗内容 - 视频播放器 -->
        <div class="dialog-video-container">
          <video
            v-if="currentVideo"
            controls
            autoplay
            class="dialog-video"
            :poster="currentPoster"
          >
            <source :src="currentVideo" type="video/mp4">
            您的浏览器不支持视频播放。
          </video>
        </div>
      </el-dialog>

    </main>
  </div>
</template>

<script setup>
import { ref } from 'vue'

// 导入轮播图图片
import banner1 from '@/assets/images/banner1.jpeg'
import banner2 from '@/assets/images/banner2.jpeg'
import banner3 from '@/assets/images/banner3.jpeg'
import banner4 from '@/assets/images/banner4.jpeg'

// 导入优秀作品封面和视频
import videof1 from '@/assets/images/video1.png'
import video1 from '@/assets/videos/video1.mp4'

// 轮播图数据
const items = ref([
  { url: banner1, alt: '轮播图 1' },
  { url: banner2, alt: '轮播图 2' },
  { url: banner3, alt: '轮播图 3' },
  { url: banner4, alt: '轮播图 4' },
])

// 视频封面和视频数据
const videofs = ref([videof1])
const videos = ref([video1])

// 弹窗状态
const dialogVisible = ref(false)   // 弹窗是否显示
const currentVideo = ref(null)     // 当前播放的视频 URL
const currentPoster = ref(null)    // 当前视频的封面 URL

// 打开视频弹窗
// 参数：src - 视频 URL, poster - 封面 URL
const openVideoDialog = (src, poster) => {
  currentVideo.value = src
  currentPoster.value = poster
  dialogVisible.value = true
}
</script>

<style scoped>
/* =====================================================
   首页容器样式
   ===================================================== */
.home-page {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
}

/* =====================================================
   主内容区域样式
   ===================================================== */
.main-content {
  flex: 1;                   /* 占据剩余空间 */
  padding: 20px;
  max-width: 1200px;         /* 最大宽度 1200px */
  margin: 0 auto;            /* 居中显示 */
  width: 100%;
  margin-top: 20px;
}

/* =====================================================
   轮播图样式
   ===================================================== */
.banner-section {
  margin: 20px 0;
}

.banner-image {
  width: 100%;
  height: 100%;
  object-fit: cover;         /* 保持比例填充，可能裁剪 */
}

/* =====================================================
   精品推荐区域样式
   ===================================================== */
.featured-section {
  background-color: var(--el-bg-color);  /* Element Plus 背景色变量 */
  padding: 30px;
  border-radius: var(--el-border-radius-base);  /* 使用全局圆角变量 */
  box-shadow: var(--el-box-shadow-light);       /* Element Plus 阴影 */
  margin-bottom: 30px;
}

.featured-section h2 {
  color: var(--el-color-primary);               /* 使用主色 */
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 2px solid var(--el-color-primary-light-5);  /* 底部边框 */
}

/* 视频缩略图样式 */
.video-thumbnail {
  width: 100%;
  height: auto;
  display: block;
}

/* =====================================================
   视频弹窗样式
   =====================================================
   使用 :deep() 穿透 scoped 样式，自定义 el-dialog 的内部样式
*/
:deep(.video-dialog .el-dialog__body) {
  padding: 0;
  display: flex;
  justify-content: center;
  align-items: center;
}

.dialog-video-container {
  width: 100%;
  display: flex;
  justify-content: center;
  padding: 20px;
}

.dialog-video {
  width: 100%;
  max-width: 800px;
  height: auto;
  border-radius: var(--el-border-radius-base);  /* 使用全局圆角 */
  background: #000;
}

/* =====================================================
   响应式适配
   ===================================================== */
@media (max-width: 768px) {
  .video-grid {
    grid-template-columns: 1fr;
  }
}
</style>
