<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElButton, ElCard, ElDivider, ElEmpty, ElIcon } from 'element-plus'
import { Plus, MapPin, Edit, Trash } from 'lucide-vue-next'
import { useRouter } from 'vue-router'
import { addressApi } from '../api'
import type { Address } from '../types'

const router = useRouter()
const addresses = ref<Address[]>([])

onMounted(async () => {
  await loadAddresses()
})

const loadAddresses = async () => {
  try {
    const response = await addressApi.getByUser()
    if (response.code === 200) {
      addresses.value = response.data
    }
  } catch (error) {
    console.error('加载地址失败')
  }
}

const handleDelete = async (id: number) => {
  try {
    await addressApi.delete(id)
    await loadAddresses()
  } catch (error) {
    console.error('删除地址失败')
  }
}

const handleSetDefault = async (address: Address) => {
  try {
    await addressApi.setDefault(address.id)
    await loadAddresses()
  } catch (error) {
    console.error('设置默认地址失败')
  }
}
</script>

<template>
  <div class="address-list">
    <div class="page-header">
      <h2 class="page-title">收货地址</h2>
      <ElButton type="primary" @click="router.push('/user/address/edit')">
        <ElIcon :component="Plus" /> 添加地址
      </ElButton>
    </div>

    <div v-if="addresses.length === 0" class="empty-wrap">
      <ElEmpty description="暂无收货地址" />
      <ElButton type="primary" class="add-btn" @click="router.push('/user/address/edit')">
        添加收货地址
      </ElButton>
    </div>

    <div v-else class="addresses-wrap">
      <ElCard 
        v-for="address in addresses" 
        :key="address.id" 
        class="address-card"
        :class="{ 'default': address.isDefault === 1 }"
      >
        <div class="address-header">
          <div class="receiver">
            <span class="name">{{ address.receiverName }}</span>
            <span class="phone">{{ address.receiverPhone }}</span>
          </div>
          <span v-if="address.isDefault === 1" class="default-tag">默认</span>
        </div>
        <div class="address-content">
          <ElIcon :component="MapPin" class="icon" />
          <span>{{ address.province }}{{ address.city }}{{ address.district }}{{ address.detail }}</span>
        </div>
        <ElDivider />
        <div class="address-actions">
          <button v-if="address.isDefault !== 1" class="action-btn" @click="handleSetDefault(address)">
            设为默认
          </button>
          <button class="action-btn" @click="router.push(`/user/address/edit/${address.id}`)">
            <ElIcon :component="Edit" /> 编辑
          </button>
          <button class="action-btn danger" @click="handleDelete(address.id)">
            <ElIcon :component="Trash" /> 删除
          </button>
        </div>
      </ElCard>
    </div>
  </div>
</template>

<style scoped>
.address-list {
  padding: 20px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-title {
  font-size: 20px;
  font-weight: bold;
}

.empty-wrap {
  padding: 60px 0;
  text-align: center;
}

.add-btn {
  margin-top: 20px;
}

.addresses-wrap {
  padding-bottom: 100px;
}

.address-card {
  margin-bottom: 16px;
  position: relative;
}

.address-card.default::before {
  content: '';
  position: absolute;
  left: 0;
  top: 0;
  bottom: 0;
  width: 4px;
  background: #ff6b6b;
}

.address-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.receiver {
  display: flex;
  gap: 12px;
}

.name {
  font-size: 16px;
  font-weight: bold;
}

.phone {
  font-size: 14px;
  color: #666;
}

.default-tag {
  background: #ff6b6b;
  color: white;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
}

.address-content {
  display: flex;
  align-items: flex-start;
  gap: 8px;
}

.icon {
  color: #ff6b6b;
  margin-top: 2px;
}

.address-content span {
  font-size: 14px;
  color: #666;
  line-height: 1.5;
}

.address-actions {
  display: flex;
  gap: 12px;
  justify-content: flex-end;
}

.action-btn {
  padding: 6px 12px;
  border: none;
  background: #f5f5f5;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  display: flex;
  align-items: center;
  gap: 4px;
}

.action-btn:hover {
  background: #eee;
}

.action-btn.danger {
  color: #f44336;
}
</style>