<template>
    <div class="">
    <!-- 页脚 -->
    <footer class="tech-footer">
        <el-row justify="center" align="middle" class="footer-content">
          <!-- Logo -->
          <el-col :xs="24" :sm="8" :md="6" class="footer-logo-col">
            <img 
              src="../assets/images/logo.jpg" 
              alt="协会Logo" 
              class="footer-logo"
            >
          </el-col>

          <!-- 文字介绍 -->
          <el-col :xs="24" :sm="16" :md="12" class="footer-text-col">
            <p class="footer-desc">
              电子科技协会是电子科技大学成都学院的一个学生社团，在多项比赛中成绩斐然。<br>
              创立于2009年，现属于校级学生组织。
            </p>
          </el-col>

          <!-- 二维码 -->
          <el-col :xs="24" :sm="24" :md="6" class="footer-qrcode-col" style="text-align: center;">
            <div class="follow-us">
              <span>扫码关注微信公众号</span><br>
              <img 
                src="@/assets/images/public.jpg" 
                alt="微信公众号二维码" 
                class="qrcode"
              >
            </div>
          </el-col>
        </el-row>

        <!-- 版权 -->
        <div class="copyright">
          &copy; 2023 电子科技协会 版权所有
        </div>
      </footer>
    </div>
</template>

<script setup lang="ts">
</script>

<style scoped>
/* 页脚样式 */
.tech-footer {
  background: linear-gradient(135deg, #1a2a6c, #3a7bd5);
  color: white;
  padding: 40px 20px 20px;
  text-align: center;
}

.footer-content {
  max-width: 1200px;
  margin: 0 auto;
}

.footer-logo {
  height: 50px;
  margin-bottom: 15px;
}

.follow-us {
  margin-top: 20px;
}

.qrcode {
  width: 100px;
  height: 100px;
  border: 2px solid white;
  border-radius: 8px;
  margin-top: 10px;
}

.copyright {
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid rgba(255, 255, 255, 0.2);
}
</style>