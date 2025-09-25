<template>
    <div class="department-page">
        <header class="department-header">
            <div class="header-overlay"></div>
            <div class="header-content">
                <h1>组织架构</h1>
                <p>持续传承 · 协同合作 · 共同成长</p>
            </div>
        </header>

        <main class="department-main">
        <div class="container">
            <section class="departments-section">
            <h2>部门介绍</h2>
            <div class="divider"></div>

            <el-row :gutter="20" class="mb-20">
                <el-col 
                    :xs="24" 
                    :sm="12" 
                    :md="8" 
                    v-for="(dept, index) in departments.slice(0, 3)" 
                    :key="index"
                >
                <el-card 
                    class="department-card" 
                    :class="{ 'card-hover': isHovered[index] }"
                    @mouseenter="isHovered[index] = true"
                    @mouseleave="isHovered[index] = false"
                    @click="openDialog(dept)"
                    shadow="hover"
                    style="cursor: pointer;"
                >
                    <div class="card-icon" :style="{ background: getGradient(index) }">
                    <el-icon><component :is="getIconComponent(index)" /></el-icon>
                    </div>
                    <h4>{{ dept.name }}</h4>
                </el-card>
                </el-col>
            </el-row>

            <el-row :gutter="20" justify="center" class="mb-20">
                <el-col 
                    :xs="24" 
                    :sm="12" 
                    :md="8" 
                    v-for="(dept, index) in departments.slice(3)" 
                    :key="index + 3" 
                >
                <el-card 
                    class="department-card" 
                    :class="{ 'card-hover': isHovered[index + 3] }"
                    @mouseenter="isHovered[index + 3] = true"
                    @mouseleave="isHovered[index + 3] = false"
                    @click="openDialog(dept)"
                    shadow="hover"
                    style="cursor: pointer;"
                >
                    <div class="card-icon" :style="{ background: getGradient(index + 3) }">
                        <el-icon><component :is="getIconComponent(index + 3)" /></el-icon>
                    </div>
                    <h4>{{ dept.name }}</h4>
                </el-card>
                </el-col>
            </el-row>
            </section>
        </div>
        </main>

        <el-dialog
            v-model="dialogVisible"
            :title="currentDept.name"
            width="500px"
            center
            custom-class="department-dialog"
        >
            <div class="dialog-content">
                <div class="dialog-icon" :style="{ background: getGradient(currentIndex) }">
                    <el-icon><component :is="getIconComponent(currentIndex)" /></el-icon>
                </div>
                <p class="dialog-desc">{{ currentDept.desc }}</p>
            </div>
        </el-dialog>
    </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { 
  Lightning,
  Microphone,
  Connection,
  Document,
  Platform
} from '@element-plus/icons-vue'

const departments = reactive([
{
    name: '技术部',
    icon: 'icon-training',
    desc: '负责协会技术培训、基础电路教学和硬件开发指导。'
},
{
    name: '研发部',
    icon: 'icon-promotion',
    desc:'负责协会的研发工作，包括材料采购等。'
},
{
    name: '竞赛部',
    icon: 'icon-partnership',
    desc: '负责协会的竞赛活动，包括赛事寻找、参赛组织、赛事评审等。'
},
{
    name: '秘书部',
    icon: 'icon-secretary',
    desc: '协会秘书处，负责协会事务的日常管理，公众号运营，经费管理等。'
},
{
    name: '软件部',
    icon: 'icon-software',
    desc: '负责协会的软件开发工作，本网站开发、开设软件课程等。'
}
])

const isHovered = ref([false, false, false, false, false])

const dialogVisible = ref(false)
const currentDept = ref({})
const currentIndex = ref(0)

const openDialog = (dept) => {
    currentDept.value = dept
    currentIndex.value = departments.findIndex(d => d.name === dept.name)
    dialogVisible.value = true
}

const getGradient = (index) => {
    const gradients = [
        'linear-gradient(135deg, #1a2a6c, #3a7bd5)',
        'linear-gradient(135deg, #3a7bd5, #1a2a6c)',
        'linear-gradient(135deg, #2a5298, #1a2a6c)',
        'linear-gradient(135deg, #3a7bd5, #2a5298)',
        'linear-gradient(135deg, #1a2a6c, #2a5298)' 
    ]
    return gradients[index % gradients.length]
}


const getIconComponent = (index) => {
  const icons = [Lightning, Microphone, Connection, Document, Platform]
  return icons[index % icons.length]
}
</script>

<style scoped>
    .department-page {
    min-height: 100vh;
    background: #f8fafc;
    }

    .department-header {
    position: relative;
    height: 300px;
    background-image: url('https://placeholder.pics/svg/1200x400/1A2A6C/FFFFFF/Department-Header');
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
    font-size: 3rem;
    font-weight: bold;
    margin-bottom: 1rem;
    text-shadow: 0 2px 4px rgba(0, 0, 0, 0.5);
    }

    .header-content p {
    font-size: 1.2rem;
    opacity: 0.9;
    }

    /* 主内容区 */
    .department-main {
    padding: 3rem 0;
    }

    .container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 2rem;
    }

    /* 通用标题样式（与 About.vue 一致） */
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

    .department-card {
    height: 100%;
    padding: 1.5rem;
    border-radius: 12px;
    transition: all 0.3s ease;
    text-align: center;
    background: #ffffff;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
    }

    .department-card:hover {
    transform: translateY(-4px);
    box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
    }

    .card-icon {
    width: 60px;
    height: 60px;
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
    margin: 0 auto 1.5rem;
    color: white;
    font-size: 1.5rem;
    }

    .department-card h4 {
    color: #1a2a6c;
    margin: 1rem 0 0.5rem;
    font-size: 1.3rem;
    }

    .department-card p {
    color: #666;
    line-height: 1.6;
    margin: 0;
    }

    :deep(.department-dialog .el-dialog__header) {
        background: linear-gradient(135deg, #1a2a6c, #3a7bd5);
        color: white !important;
        border-radius: 12px 12px 0 0;
        padding: 1.5rem;
        text-align: center;
    }

    :deep(.department-dialog .el-dialog__body) {
        padding: 2rem 1.5rem;
        text-align: center;
    }

    .dialog-icon {
        width: 70px;
        height: 70px;
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        margin: 0 auto 1.5rem;
        color: white;
        font-size: 1.8rem;
    }

    .dialog-desc {
        color: #555;
        font-size: 1.1rem;
        line-height: 1.8;
    }
    .mb-20 {
        margin-bottom: 20px;
    }

    /* 响应式适配 */
    @media (max-width: 768px) {
    .header-content h1 {
        font-size: 2.2rem;
    }

    .department-main {
        padding: 2rem 0;
    }

    h2 {
        font-size: 2rem;
    }

    .structure-image {
        height: 300px;
    }
    }
</style>