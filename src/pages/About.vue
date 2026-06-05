<!-- =====================================================
     About.vue - 关于协会页面
     =====================================================
     说明：展示协会简介、特色、荣誉和联系方式

     使用的 Element Plus 组件：
     - el-card: 卡片组件（用于特色展示、荣誉展示）
     - el-icon: 图标组件
     - el-row / el-col: 栅格布局（预留，当前用 CSS Grid）
===================================================== -->

<template>
  <div class="about-page">
    <main class="about-main">

      <!-- =====================================================
           协会简介区域
           =====================================================
      -->
      <section class="intro-section">
        <div class="container">
          <div class="intro-content">
            <div class="intro-text">
              <h2 class="section-title">协会简介</h2>
              <div class="section-divider"></div>
              <p>电子科技协会成立于2009年，是电子科技大学成都学院的一个学生组织。我们致力于为热爱电子技术的同学提供一个学习、交流和实践的平台。</p>
              <p>协会以"创新、实践、分享、成长"为宗旨，培养了一批又一批优秀的电子技术人才。</p>

              <!-- 数据统计 - 使用 CSS Grid 三列布局 -->
              <div class="stats-grid">
                <div class="stat-item">
                  <!-- 使用主色变量 -->
                  <div class="stat-number">14+</div>
                  <div class="stat-label">年历史</div>
                </div>
                <div class="stat-item">
                  <div class="stat-number">500+</div>
                  <div class="stat-label">会员</div>
                </div>
                <div class="stat-item">
                  <div class="stat-number">100+</div>
                  <div class="stat-label">获奖项目</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>

      <!-- =====================================================
           我们的特色区域
           =====================================================
           说明：使用 el-card 组件展示 4 个特色卡片

           el-card shadow="hover" 鼠标悬停时显示阴影
      -->
      <section class="features-section">
        <div class="container">
          <h2 class="section-title">我们的特色</h2>
          <div class="section-divider"></div>

          <!-- 特色卡片网格 - 2 列布局 -->
          <div class="features-grid">

            <!-- el-card 特色卡片 - 专业培训 -->
            <el-card shadow="hover" class="feature-card">
              <div class="feature-icon">
                <el-icon><component :is="IconTraining" /></el-icon>
              </div>
              <h3>专业培训</h3>
              <p>定期举办电子技术培训课程，涵盖软件开发、嵌入式开发、PCB制作等领域。</p>
            </el-card>

            <!-- el-card 特色卡片 - 竞赛指导 -->
            <el-card shadow="hover" class="feature-card">
              <div class="feature-icon">
                <el-icon><component :is="IconCompetition" /></el-icon>
              </div>
              <h3>竞赛指导</h3>
              <p>组织参加各类电子设计竞赛，提供专业指导和技术支持，屡获佳绩。</p>
            </el-card>

            <!-- el-card 特色卡片 - 项目实践 -->
            <el-card shadow="hover" class="feature-card">
              <div class="feature-icon">
                <el-icon><component :is="IconProject" /></el-icon>
              </div>
              <h3>项目实践</h3>
              <p>开展实际项目开发，从创意到实现，全面提升实践能力和工程经验。</p>
            </el-card>

            <!-- el-card 特色卡片 - 技术社区 -->
            <el-card shadow="hover" class="feature-card">
              <div class="feature-icon">
                <el-icon><component :is="IconCommunity" /></el-icon>
              </div>
              <h3>技术社区</h3>
              <p>建立活跃的技术交流社区，分享知识经验，促进会员共同成长。</p>
            </el-card>

          </div>
        </div>
      </section>

      <!-- =====================================================
           荣誉展示区域
           =====================================================
           说明：使用 el-card 组件展示获奖荣誉
      -->
      <section class="honors-section">
        <div class="container">
          <h2 class="section-title">荣誉展示</h2>
          <div class="section-divider"></div>

          <!-- 荣誉卡片网格 - 响应式布局 -->
          <div class="honors-grid">

            <!-- el-card 荣誉卡片 - 光电设计竞赛 -->
            <el-card shadow="hover" class="honor-item">
              <img src="../assets/images/guangdian.jpeg" alt="获奖证书" class="honor-image">
              <div class="honor-info">
                <h4>全国大学生光电设计竞赛</h4>
                <p>全国一等奖 · 2025</p>
              </div>
            </el-card>

            <!-- el-card 荣誉卡片 - 电子设计竞赛 -->
            <el-card shadow="hover" class="honor-item">
              <img src="../assets/images/diansai.jpeg" alt="获奖证书" class="honor-image">
              <div class="honor-info">
                <h4>全国大学生电子设计竞赛</h4>
                <p>二等奖 · 2025</p>
              </div>
            </el-card>

            <!-- el-card 荣誉卡片 - 蓝桥杯 -->
            <el-card shadow="hover" class="honor-item">
              <img src="../assets/images/lanqiao.jpg" alt="获奖证书" class="honor-image">
              <div class="honor-info">
                <h4>蓝桥杯</h4>
                <p>二等奖 · 2025</p>
              </div>
            </el-card>

          </div>
        </div>
      </section>

      <!-- =====================================================
           联系我们区域
           =====================================================
      -->
      <section class="contact-section">
        <div class="container">
          <h2 class="section-title">联系我们</h2>
          <div class="section-divider"></div>

          <div class="contact-content">
            <div class="contact-info">

              <!-- 地址信息 -->
              <div class="contact-item">
                <div class="contact-icon">
                  <el-icon><component :is="IconLocation" /></el-icon>
                </div>
                <div>
                  <h4>地址</h4>
                  <p>电子科技大学成都学院, 第二实验大楼301</p>
                </div>
              </div>

              <!-- 微信公众号信息 -->
              <div class="contact-item">
                <div class="contact-icon">
                  <el-icon><component :is="IconWechat" /></el-icon>
                </div>
                <div>
                  <h4>微信公众号</h4>
                  <p>科城电子科协</p>
                </div>
              </div>

            </div>
          </div>
        </div>
      </section>

    </main>
  </div>
</template>

<script setup>
// 从 Element Plus 图标库导入图标组件
// 使用 as 语法重命名，避免命名冲突
import {
  VideoCamera as IconTraining,    // 摄像机 - 专业培训
  Trophy as IconCompetition,      // 奖杯 - 竞赛指导
  Management as IconProject,      // 管理 - 项目实践
  Comment as IconCommunity,       // 评论 - 技术社区
  Location as IconLocation,       // 位置 - 地址
  ChatLineRound as IconWechat     // 聊天 - 微信
} from '@element-plus/icons-vue'
</script>

<style scoped>
/* =====================================================
   关于页面容器
   ===================================================== */
.about-page {
  min-height: 100vh;
  background: var(--el-bg-color-page);  /* Element Plus 页面背景色 */
}

/* =====================================================
   主内容区域
   ===================================================== */
.about-main {
  padding: 3rem 0;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 2rem;
}

/* =====================================================
   协会简介区域
   ===================================================== */
.intro-section {
  padding: 4rem 0;
  background: var(--el-bg-color);  /* Element Plus 白色背景 */
}

.intro-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 2rem;
}

.intro-text {
  max-width: 800px;
  text-align: center;
}

.intro-text h2 {
  text-align: center;
}

.intro-text .section-divider {
  margin: 1rem auto 2rem;
}

.intro-text p {
  font-size: 1.1rem;
  line-height: 1.8;
  color: var(--el-text-color-regular);  /* Element Plus 正文颜色 */
  margin-bottom: 1.5rem;
}

/* 数据统计网格 - 3 列布局 */
.stats-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 2rem;
  margin-top: 2rem;
  max-width: 600px;
  width: 100%;
}

.stat-item {
  text-align: center;
}

.stat-number {
  font-size: 2.5rem;
  font-weight: bold;
  color: var(--el-color-primary-light-5);  /* 使用主色浅色5 */
  margin-bottom: 0.5rem;
}

.stat-label {
  color: var(--el-text-color-regular);
  font-weight: 500;
}

/* =====================================================
   特色区域
   ===================================================== */
.features-section {
  padding: 4rem 0;
  background: var(--el-fill-color-light);  /* Element Plus 浅灰背景 */
}

/* 特色卡片网格 - 2 列布局 */
.features-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 2rem;
  margin-top: 3rem;
}

/* el-card 特色卡片样式覆盖 */
.feature-card {
  text-align: center;
  border-radius: var(--el-border-radius-small);  /* 使用全局圆角 */
  transition: transform var(--el-transition-duration), box-shadow var(--el-transition-duration);
}

/* 悬停效果 - 向上移动 */
.feature-card:hover {
  transform: translateY(-4px);
}

/* 特色图标 - 圆形渐变背景 */
.feature-icon {
  width: 60px;
  height: 60px;
  background: linear-gradient(135deg, var(--el-color-primary), var(--el-color-primary-light-5));
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 1.5rem;
  color: #fff;
  font-size: 1.5rem;
}

/* 卡片标题 */
.feature-card h3 {
  color: var(--el-color-primary);
  margin-bottom: 1rem;
}

/* 卡片描述 */
.feature-card p {
  color: var(--el-text-color-regular);
  line-height: 1.6;
}

/* =====================================================
   荣誉展示区域
   ===================================================== */
.honors-section {
  padding: 4rem 0;
  background: var(--el-fill-color-light);
}

/* 荣誉卡片网格 - 响应式布局 */
.honors-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 2rem;
  margin-top: 3rem;
}

/* el-card 荣誉卡片样式覆盖 */
.honor-item {
  border-radius: var(--el-border-radius-small);
  overflow: hidden;  /* 确保图片圆角生效 */
  padding: 0;        /* 移除默认内边距 */
}

/* 覆盖 el-card 的 body 内边距 */
:deep(.honor-item .el-card__body) {
  padding: 0;
}

/* 荣誉图片 */
.honor-image {
  width: 100%;
  height: 280px;
  object-fit: cover;  /* 保持比例填充 */
}

/* 荣誉信息区域 */
.honor-info {
  padding: 1.5rem;
}

.honor-info h4 {
  color: var(--el-color-primary);
  margin-bottom: 0.5rem;
}

.honor-info p {
  color: var(--el-text-color-regular);
  margin: 0;
}

/* =====================================================
   联系我们区域
   ===================================================== */
.contact-section {
  padding: 4rem 0;
  background: var(--el-bg-color);
}

.contact-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 4rem;
  align-items: center;
}

/* 联系项 - 图标 + 文字水平排列 */
.contact-item {
  display: flex;
  align-items: center;
  margin-bottom: 2rem;
  gap: 1rem;
}

/* 联系图标 - 圆形渐变背景 */
.contact-icon {
  width: 40px;
  height: 40px;
  background: linear-gradient(135deg, var(--el-color-primary), var(--el-color-primary-light-5));
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  flex-shrink: 0;  /* 防止被压缩 */
}

.contact-item h4 {
  color: var(--el-color-primary);
  margin-bottom: 0.25rem;
}

.contact-item p {
  color: var(--el-text-color-regular);
  margin: 0;
}

/* 图标大小 */
.feature-icon .el-icon,
.contact-icon .el-icon {
  width: 24px;
  height: 24px;
  font-size: 24px;
}

/* =====================================================
   响应式适配
   ===================================================== */
@media (max-width: 768px) {
  .intro-content {
    gap: 2rem;
  }

  .stats-grid {
    grid-template-columns: repeat(3, 1fr);
    gap: 1rem;
  }

  .contact-content {
    grid-template-columns: 1fr;
    gap: 2rem;
  }

  /* 平板端特色卡片改为单列 */
  .features-grid,
  .honors-grid {
    grid-template-columns: 1fr;
  }
}
</style>
