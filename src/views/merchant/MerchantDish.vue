<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElButton, ElTable, ElTableColumn } from 'element-plus'
import { Plus, Edit, Trash2 } from 'lucide-vue-next'
import { useRouter } from 'vue-router'
import { dishApi } from '../../api'
import type { Dish } from '../../types'

const router = useRouter()
const dishes = ref<Dish[]>([])
const merchantId = 1

onMounted(async () => {
  await loadDishes()
})

const loadDishes = async () => {
  const response = await dishApi.getByMerchant(merchantId)
  if (response.code === 200) {
    dishes.value = response.data
  }
}

const handleDelete = async (id: number) => {
  try {
    await dishApi.delete(id)
    await loadDishes()
  } catch (error) {
    console.error('删除菜品失败')
  }
}

const handleStatus = async (dish: Dish) => {
  try {
    await dishApi.updateStatus(dish.id, dish.status === 1 ? 0 : 1)
    await loadDishes()
  } catch (error) {
    console.error('更新状态失败')
  }
}
</script>

<template>
  <div class="merchant-dish">
    <div class="page-header">
      <h2 class="page-title">菜品管理</h2>
      <ElButton type="primary" @click="router.push('/merchant/dish/edit')">
        <Plus :size="18" /> 添加菜品
      </ElButton>
    </div>
    
    <ElTable :data="dishes" border class="dish-table">
      <ElTableColumn prop="name" label="菜品名称" />
      <ElTableColumn prop="price" label="价格">
        <template #default="scope">¥{{ scope.row.price.toFixed(2) }}</template>
      </ElTableColumn>
      <ElTableColumn prop="category" label="分类" />
      <ElTableColumn prop="monthlySales" label="月销量" />
      <ElTableColumn prop="stock" label="库存" />
      <ElTableColumn prop="status" label="状态">
        <template #default="scope">
          <span :class="['status-tag', scope.row.status === 1 ? 'online' : 'offline']">
            {{ scope.row.status === 1 ? '上架' : '下架' }}
          </span>
        </template>
      </ElTableColumn>
      <ElTableColumn label="操作">
        <template #default="scope">
          <ElButton type="text" size="small" @click="router.push(`/merchant/dish/edit/${scope.row.id}`)">
            <Edit :size="16" />
          </ElButton>
          <ElButton type="text" size="small" @click="handleDelete(scope.row.id)">
            <Trash2 :size="16" />
          </ElButton>
          <ElButton 
            type="text" 
            size="small" 
            @click="handleStatus(scope.row)"
            :class="scope.row.status === 1 ? 'text-warning' : 'text-success'"
          >
            {{ scope.row.status === 1 ? '下架' : '上架' }}
          </ElButton>
        </template>
      </ElTableColumn>
    </ElTable>
  </div>
</template>

<style scoped>
.merchant-dish {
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

.dish-table {
  width: 100%;
}

.status-tag {
  padding: 4px 12px;
  border-radius: 20px;
  font-size: 12px;
}

.status-tag.online {
  background: #e8f5e9;
  color: #4caf50;
}

.status-tag.offline {
  background: #ffebee;
  color: #f44336;
}
</style>