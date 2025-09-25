<template>
  <nav class="tech-navbar">
    <div class="container">
      <div class="logo">
        <img src="..\assets\images\logo.jpg" alt="电子科技协会Logo">
        <span>电子科技协会</span>
      </div>
      
      <div class="nav-links">
        <router-link to="/home" class="nav-item">
          <i class="icon-home"></i> 首页
        </router-link>

        <router-link to="/departments" class="nav-item">
          <i class="icon-department"></i> 部门
        </router-link>

        <router-link to="/about" class="nav-item">
          <i class="icon-about"></i> 关于
        </router-link>
      </div>
    </div>
  </nav>
</template>

<script setup>
</script>

<style scoped>
.tech-navbar {
  background: linear-gradient(135deg, #1a2a6c, #3a7bd5);
  color: white;
  padding: 0.8rem 20px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 1000;
  border-radius: 0 0 12px 12px;
  margin: 0 20px;
}

.container {
  display: flex;
  justify-content: space-between;
  align-items: center;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.nav-item:hover {
  background-color: rgba(255, 255, 255, 0.15);
  transform: translateY(-2px);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.nav-item.active {
  background-color: rgba(255, 255, 255, 0.2);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  font-weight: bold;
}

.logo {
  display: flex;
  align-items: center;
  font-size: 1.2rem;
  font-weight: bold;
}

.logo img {
  height: 40px;
  margin-right: 10px;
  border-radius: 50%;
}

.nav-links {
  display: flex;
  gap: 2rem;
}

.nav-item {
  color: white;
  text-decoration: none;
  font-size: 1rem;
  display: flex;
  align-items: center;
  transition: all 0.3s ease;
  padding: 0.5rem 1rem;
  border-radius: 4px;
}

[class^="icon-"] {
  margin-right: 5px;
  font-style: normal;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .tech-navbar {
    margin: 0;
    border-radius: 0;
    padding: 0.8rem 10px;
  }
  
  .nav-links {
    gap: 1rem;
  }
}
</style>