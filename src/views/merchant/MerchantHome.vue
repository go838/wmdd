<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElCard, ElIcon } from 'element-plus'
import { Utensils, ClipboardList, BarChart3, Settings } from 'lucide-vue-next'
import { useRouter } from 'vue-router'
import { statisticsApi } from '../../api'

const router = useRouter()
const stats = ref({
  totalAmount: 0,
  orderCount: 0,
  completedCount: 0
})

const merchantId = 1

onMounted(async () => {
  await loadStats()
})

const loadStats = async () => {
  try {
    const response = await statisticsApi.getMerchantStatistics(merchantId)
    if (response.code === 200) {
      stats.value = response.data
    }
  } catch (error) {
    console.error('加载统计数据失败')
  }
}

const menuItems = [
  { path: '/merchant/dish', label: '菜品管理', icon: Utensils },
  { path: '/merchant/order', label: '订单管理', icon: ClipboardList },
  { path: '/merchant/statistics', label: '销售统计', icon: BarChart3 }
]
</script>

<template>
  <div class="merchant-home">
    <div class="page-header">
      <h1 class="page-title">商户管理后台</h1>
    </div>

    <div class="stats-grid">
      <ElCard class="stat-card">
        <div class="stat-icon blue">
          <BarChart3 :size="28" />
        </div>
        <div class="stat-info">
          <p class="stat-value">¥{{ stats.totalAmount.toFixed(2) }}</p>
          <p class="stat-label">销售额</p>
        </div>
      </ElCard>
      <ElCard class="stat-card">
        <div class="stat-icon green">
          <ClipboardList :size="28" />
        </div>
        <div class="stat-info">
          <p class="stat-value">{{ stats.orderCount }}</p>
          <p class="stat-label">订单数</p>
        </div>
      </ElCard>
      <ElCard class="stat-card">
        <div class="stat-icon orange">
          <Settings :size="28" />
        </div>
        <div class="stat-info">
          <p class="stat-value">{{ stats.completedCount }}</p>
          <p class="stat-label">完成订单</p>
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
.merchant-home {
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
  grid-template-columns: repeat(3, 1fr);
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
  grid-template-columns: repeat(3, 1fr);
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