<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElButton, ElCard, ElDivider, ElEmpty, ElTable, ElTableColumn } from 'element-plus'
import { useRouter } from 'vue-router'
import { orderApi } from '../api'
import type { Order } from '../types'

const router = useRouter()
const orders = ref<Order[]>([])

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
  try {
    const response = await orderApi.getUserOrders()
    if (response.code === 200) {
      orders.value = response.data
    }
  } catch (error) {
    console.error('加载订单失败')
  }
}

const handlePay = async (order: Order) => {
  try {
    const response = await orderApi.payOrder(order.id, 'WECHAT')
    if (response.code === 200) {
      await loadOrders()
    }
  } catch (error) {
    console.error('支付失败')
  }
}

const handleCancel = async (order: Order) => {
  try {
    const response = await orderApi.cancelOrder(order.id)
    if (response.code === 200) {
      await loadOrders()
    }
  } catch (error) {
    console.error('取消订单失败')
  }
}

const handleRefund = async (order: Order) => {
  try {
    const response = await orderApi.applyRefund(order.id, '用户申请退款')
    if (response.code === 200) {
      await loadOrders()
    }
  } catch (error) {
    console.error('申请退款失败')
  }
}

const getStatusColor = (status: string) => {
  switch (status) {
    case 'PENDING_PAY': return 'orange'
    case 'PENDING_ACCEPT': return 'blue'
    case 'PREPARING': return 'blue'
    case 'DELIVERING': return 'green'
    case 'COMPLETED': return 'green'
    case 'CANCELLED': return 'gray'
    case 'REJECTED': return 'red'
    case 'REFUNDING': return 'orange'
    default: return 'gray'
  }
}
</script>

<template>
  <div class="order-list">
    <h2 class="page-title">我的订单</h2>
    
    <div v-if="orders.length === 0" class="empty-wrap">
      <ElEmpty description="暂无订单" />
    </div>

    <div v-else class="orders-wrap">
      <ElCard v-for="order in orders" :key="order.id" class="order-card">
        <div class="order-header">
          <span class="order-no">订单号：{{ order.orderNo }}</span>
          <span :class="['status', getStatusColor(order.status)]">{{ statusMap[order.status] }}</span>
        </div>
        <ElDivider />
        <div class="order-info">
          <p>下单时间：{{ order.createdAt }}</p>
          <p>订单金额：¥{{ order.totalAmount.toFixed(2) }}</p>
          <p>配送费：¥{{ order.deliveryFee.toFixed(2) }}</p>
        </div>
        <div class="order-actions">
          <ElButton 
            v-if="order.status === 'PENDING_PAY'" 
            type="primary" 
            @click="handlePay(order)"
          >
            立即支付
          </ElButton>
          <ElButton 
            v-if="order.status === 'PENDING_PAY'" 
            @click="handleCancel(order)"
          >
            取消订单
          </ElButton>
          <ElButton 
            v-if="order.status === 'PENDING_ACCEPT'" 
            type="warning" 
            @click="handleRefund(order)"
          >
            申请退款
          </ElButton>
          <ElButton 
            v-if="order.status === 'COMPLETED'" 
            @click="router.push(`/order/detail/${order.id}`)"
          >
            查看详情
          </ElButton>
        </div>
      </ElCard>
    </div>
  </div>
</template>

<style scoped>
.order-list {
  padding: 20px;
}

.page-title {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 20px;
}

.empty-wrap {
  padding: 60px 0;
}

.orders-wrap {
  padding-bottom: 100px;
}

.order-card {
  margin-bottom: 16px;
}

.order-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.order-no {
  font-size: 14px;
  color: #666;
}

.status {
  font-size: 14px;
  font-weight: bold;
}

.status.orange { color: #ff9800; }
.status.blue { color: #2196f3; }
.status.green { color: #4caf50; }
.status.gray { color: #999; }
.status.red { color: #f44336; }

.order-info p {
  margin: 5px 0;
  font-size: 14px;
  color: #666;
}

.order-actions {
  display: flex;
  gap: 10px;
  margin-top: 16px;
  justify-content: flex-end;
}
</style>