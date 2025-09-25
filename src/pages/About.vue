<template>
  <div class="about-page">
    <main class="about-main">
      <!-- 协会简介 -->
      <section class="intro-section">
        <div class="container">
          <div class="intro-content">
            <div class="intro-text">
              <h2>协会简介</h2>
              <div class="divider"></div>
              <p>电子科技协会成立于2009年，是电子科技大学成都学院的一个学生组织。我们致力于为热爱电子技术的同学提供一个学习、交流和实践的平台。</p>
              <p>协会以"创新、实践、分享、成长"为宗旨，培养了一批又一批优秀的电子技术人才。</p>
              <div class="stats-grid">
                <div class="stat-item">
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

      <!-- 我们的特色 -->
      <section class="features-section">
        <div class="container">
          <h2>我们的特色</h2>
          <div class="divider"></div>
          <div class="features-grid">
            <div class="feature-card">
              <div class="feature-icon">
                <el-icon><component :is="IconTraining" /></el-icon>
              </div>
              <h3>专业培训</h3>
              <p>定期举办电子技术培训课程，涵盖软件开发、嵌入式开发、PCB制作等领域。</p>
            </div>
            <div class="feature-card">
              <div class="feature-icon">
                <el-icon><component :is="IconCompetition" /></el-icon>
              </div>
              <h3>竞赛指导</h3>
              <p>组织参加各类电子设计竞赛，提供专业指导和技术支持，屡获佳绩。</p>
            </div>
            <div class="feature-card">
              <div class="feature-icon">
                <el-icon><component :is="IconProject" /></el-icon>
              </div>
              <h3>项目实践</h3>
              <p>开展实际项目开发，从创意到实现，全面提升实践能力和工程经验。</p>
            </div>
            <div class="feature-card">
              <div class="feature-icon">
                <el-icon><component :is="IconCommunity" /></el-icon>
              </div>
              <h3>技术社区</h3>
              <p>建立活跃的技术交流社区，分享知识经验，促进会员共同成长。</p>
            </div>
          </div>
        </div>
      </section>

      <!-- 荣誉展示 -->
      <section class="honors-section">
        <div class="container">
          <h2>荣誉展示</h2>
          <div class="divider"></div>
          <div class="honors-grid">
            <div class="honor-item">
              <img src="../assets/images/guangdian.jpeg" alt="获奖证书" class="honor-image">
              <div class="honor-info">
                <h4>全国大学生光电设计竞赛</h4>
                <p>全国一等奖 · 2025</p>
              </div>
            </div>
            <div class="honor-item">
              <img src="../assets/images/diansai.jpeg" alt="获奖证书" class="honor-image">
              <div class="honor-info">
                <h4>全国大学生电子设计竞赛</h4>
                <p>二等奖 · 2025</p>
              </div>
            </div>
            <div class="honor-item">
              <img src="../assets/images/lanqiao.jpg" alt="获奖证书" class="honor-image">
              <div class="honor-info">
                <h4>蓝桥杯</h4>
                <p>二等奖 · 2025</p>
              </div>
            </div>
          </div>
        </div>
      </section>

      <!-- 联系我们 -->
      <section class="contact-section">
        <div class="container">
          <h2>联系我们</h2>
          <div class="divider"></div>
          <div class="contact-content">
            <div class="contact-info">
              <div class="contact-item">
                <el-icon><component :is="IconLocation" /></el-icon>
                <div>
                  <h4>地址</h4>
                  <p>电子科技大学成都学院, 第二实验大楼301</p>
                </div>
              </div>
              <div class="contact-item">
                <el-icon><component :is="IconWechat" /></el-icon>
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
import { 
  VideoCamera as IconTraining,
  Trophy as IconCompetition,
  Management as IconProject,
  Comment as IconCommunity,
  Location as IconLocation,
  ChatLineRound as IconWechat
} from '@element-plus/icons-vue'
</script>

<style scoped>
.about-page {
  min-height: 100vh;
  background: #f8fafc;
}

/* 顶部横幅样式 */
.about-header {
  position: relative;
  height: 400px;
  background-image: url('#'); /* 背景图留作# */
  background-size: cover;
  background-position: center;
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
  color: white;
}


.header-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, rgba(26, 42, 108, 0.8), rgba(58, 123, 213, 0.8));
}

.header-content {
position: relative;
z-index: 2;
}

.header-content h1 {
  font-size: 3.5rem;
  font-weight: bold;
  margin-bottom: 1rem;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.5);
}

.header-content p {
  font-size: 1.2rem;
  opacity: 0.9;
}

/* 主要内容区域 */
.about-main {
  padding: 3rem 0;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 2rem;
}

/* 通用标题样式 */
h2 {
  text-align: center;
  font-size: 2.5rem;
  color: #1a2a6c;
  margin-bottom: 1rem;
}

.divider {
  width: 60px;
  height: 3px;
  background: linear-gradient(135deg, #1a2a6c, #3a7bd5);
  margin: 0 auto 2rem;
}

/* 协会简介样式 */
.intro-section {
  padding: 4rem 0;
  background: white;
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

.intro-text .divider {
  margin: 1rem auto 2rem;
}

.intro-text p {
  font-size: 1.1rem;
  line-height: 1.8;
  color: #666;
  margin-bottom: 1.5rem;
}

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
  color: #3a7bd5;
  margin-bottom: 0.5rem;
}

.stat-label {
  color: #666;
  font-weight: 500;
}

.intro-image {
  text-align: center;
}

.intro-img {
  width: 100%;
  max-width: 400px;
  height: 300px;
  object-fit: cover;
  border-radius: 12px;
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
}

/* 特色部分样式 */
.features-section {
  padding: 4rem 0;
  background: #f1f5f9;
}

.features-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 2rem;
  margin-top: 3rem;
}

.feature-card {
  background: white;
  padding: 2rem;
  border-radius: 12px;
  text-align: center;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.feature-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
}

.feature-icon {
  width: 60px;
  height: 60px;
  background: linear-gradient(135deg, #1a2a6c, #3a7bd5);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 1.5rem;
  color: white;
  font-size: 1.5rem;
}

.feature-card h3 {
  color: #1a2a6c;
  margin-bottom: 1rem;
}

.feature-card p {
  color: #666;
  line-height: 1.6;
}

/* 组织架构样式 */
.structure-section {
  padding: 4rem 0;
  background: white;
}

.structure-image {
  width: 100%;
  max-width: 800px;
  height: 400px;
  object-fit: cover;
  border-radius: 12px;
  margin: 0 auto 3rem;
  display: block;
}

.departments-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 1.5rem;
}

.department-card {
  background: #f8fafc;
  padding: 1.5rem;
  border-radius: 8px;
  border-left: 4px solid #3a7bd5;
}

.department-card h4 {
  color: #1a2a6c;
  margin-bottom: 0.5rem;
}

.department-card p {
  color: #666;
  margin: 0;
}

/* 荣誉展示样式 */
.honors-section {
  padding: 4rem 0;
  background: #f1f5f9;
}

.honors-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 2rem;
  margin-top: 3rem;
}

.honor-item {
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.honor-image {
  width: 100%;
  height: 280px;
  object-fit: cover;
}

.honor-info {
  padding: 1.5rem;
}

.honor-info h4 {
  color: #1a2a6c;
  margin-bottom: 0.5rem;
}

.honor-info p {
  color: #666;
  margin: 0;
}

/* 联系我们样式 */
.contact-section {
  padding: 4rem 0;
  background: white;
}

.contact-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 4rem;
  align-items: center;
}

.contact-item {
  display: flex;
  align-items: center;
  margin-bottom: 2rem;
  gap: 1rem;
}

.contact-item i {
  width: 40px;
  height: 40px;
  background: linear-gradient(135deg, #1a2a6c, #3a7bd5);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
}

.contact-item h4 {
  color: #1a2a6c;
  margin-bottom: 0.25rem;
}

.contact-item p {
  color: #666;
  margin: 0;
}

.contact-qrcode {
  text-align: center;
}

.qrcode-image {
  width: 200px;
  height: 200px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
}

/* 图标样式 */
.feature-icon .el-icon,
.contact-item .el-icon {
  width: 24px;
  height: 24px;
  font-size: 24px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .header-content h1 {
    font-size: 2.5rem;
  }
  
  .intro-content {
    grid-template-columns: 1fr;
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
  
  .features-grid,
  .departments-grid,
  .honors-grid {
    grid-template-columns: 1fr;
  }
}
</style>