<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElButton, ElCard, ElDivider, ElEmpty, ElTable, ElTableColumn, ElTag } from 'element-plus'
import { useRouter } from 'vue-router'
import { merchantApi } from '../../api'
import type { Merchant } from '../../types'

const router = useRouter()
const merchants = ref<Merchant[]>([])

const statusMap: Record<number, string> = {
  0: '待审核',
  1: '营业中',
  2: '已拒绝'
}

const statusColorMap: Record<number, string> = {
  0: 'orange',
  1: 'green',
  2: 'red'
}

onMounted(async () => {
  await loadMerchants()
})

const loadMerchants = async () => {
  try {
    const response = await merchantApi.list()
    if (response.code === 200) {
      merchants.value = response.data
    }
  } catch (error) {
    console.error('加载商户列表失败')
  }
}

const handleAudit = (merchant: Merchant) => {
  router.push(`/admin/merchant/audit?id=${merchant.id}`)
}

const handleView = (merchant: Merchant) => {
  router.push(`/merchant/${merchant.id}`)
}
</script>

<template>
  <div class="admin-merchant">
    <div class="header">
      <h2 class="page-title">商户管理</h2>
    </div>

    <div v-if="merchants.length === 0" class="empty-wrap">
      <ElEmpty description="暂无商户" />
    </div>

    <div v-else class="merchants-wrap">
      <ElTable :data="merchants" border>
        <ElTableColumn prop="id" label="ID" width="80" />
        <ElTableColumn prop="name" label="商户名称" />
        <ElTableColumn prop="contactName" label="联系人" />
        <ElTableColumn prop="contactPhone" label="联系电话" />
        <ElTableColumn prop="address" label="地址" />
        <ElTableColumn prop="status" label="状态" width="120">
          <template #default="{ row }">
            <ElTag :class="statusColorMap[row.status]">
              {{ statusMap[row.status] }}
            </ElTag>
          </template>
        </ElTableColumn>
        <ElTableColumn label="操作" width="200">
          <template #default="{ row }">
            <ElButton v-if="row.status === 0" size="small" type="primary" @click="handleAudit(row)">
              审核
            </ElButton>
            <ElButton size="small" @click="handleView(row)">
              查看
            </ElButton>
          </template>
        </ElTableColumn>
      </ElTable>
    </div>
  </div>
</template>

<style scoped>
.admin-merchant {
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

.empty-wrap {
  padding: 60px 0;
}

.merchants-wrap {
  background: #fff;
  border-radius: 8px;
}

:deep(.el-tag.orange) {
  background: #fff7e6;
  color: #fa8c16;
  border-color: #ffd591;
}

:deep(.el-tag.green) {
  background: #f6ffed;
  color: #52c41a;
  border-color: #b7eb8f;
}

:deep(.el-tag.red) {
  background: #fff2f0;
  color: #ff4d4f;
  border-color: #ffccc7;
}
</style>