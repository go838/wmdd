<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElButton, ElCard, ElDivider, ElEmpty, ElTable, ElTableColumn } from 'element-plus'
import { useRoute, useRouter } from 'vue-router'
import { orderApi } from '../api'
import type { Order, OrderItem, Address } from '../types'

const route = useRoute()
const router = useRouter()
const order = ref<Order | null>(null)
const orderItems = ref<OrderItem[]>([])
const address = ref<Address | null>(null)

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
  const orderId = route.params.id
  if (orderId) {
    await loadOrderDetail(Number(orderId))
  }
})

const loadOrderDetail = async (orderId: number) => {
  try {
    const response = await orderApi.getOrderDetail(orderId)
    if (response.code === 200) {
      order.value = response.data.order
      orderItems.value = response.data.orderItems
      address.value = response.data.address
    }
  } catch (error) {
    console.error('加载订单详情失败')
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

const handleBack = () => {
  router.back()
}
</script>

<template>
  <div class="order-detail">
    <div class="header">
      <ElButton @click="handleBack" class="back-btn">返回</ElButton>
      <h2 class="page-title">订单详情</h2>
    </div>

    <div v-if="!order" class="empty-wrap">
      <ElEmpty description="订单不存在" />
    </div>

    <div v-else class="content">
      <ElCard class="status-card">
        <div class="status-info">
          <span class="order-no">订单号：{{ order.orderNo }}</span>
          <span :class="['status', getStatusColor(order.status)]">{{ statusMap[order.status] }}</span>
        </div>
        <div class="time-info">
          <span>下单时间：{{ order.createdAt }}</span>
        </div>
      </ElCard>

      <ElCard class="address-card" title="收货地址">
        <div v-if="address" class="address-info">
          <p class="receiver">{{ address.receiverName }} {{ address.receiverPhone }}</p>
          <p class="address-text">
            {{ address.province }}{{ address.city }}{{ address.district }}{{ address.detail }}
          </p>
        </div>
        <div v-else class="no-address">
          暂无收货地址
        </div>
      </ElCard>

      <ElCard class="items-card" title="商品清单">
        <ElTable :data="orderItems" border>
          <ElTableColumn prop="dishName" label="商品名称" />
          <ElTableColumn prop="price" label="单价" width="100">
            <template #default="{ row }">¥{{ row.price.toFixed(2) }}</template>
          </ElTableColumn>
          <ElTableColumn prop="quantity" label="数量" width="80" />
          <ElTableColumn label="小计" width="100">
            <template #default="{ row }">¥{{ (row.price * row.quantity).toFixed(2) }}</template>
          </ElTableColumn>
        </ElTable>
      </ElCard>

      <ElCard class="amount-card">
        <div class="amount-row">
          <span class="label">商品金额</span>
          <span class="value">¥{{ (order.totalAmount - order.deliveryFee).toFixed(2) }}</span>
        </div>
        <div class="amount-row">
          <span class="label">配送费</span>
          <span class="value">¥{{ order.deliveryFee.toFixed(2) }}</span>
        </div>
        <ElDivider />
        <div class="amount-row total">
          <span class="label">订单总额</span>
          <span class="value">¥{{ order.totalAmount.toFixed(2) }}</span>
        </div>
        <div v-if="order.payType" class="amount-row">
          <span class="label">支付方式</span>
          <span class="value">{{ order.payType === 'WECHAT' ? '微信支付' : '支付宝' }}</span>
        </div>
        <div v-if="order.payTime" class="amount-row">
          <span class="label">支付时间</span>
          <span class="value">{{ order.payTime }}</span>
        </div>
      </ElCard>
    </div>
  </div>
</template>

<style scoped>
.order-detail {
  min-height: 100vh;
  background: #f5f5f5;
  padding-bottom: 100px;
}

.header {
  display: flex;
  align-items: center;
  padding: 16px 20px;
  background: #fff;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.back-btn {
  margin-right: 16px;
}

.page-title {
  font-size: 18px;
  font-weight: bold;
}

.content {
  padding: 20px;
}

.status-card {
  margin-bottom: 16px;
}

.status-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.order-no {
  font-size: 14px;
  color: #666;
}

.status {
  font-size: 16px;
  font-weight: bold;
}

.status.orange { color: #ff9800; }
.status.blue { color: #2196f3; }
.status.green { color: #4caf50; }
.status.gray { color: #999; }
.status.red { color: #f44336; }

.time-info span {
  font-size: 14px;
  color: #999;
}

.address-card, .items-card, .amount-card {
  margin-bottom: 16px;
}

.address-info {
  padding: 10px 0;
}

.receiver {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 8px;
}

.address-text {
  font-size: 14px;
  color: #666;
  line-height: 1.5;
}

.no-address {
  color: #999;
  padding: 20px 0;
  text-align: center;
}

.amount-card {
  padding: 16px;
}

.amount-row {
  display: flex;
  justify-content: space-between;
  margin-bottom: 12px;
  font-size: 14px;
}

.amount-row .label {
  color: #666;
}

.amount-row .value {
  color: #333;
}

.amount-row.total {
  font-size: 16px;
  font-weight: bold;
}

.amount-row.total .value {
  color: #f44336;
}

.empty-wrap {
  padding: 100px 0;
}
</style>