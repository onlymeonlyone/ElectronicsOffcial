<!-- =====================================================
     Footer.vue - 页脚组件
     =====================================================
     说明：使用 Element Plus 的 el-footer 和栅格布局

     使用的 Element Plus 组件：
     - el-footer: 页脚组件
     - el-row / el-col: 栅格布局（响应式排列 Logo、文字、二维码）
===================================================== -->

<template>
  <!-- el-footer: 页脚容器 -->
  <el-footer class="tech-footer">

    <!-- el-row: 栅格行，justify="center" 居中，align="middle" 垂直居中 -->
    <el-row justify="center" align="middle" class="footer-content">

      <!-- Logo 列 -->
      <!-- :xs="24" 手机端占满整行 -->
      <!-- :sm="8" 平板端占 1/3 -->
      <!-- :md="6" 桌面端占 1/4 -->
      <el-col :xs="24" :sm="8" :md="6" class="footer-logo-col">
        <img
          src="../assets/images/logo.jpg"
          alt="协会Logo"
          class="footer-logo"
        >
      </el-col>

      <!-- 文字介绍列 -->
      <el-col :xs="24" :sm="16" :md="12" class="footer-text-col">
        <p class="footer-desc">
          电子科技协会是电子科技大学成都学院的一个学生社团，在多项比赛中成绩斐然。<br>
          创立于2009年，现属于校级学生组织。
        </p>
      </el-col>

      <!-- 二维码列 -->
      <el-col :xs="24" :sm="24" :md="6" class="footer-qrcode-col">
        <div class="follow-us">
          <span>扫码关注微信公众号</span>
          <img
            src="@/assets/images/public.jpg"
            alt="微信公众号二维码"
            class="qrcode"
          >
        </div>
      </el-col>

    </el-row>

    <!-- 版权信息 -->
    <div class="copyright">
      &copy; 2023 电子科技协会 版权所有
    </div>

  </el-footer>
</template>

<script setup lang="ts">
// Footer 组件无需额外逻辑
</script>

<style scoped>
/* =====================================================
   页脚容器样式
   =====================================================
   说明：使用主色渐变背景，白色文字
*/
.tech-footer {
  background: linear-gradient(135deg, var(--el-color-primary), var(--el-color-primary-light-5));
  color: #fff;
  padding: 40px 20px 20px;
  text-align: center;
  height: auto;  /* 覆盖 el-footer 默认的 60px 高度 */
}

/* 内容区域最大宽度 */
.footer-content {
  max-width: 1200px;
  margin: 0 auto;
}

/* Logo 样式 */
.footer-logo {
  height: 50px;
  margin-bottom: 15px;
}

/* 二维码区域 - 弹性列布局，文字在上，二维码在下 */
.follow-us {
  margin-top: 20px;
  display: flex;
  flex-direction: column;   /* 垂直排列 */
  align-items: center;      /* 水平居中 */
}

/* 二维码图片 */
.qrcode {
  width: 100px;
  height: 100px;
  border: 2px solid #fff;
  border-radius: var(--el-border-radius-base);
  margin-top: 10px;
}

/* 版权信息 */
.copyright {
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid rgba(255, 255, 255, 0.2);
}
</style>
