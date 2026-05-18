<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElCard } from 'element-plus'
import { statisticsApi } from '../../api'

const statistics = ref<Record<string, any>>({})
const merchantRanking = ref<Record<string, any>[]>([])
const userActivity = ref<Record<string, any>>({})

onMounted(async () => {
  await loadStatistics()
})

const loadStatistics = async () => {
  try {
    const [statsRes, rankingRes, activityRes] = await Promise.all([
      statisticsApi.getPlatformStatistics(),
      statisticsApi.getMerchantRanking(),
      statisticsApi.getUserActivity()
    ])
    
    if (statsRes.code === 200) {
      statistics.value = statsRes.data
    }
    if (rankingRes.code === 200) {
      merchantRanking.value = rankingRes.data
    }
    if (activityRes.code === 200) {
      userActivity.value = activityRes.data
    }
  } catch (error) {
    console.error('加载统计数据失败')
  }
}
</script>

<template>
  <div class="admin-statistics">
    <h2 class="page-title">平台统计</h2>
    
    <div class="stats-cards">
      <ElCard class="stat-card">
        <div class="stat-icon">💰</div>
        <div class="stat-content">
          <p class="stat-label">订单总额</p>
          <p class="stat-value">¥{{ statistics.totalAmount?.toFixed(2) || '0.00' }}</p>
        </div>
      </ElCard>
      
      <ElCard class="stat-card">
        <div class="stat-icon">📦</div>
        <div class="stat-content">
          <p class="stat-label">订单数量</p>
          <p class="stat-value">{{ statistics.orderCount || 0 }}</p>
        </div>
      </ElCard>
      
      <ElCard class="stat-card">
        <div class="stat-icon">🏪</div>
        <div class="stat-content">
          <p class="stat-label">商户数量</p>
          <p class="stat-value">{{ statistics.merchantCount || 0 }}</p>
        </div>
      </ElCard>
      
      <ElCard class="stat-card">
        <div class="stat-icon">👥</div>
        <div class="stat-content">
          <p class="stat-label">用户数量</p>
          <p class="stat-value">{{ statistics.userCount || 0 }}</p>
        </div>
      </ElCard>
    </div>

    <div class="ranking-section">
      <h3 class="section-title">商户销量排行</h3>
      <ElCard class="ranking-card">
        <div v-if="merchantRanking.length === 0" class="empty-text">暂无数据</div>
        <div v-else class="ranking-list">
          <div v-for="(item, index) in merchantRanking" :key="item.merchantId" class="ranking-item">
            <span class="rank">{{ index + 1 }}</span>
            <span class="name">{{ item.merchantName }}</span>
            <span class="sales">销量: {{ item.orderCount }}单</span>
            <span class="amount">¥{{ item.totalAmount?.toFixed(2) }}</span>
          </div>
        </div>
      </ElCard>
    </div>

    <div class="activity-section">
      <h3 class="section-title">用户活跃度</h3>
      <ElCard class="activity-card">
        <div class="activity-item">
          <span class="label">活跃用户数：</span>
          <span class="value">{{ userActivity.activeUserCount || 0 }}</span>
        </div>
        <div class="activity-item">
          <span class="label">新增用户数：</span>
          <span class="value">{{ userActivity.newUserCount || 0 }}</span>
        </div>
        <div class="activity-item">
          <span class="label">订单转化率：</span>
          <span class="value">{{ userActivity.conversionRate || 0 }}%</span>
        </div>
      </ElCard>
    </div>
  </div>
</template>

<style scoped>
.admin-statistics {
  padding: 20px;
}

.page-title {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 20px;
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

.ranking-section, .activity-section {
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

.activity-card {
  padding: 16px;
}

.activity-item {
  display: flex;
  justify-content: space-between;
  padding: 8px 0;
  border-bottom: 1px solid #eee;
}

.activity-item:last-child {
  border-bottom: none;
}

.activity-item .label {
  font-size: 14px;
  color: #666;
}

.activity-item .value {
  font-size: 14px;
  font-weight: bold;
}
</style>