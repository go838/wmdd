<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElCard, ElSelect } from 'element-plus'
import { statisticsApi } from '../../api'

const statistics = ref<Record<string, any>>({})
const dishRanking = ref<Record<string, any>[]>([])
const period = ref('month')

const periods = [
  { value: 'day', label: '今日' },
  { value: 'week', label: '本周' },
  { value: 'month', label: '本月' }
]

onMounted(async () => {
  await loadStatistics()
})

const loadStatistics = async () => {
  const merchantId = JSON.parse(localStorage.getItem('user') || '{}').merchantId || 1
  
  try {
    const [statsRes, rankingRes] = await Promise.all([
      statisticsApi.getMerchantStatistics(merchantId, period.value),
      statisticsApi.getDishRanking(merchantId, period.value)
    ])
    
    if (statsRes.code === 200) {
      statistics.value = statsRes.data
    }
    if (rankingRes.code === 200) {
      dishRanking.value = rankingRes.data
    }
  } catch (error) {
    console.error('加载统计数据失败')
  }
}

const handlePeriodChange = () => {
  loadStatistics()
}
</script>

<template>
  <div class="merchant-statistics">
    <div class="header">
      <h2 class="page-title">销售统计</h2>
      <ElSelect v-model="period" @change="handlePeriodChange" style="width: 120px;">
        <option v-for="p in periods" :key="p.value" :value="p.value">
          {{ p.label }}
        </option>
      </ElSelect>
    </div>
    
    <div class="stats-cards">
      <ElCard class="stat-card">
        <div class="stat-icon">💰</div>
        <div class="stat-content">
          <p class="stat-label">销售额</p>
          <p class="stat-value">¥{{ statistics.totalAmount?.toFixed(2) || '0.00' }}</p>
        </div>
      </ElCard>
      
      <ElCard class="stat-card">
        <div class="stat-icon">📦</div>
        <div class="stat-content">
          <p class="stat-label">订单数</p>
          <p class="stat-value">{{ statistics.orderCount || 0 }}</p>
        </div>
      </ElCard>
      
      <ElCard class="stat-card">
        <div class="stat-icon">🍽️</div>
        <div class="stat-content">
          <p class="stat-label">商品销量</p>
          <p class="stat-value">{{ statistics.dishCount || 0 }}</p>
        </div>
      </ElCard>
      
      <ElCard class="stat-card">
        <div class="stat-icon">⭐</div>
        <div class="stat-content">
          <p class="stat-label">客单价</p>
          <p class="stat-value">¥{{ statistics.avgOrderAmount?.toFixed(2) || '0.00' }}</p>
        </div>
      </ElCard>
    </div>

    <div class="ranking-section">
      <h3 class="section-title">菜品销量排行</h3>
      <ElCard class="ranking-card">
        <div v-if="dishRanking.length === 0" class="empty-text">暂无数据</div>
        <div v-else class="ranking-list">
          <div v-for="(item, index) in dishRanking" :key="item.dishId" class="ranking-item">
            <span class="rank">{{ index + 1 }}</span>
            <span class="name">{{ item.dishName }}</span>
            <span class="sales">销量: {{ item.salesCount }}份</span>
            <span class="amount">¥{{ item.totalAmount?.toFixed(2) }}</span>
          </div>
        </div>
      </ElCard>
    </div>
  </div>
</template>

<style scoped>
.merchant-statistics {
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-title {
  font-size: 20px;
  font-weight: bold;
}

.stats-cards {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 16px;
  margin-bottom: 20px;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 20px;
}

.stat-icon {
  font-size: 36px;
  margin-right: 16px;
}

.stat-content {
  flex: 1;
}

.stat-label {
  font-size: 14px;
  color: #666;
  margin-bottom: 4px;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #333;
}

.ranking-section {
  margin-bottom: 20px;
}

.section-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 12px;
}

.ranking-card {
  padding: 16px;
}

.empty-text {
  text-align: center;
  color: #999;
  padding: 20px;
}

.ranking-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.ranking-item {
  display: flex;
  align-items: center;
  padding: 10px;
  background: #f9f9f9;
  border-radius: 4px;
}

.rank {
  width: 24px;
  height: 24px;
  background: #2196f3;
  color: #fff;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: bold;
  margin-right: 12px;
}

.name {
  flex: 1;
  font-size: 14px;
}

.sales {
  margin-right: 16px;
  font-size: 14px;
  color: #666;
}

.amount {
  font-size: 14px;
  font-weight: bold;
  color: #f44336;
}
</style>