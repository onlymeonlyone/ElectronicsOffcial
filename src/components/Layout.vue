<template>
  <header class="top-banner">
    <div class="banner-overlay"></div>
    <img src="../assets/images/background.jpg" class="backgroundimg" alt="主背景图">
    <h1 class="association-title">电子科技协会<br>Electronic Technology Association</h1>
  </header>
  <TechNavbar />
  <main id="main-content">
    <router-view></router-view>
  </main>
</template>

<script setup>
import TechNavbar from './TechNavbar.vue';
</script>

<style scoped>
#main-content {
  width: 100%;
  height: fit-content;
  padding: 20px;
}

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
</style>