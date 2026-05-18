<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElCard, ElIcon } from 'element-plus'
import { Store, Users, ClipboardList, BarChart3 } from 'lucide-vue-next'
import { useRouter } from 'vue-router'
import { merchantApi, statisticsApi } from '../../api'

const router = useRouter()
const stats = ref({
  totalAmount: 0,
  orderCount: 0,
  merchantCount: 0,
  userCount: 0
})

onMounted(async () => {
  await loadStats()
})

const loadStats = async () => {
  try {
    const response = await statisticsApi.getPlatformStatistics()
    if (response.code === 200) {
      stats.value = response.data
    }
  } catch (error) {
    console.error('加载统计数据失败')
  }
}

const menuItems = [
  { path: '/admin/merchant', label: '商户管理', icon: Store },
  { path: '/admin/merchant/audit', label: '商户审核', icon: ClipboardList },
  { path: '/admin/complaint', label: '投诉处理', icon: ClipboardList },
  { path: '/admin/deliveryman', label: '配送员管理', icon: Users },
  { path: '/admin/statistics', label: '数据统计', icon: BarChart3 }
]
</script>

<template>
  <div class="admin-home">
    <div class="page-header">
      <h1 class="page-title">平台管理后台</h1>
    </div>

    <div class="stats-grid">
      <ElCard class="stat-card">
        <div class="stat-icon blue">
          <BarChart3 :size="28" />
        </div>
        <div class="stat-info">
          <p class="stat-value">¥{{ stats.totalAmount.toFixed(2) }}</p>
          <p class="stat-label">订单总额</p>
        </div>
      </ElCard>
      <ElCard class="stat-card">
        <div class="stat-icon green">
          <ClipboardList :size="28" />
        </div>
        <div class="stat-info">
          <p class="stat-value">{{ stats.orderCount }}</p>
          <p class="stat-label">订单数量</p>
        </div>
      </ElCard>
      <ElCard class="stat-card">
        <div class="stat-icon orange">
          <Store :size="28" />
        </div>
        <div class="stat-info">
          <p class="stat-value">{{ stats.merchantCount }}</p>
          <p class="stat-label">商户数量</p>
        </div>
      </ElCard>
      <ElCard class="stat-card">
        <div class="stat-icon purple">
          <Users :size="28" />
        </div>
        <div class="stat-info">
          <p class="stat-value">{{ stats.userCount }}</p>
          <p class="stat-label">用户数量</p>
        </div>
      </ElCard>
    </div>

    <div class="menu-grid">
      <ElCard 
        v-for="item in menuItems" 
        :key="item.path" 
        class="menu-card"
        @click="router.push(item.path)"
      >
        <div class="menu-icon-wrap">
          <ElIcon :component="item.icon" :size="32" />
        </div>
        <span class="menu-label">{{ item.label }}</span>
      </ElCard>
    </div>
  </div>
</template>

<style scoped>
.admin-home {
  padding: 20px;
}

.page-header {
  margin-bottom: 24px;
}

.page-title {
  font-size: 24px;
  font-weight: bold;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
  margin-bottom: 24px;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 16px;
}

.stat-icon {
  width: 56px;
  height: 56px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 16px;
}

.stat-icon.blue { background: #e3f2fd; color: #2196f3; }
.stat-icon.green { background: #e8f5e9; color: #4caf50; }
.stat-icon.orange { background: #fff3e0; color: #ff9800; }
.stat-icon.purple { background: #f3e5f5; color: #9c27b0; }

.stat-value {
  font-size: 24px;
  font-weight: bold;
  margin: 0;
}

.stat-label {
  font-size: 14px;
  color: #666;
  margin: 4px 0 0 0;
}

.menu-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
}

.menu-card {
  text-align: center;
  padding: 24px;
  cursor: pointer;
}

.menu-card:hover {
  background: #f9f9f9;
}

.menu-icon-wrap {
  width: 64px;
  height: 64px;
  border-radius: 50%;
  background: #f0f0f0;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 12px;
  color: #666;
}

.menu-label {
  font-size: 16px;
  font-weight: 500;
}
</style>