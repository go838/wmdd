<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElButton, ElCard, ElMessage } from 'element-plus'
import { Package, MapPin, Settings, LogOut, ChevronRight, User } from 'lucide-vue-next'
import { useRouter } from 'vue-router'
import { userApi, merchantApi } from '../api'
import type { User as UserType } from '../types'

const router = useRouter()
const user = ref<UserType | null>(null)

onMounted(async () => {
  await loadUser()
})

const loadUser = async () => {
  try {
    const response = await userApi.getMe()
    if (response.code === 200) {
      user.value = response.data
    }
  } catch (error) {
    console.error('加载用户信息失败')
  }
}

const handleLogout = () => {
  localStorage.removeItem('token')
  localStorage.removeItem('user')
  ElMessage.success('已退出登录')
  router.push('/login')
}

const handleMerchantApply = async () => {
  const merchantData = {
    name: '测试商户',
    businessLicense: 'LS2024003',
    contactName: '测试联系人',
    contactPhone: '13800138005',
    address: '测试地址',
    description: '测试商户描述',
    deliveryFee: 5.00
  }
  
  try {
    const response = await merchantApi.apply(merchantData)
    if (response.code === 200) {
      ElMessage.success('申请提交成功，等待审核')
    }
  } catch (error) {
    ElMessage.error('申请失败')
  }
}
</script>

<template>
  <div class="user-center">
    <div v-if="user" class="user-info">
      <ElCard class="user-card">
        <div class="avatar-wrap">
          <div class="avatar">
            <User :size="40" />
          </div>
          <div class="user-detail">
            <h2>{{ user.nickname }}</h2>
            <p>{{ user.phone }}</p>
          </div>
        </div>
      </ElCard>
    </div>

    <div class="menu-list">
      <ElCard class="menu-card" @click="router.push('/order/list')">
        <div class="menu-item">
          <div class="menu-icon order">
            <Package :size="24" />
          </div>
          <span class="menu-text">我的订单</span>
          <ChevronRight :size="20" class="menu-arrow" />
        </div>
      </ElCard>

      <ElCard class="menu-card" @click="router.push('/user/address')">
        <div class="menu-item">
          <div class="menu-icon address">
            <MapPin :size="24" />
          </div>
          <span class="menu-text">收货地址</span>
          <ChevronRight :size="20" class="menu-arrow" />
        </div>
      </ElCard>

      <ElCard class="menu-card" @click="router.push('/admin')" v-if="user?.role === 'ADMIN'">
        <div class="menu-item">
          <div class="menu-icon admin">
            <Settings :size="24" />
          </div>
          <span class="menu-text">平台管理</span>
          <ChevronRight :size="20" class="menu-arrow" />
        </div>
      </ElCard>

      <ElCard v-if="user?.role === 'USER'" class="menu-card" @click="handleMerchantApply">
        <div class="menu-item">
          <div class="menu-icon apply">
            <Settings :size="24" />
          </div>
          <span class="menu-text">商户入驻申请</span>
          <ChevronRight :size="20" class="menu-arrow" />
        </div>
      </ElCard>

      <ElCard v-if="user?.role === 'MERCHANT'" class="menu-card" @click="router.push('/merchant')">
        <div class="menu-item">
          <div class="menu-icon merchant">
            <Settings :size="24" />
          </div>
          <span class="menu-text">商户管理后台</span>
          <ChevronRight :size="20" class="menu-arrow" />
        </div>
      </ElCard>

      <ElCard class="menu-card logout" @click="handleLogout">
        <div class="menu-item">
          <div class="menu-icon logout-icon">
            <LogOut :size="24" />
          </div>
          <span class="menu-text">退出登录</span>
          <ChevronRight :size="20" class="menu-arrow" />
        </div>
      </ElCard>
    </div>
  </div>
</template>

<style scoped>
.user-center {
  padding: 20px;
  padding-bottom: 100px;
}

.user-card {
  margin-bottom: 20px;
}

.avatar-wrap {
  display: flex;
  align-items: center;
}

.avatar {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  background: linear-gradient(135deg, #ff6b6b, #ffa502);
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  margin-right: 20px;
}

.user-detail h2 {
  margin: 0 0 8px 0;
  font-size: 20px;
}

.user-detail p {
  margin: 0;
  color: #666;
}

.menu-card {
  margin-bottom: 12px;
  cursor: pointer;
}

.menu-card:hover {
  background: #f9f9f9;
}

.menu-card.logout:hover {
  background: #fff5f5;
}

.menu-item {
  display: flex;
  align-items: center;
}

.menu-icon {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 16px;
}

.menu-icon.order {
  background: #fff3e0;
  color: #ff9800;
}

.menu-icon.address {
  background: #e3f2fd;
  color: #2196f3;
}

.menu-icon.admin {
  background: #e8f5e9;
  color: #4caf50;
}

.menu-icon.apply {
  background: #f3e5f5;
  color: #9c27b0;
}

.menu-icon.merchant {
  background: #e8f5e9;
  color: #4caf50;
}

.menu-icon.logout-icon {
  background: #ffebee;
  color: #f44336;
}

.menu-text {
  flex: 1;
  font-size: 16px;
}

.menu-arrow {
  color: #999;
}
</style>