import {createApp} from 'vue'
import App from './App.vue'
import router from './router'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
/* Element Plus 暗色模式变量 - 启用后在 <html> 上添加 class="dark" 即可切换暗色 */
import 'element-plus/theme-chalk/dark/css-vars.css'
import './assets/global.css'

/* 页面加载时，从 localStorage 读取暗色模式偏好并应用 */
if (localStorage.getItem('theme') === 'dark') {
  document.documentElement.classList.add('dark')
}

const app = createApp(App)

app.use(ElementPlus)
app.use(router)
app.mount('#app')