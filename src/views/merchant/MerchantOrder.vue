<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElButton, ElTable, ElTableColumn } from 'element-plus'
import { orderApi } from '../../api'
import type { Order } from '../../types'

const orders = ref<Order[]>([])
const merchantId = 1

const statusMap: Record<string, string> = {
  PENDING_PAY: '待支付',
  PENDING_ACCEPT: '待接单',
  PREPARING: '准备中',
  DELIVERING: '配送中',
  COMPLETED: '已完成',
  CANCELLED: '已取消',
  REJECTED: '已拒单',
  REFUNDING: '退款中'
}

onMounted(async () => {
  await loadOrders()
})

const loadOrders = async () => {
  const response = await orderApi.getMerchantOrders(merchantId)
  if (response.code === 200) {
    orders.value = response.data
  }
}

const handleAccept = async (order: Order) => {
  try {
    await orderApi.acceptOrder(order.id)
    await loadOrders()
  } catch (error) {
    console.error('接单失败')
  }
}

const handleReject = async (order: Order) => {
  try {
    await orderApi.rejectOrder(order.id)
    await loadOrders()
  } catch (error) {
    console.error('拒单失败')
  }
}
</script>

<template>
  <div class="merchant-order">
    <h2 class="page-title">订单管理</h2>
    
    <ElTable :data="orders" border class="order-table">
      <ElTableColumn prop="orderNo" label="订单号" />
      <ElTableColumn prop="totalAmount" label="订单金额">
        <template #default="scope">¥{{ scope.row.totalAmount.toFixed(2) }}</template>
      </ElTableColumn>
      <ElTableColumn prop="status" label="状态">
        <template #default="scope">{{ statusMap[scope.row.status] }}</template>
      </ElTableColumn>
      <ElTableColumn prop="createdAt" label="下单时间" />
      <ElTableColumn label="操作">
        <template #default="scope">
          <ElButton 
            v-if="scope.row.status === 'PENDING_ACCEPT'" 
            type="success" 
            size="small" 
            @click="handleAccept(scope.row)"
          >
            接单
          </ElButton>
          <ElButton 
            v-if="scope.row.status === 'PENDING_ACCEPT'" 
            type="danger" 
            size="small" 
            @click="handleReject(scope.row)"
          >
            拒单
          </ElButton>
        </template>
      </ElTableColumn>
    </ElTable>
  </div>
</template>

<style scoped>
.merchant-order {
  padding: 20px;
}

.page-title {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 20px;
}

.order-table {
  width: 100%;
}
</style>