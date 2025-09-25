<template>
  <div id="app">
      <router-view></router-view>
      <Footer/>
  </div>
</template>

<script setup>
import { RouterView } from 'vue-router';
import Footer from '@/components/Footer.vue';
</script>

<style>
/* 仅保留最基础的全局样式 */
#app {
  font-family: Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
}
</style>