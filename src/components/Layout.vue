<!-- =====================================================
     Layout.vue - 页面布局组件
     =====================================================
     说明：使用 Element Plus 的 el-container 布局组件替代手写 div 布局

     el-container: 外层容器，设置 direction="vertical" 表示垂直排列
     el-header: 顶部区域（放置横幅）
     el-main: 主内容区域（放置 router-view）

     优势：
     1. 语义化标签，代码可读性更强
     2. Element Plus 已处理好了间距和对齐
     3. 响应式适配更好
===================================================== -->

<template>
  <!-- el-container direction="vertical" 表示垂直布局（上下排列） -->
  <el-container direction="vertical">

    <!-- 顶部横幅区域 - 使用 el-header 固定高度 300px -->
    <el-header class="top-banner" height="300px">
      <!-- 背景图片 - 绝对定位铺满 -->
      <img src="../assets/images/background.jpg" class="banner-bg" alt="主背景图">
      <!-- 遮罩层 - 半透明黑色让文字更清晰 -->
      <div class="banner-overlay"></div>
      <!-- 标题文字 - 相对定位在最上层 -->
      <h1 class="banner-title">电子科技协会<br>Electronic Technology Association</h1>
    </el-header>

    <!-- 导航栏组件 -->
    <TechNavbar />

    <!-- 主内容区域 - 使用 el-main 替代手写 div -->
    <el-main class="main-area">
      <router-view></router-view>
    </el-main>

  </el-container>
</template>

<script setup>
import TechNavbar from './TechNavbar.vue';
</script>

<style scoped>
/* =====================================================
   顶部横幅样式
   ===================================================== */
.top-banner {
  position: relative;        /* 相对定位，作为子元素绝对定位的参考 */
  display: flex;             /* 弹性布局 */
  align-items: center;       /* 垂直居中 */
  justify-content: center;   /* 水平居中 */
  text-align: center;
  color: #fff;               /* 文字颜色白色 */
  overflow: hidden;          /* 隐藏溢出内容 */
  padding: 0;                /* 移除 el-header 默认内边距 */
}

/* 背景图片 - 绝对定位铺满整个 header */
.banner-bg {
  position: absolute;
  width: 100%;
  height: 100%;
  object-fit: cover;         /* 保持比例填充，可能裁剪 */
  object-position: center 25%;  /* 调整图片显示位置 */
}

/* 遮罩层 - 半透明黑色叠加在图片上 */
.banner-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 1;                /* 在图片上方，文字下方 */
}

/* 标题文字 - 相对定位在最上层 */
.banner-title {
  position: relative;
  z-index: 2;                /* 在遮罩层上方 */
  font-size: 2.2rem;
  font-weight: bold;
  text-shadow: 0 2px 8px rgba(0, 0, 0, 0.7);  /* 文字阴影增强可读性 */
  line-height: 1.4;
  padding: 0 20px;
  max-width: 90%;
}

/* 换行符样式 - 增加行间距 */
.banner-title br {
  display: block;
  content: "";
  margin: 0.5rem 0;
}

/* =====================================================
   主内容区域样式
   ===================================================== */
.main-area {
  padding: 20px;             /* el-main 默认有内边距，这里可以调整 */
  width: 100%;
}

/* =====================================================
   响应式适配 - 平板设备
   ===================================================== */
@media (max-width: 768px) {
  .banner-title {
    font-size: 1.8rem;       /* 缩小标题字体 */
  }

  .top-banner {
    height: 250px;           /* 降低 banner 高度 */
  }
}

/* =====================================================
   响应式适配 - 手机设备
   ===================================================== */
@media (max-width: 480px) {
  .banner-title {
    font-size: 1.5rem;       /* 进一步缩小字体 */
  }

  .top-banner {
    height: 200px;           /* 进一步降低高度 */
  }
}
</style>
