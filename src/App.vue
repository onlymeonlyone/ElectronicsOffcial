<!-- =====================================================
     App.vue - 应用根组件
     =====================================================
     说明：整个应用的入口组件

     结构：
     - router-view: 渲染当前路由对应的组件（Layout -> Home/Department/About）
     - Footer: 全局页脚组件，每个页面都会显示
===================================================== -->

<template>
  <div id="app">
    <!-- 路由视图：根据当前 URL 渲染对应的页面组件 -->
    <router-view></router-view>

    <!-- 全局页脚 -->
    <Footer/>
  </div>
</template>

<script setup>
import { RouterView } from 'vue-router';
import Footer from '@/components/Footer.vue';
</script>

<style>
/* =====================================================
   全局基础样式
   =====================================================
   说明：仅保留最基础的全局样式
   其他样式已通过 Element Plus CSS 变量在 global.css 中统一配置
*/
#app {
  font-family: var(--el-font-family);  /* 使用 Element Plus 字体 */
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
}
</style>
