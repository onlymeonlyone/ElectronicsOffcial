<template>
  <div class="home-page">
    <!-- 主内容区 -->
    <main class="main-content">
      <!-- 轮播图区域 -->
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

      <!-- 精品推荐 -->
      <section class="featured-section">
        <h2>精品推荐</h2>
        <el-row :gutter="20">
          <el-col :xs="12" :sm="8" :md="6" v-for="(videoSrc, index) in videos" :key="index">
            <el-card :body-style="{ padding: '0px' }" class="video-card">
              <!-- 视频播放器 -->
              <video controls class="video-thumbnail" :poster="videofs[index]">
                <source :src="videoSrc" type="video/mp4">
              </video>

              <!-- 卡片内容 -->
              <div style="padding: 14px;">
                <span>优秀作品 {{ index + 1 }}</span>
                <div class="card-footer">
                  <el-button text class="button" 
                  @click="openVideoDialog(videoSrc, videofs[index])"
                  >
                    查看详情
                  </el-button>
                </div>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </section>

      <!-- 视频放大弹窗 -->
      <el-dialog
        v-model="dialogVisible"
        width="80%"
        :show-close="true"
        :close-on-click-modal="true"
        :destroy-on-close="true"
        custom-class="video-dialog"
        @closed="currentVideo = null"
      >
        <template #header>
          <h3>作品详情</h3>
        </template>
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

  // 轮播图图片
  import banner1 from '@/assets/images/banner1.jpeg'
  import banner2 from '@/assets/images/banner2.jpeg'
  import banner3 from '@/assets/images/banner3.jpeg'
  import banner4 from '@/assets/images/banner4.jpeg'

  // 优秀作品封面
  import videof1 from '@/assets/images/video1.png'
  // 优秀作品视频
  import video1 from '@/assets/videos/video1.mp4'

  const items = ref([
    { url: banner1, alt: '轮播图1' },
    { url: banner2, alt: '轮播图2' },
    { url: banner3, alt: '轮播图3' },
    { url: banner4, alt: '轮播图4' },
  ])

  const videofs = ref([videof1])

  const videos = ref([video1])

  // 弹窗相关状态
  const dialogVisible = ref(false)
  const currentVideo = ref(null)
  const currentPoster = ref(null)

  //打开视频弹窗
  const openVideoDialog = (src, poster) => {
    currentVideo.value = src
    currentPoster.value = poster
    dialogVisible.value = true
  }
</script>

<style scoped>
.top-banner {
  position: relative;
  height: 300px;
  background: #2c3e50; /* 备用背景色 */
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
  color: white;
  overflow: hidden;
  margin: 0 -20px; 
  border-radius: 8px;
}

.banner-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 1;
}

.backgroundimg {
  object-position: center 25%;
  position: absolute;
  width: 100%;
  height: 100%;
  object-fit: cover; 
  filter: brightness(1.0); 
}

.association-title {
  position: relative;
  z-index: 2;
  font-size: 2.2rem;
  font-weight: bold;
  text-shadow: 0 2px 8px rgba(0, 0, 0, 0.7);
  line-height: 1.4;
  padding: 0 20px;
  max-width: 90%;
}

.association-title br {
  display: block;
  content: "";
  margin: 0.5rem 0;
}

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
  border-radius: 8px;
  background: #000;
}

@media (max-width: 768px) {
  .association-title {
      font-size: 1.8rem;
  }
  
  .top-banner {
      height: 250px;
  }
}

@media (max-width: 480px) {
  .association-title {
      font-size: 1.5rem;
  }
  
  .top-banner {
      height: 200px;
  }
}

.code-container {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  margin-top: 30px;
  border-left: 4px solid #3498db;
}

.code-container h3 {
  color: #2c3e50;
  margin-bottom: 15px;
}

pre {
  background: #2d3748;
  color: #e2e8f0;
  padding: 15px;
  border-radius: 6px;
  overflow-x: auto;
  font-family: 'Fira Code', monospace;
  font-size: 0.9rem;
}

.explanation {
  background: #f8f9fa;
  padding: 20px;
  border-radius: 8px;
  margin-top: 30px;
}

.explanation h3 {
  color: #2c3e50;
  margin-bottom: 15px;
}

.home-page {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
}

.main-content {
  flex: 1;
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
  width: 100%;
  margin-top: 20px;
}

/* 轮播图样式 */
.banner-section {
  margin: 20px 0;
}

.banner-container {
  width: 100%;
  height: 400px;
  background-color: #f0f0f0;
  /* 临时背景色 */
  display: flex;
  justify-content: center;
  align-items: center;
  border-radius: 8px;
  overflow: hidden;
}

.banner-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

/* 关于协会样式 */
.about-section {
  background-color: white;
  padding: 30px;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  margin: 30px 0;
}

.about-section h2 {
  color: #1a2a6c;
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 2px solid #3a7bd5;
}

.about-links {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  margin-bottom: 20px;
}

.about-link {
  background-color: #f0f4ff;
  color: #3a7bd5;
  padding: 8px 15px;
  border-radius: 20px;
  text-decoration: none;
}

.detail-btn {
  display: inline-block;
  background-color: #1a2a6c;
  color: white;
  padding: 10px 20px;
  border-radius: 4px;
  text-decoration: none;
}

/* 精品推荐样式 */
.featured-section {
  background-color: white;
  padding: 30px;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  margin-bottom: 30px;
}

.featured-section h2 {
  color: #1a2a6c;
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 2px solid #3a7bd5;
}

.video-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 20px;
}

.video-item {
  background-color: #f5f5f5;
  border-radius: 8px;
  overflow: hidden;
}

.video-thumbnail {
  width: 100%;
  height: auto;
  display: block;
}

@media (max-width: 768px) {
  .video-grid {
    grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  }

  .about-links {
    justify-content: center;
  }
}
</style>