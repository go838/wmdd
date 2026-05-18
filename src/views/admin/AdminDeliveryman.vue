<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElButton, ElCard, ElDialog, ElEmpty, ElForm, ElFormItem, ElInput, ElTable, ElTableColumn, ElTag } from 'element-plus'
import { deliverymanApi } from '../../api'
import type { Deliveryman } from '../../types'

const deliverymen = ref<Deliveryman[]>([])
const showAddDialog = ref(false)
const showEditDialog = ref(false)
const form = ref<Omit<Deliveryman, 'id'>>({
  name: '',
  phone: '',
  idCard: '',
  status: 1
})

const statusMap: Record<number, string> = {
  0: '禁用',
  1: '启用'
}

const statusColorMap: Record<number, string> = {
  0: 'red',
  1: 'green'
}

onMounted(async () => {
  await loadDeliverymen()
})

const loadDeliverymen = async () => {
  try {
    const response = await deliverymanApi.list()
    if (response.code === 200) {
      deliverymen.value = response.data
    }
  } catch (error) {
    console.error('加载配送员列表失败')
  }
}

const handleAdd = () => {
  form.value = { name: '', phone: '', idCard: '', status: 1 }
  showAddDialog.value = true
}

const toggleStatus = async (deliveryman: Deliveryman) => {
  try {
    const newStatus = deliveryman.status === 1 ? 0 : 1
    const response = await deliverymanApi.updateStatus(deliveryman.id, newStatus)
    if (response.code === 200) {
      await loadDeliverymen()
    }
  } catch (error) {
    console.error('更新状态失败')
  }
}

const submitAdd = async () => {
  try {
    const response = await deliverymanApi.create(form.value)
    if (response.code === 200) {
      showAddDialog.value = false
      await loadDeliverymen()
    }
  } catch (error) {
    console.error('添加配送员失败')
  }
}
</script>

<template>
  <div class="admin-deliveryman">
    <div class="header">
      <h2 class="page-title">配送员管理</h2>
      <ElButton type="primary" @click="handleAdd">添加配送员</ElButton>
    </div>

    <div v-if="deliverymen.length === 0" class="empty-wrap">
      <ElEmpty description="暂无配送员" />
    </div>

    <div v-else class="deliverymen-wrap">
      <ElTable :data="deliverymen" border>
        <ElTableColumn prop="id" label="ID" width="80" />
        <ElTableColumn prop="name" label="姓名" />
        <ElTableColumn prop="phone" label="手机号" />
        <ElTableColumn prop="idCard" label="身份证号" />
        <ElTableColumn prop="status" label="状态" width="120">
          <template #default="{ row }">
            <ElTag :class="statusColorMap[row.status]">
              {{ statusMap[row.status] }}
            </ElTag>
          </template>
        </ElTableColumn>
        <ElTableColumn label="操作" width="150">
          <template #default="{ row }">
            <ElButton size="small" @click="toggleStatus(row)">
              {{ row.status === 1 ? '禁用' : '启用' }}
            </ElButton>
          </template>
        </ElTableColumn>
      </ElTable>
    </div>

    <ElDialog title="添加配送员" v-model="showAddDialog">
      <ElForm :model="form" label-width="80px">
        <ElFormItem label="姓名">
          <ElInput v-model="form.name" placeholder="请输入姓名" />
        </ElFormItem>
        <ElFormItem label="手机号">
          <ElInput v-model="form.phone" placeholder="请输入手机号" />
        </ElFormItem>
        <ElFormItem label="身份证号">
          <ElInput v-model="form.idCard" placeholder="请输入身份证号" />
        </ElFormItem>
      </ElForm>
      <template #footer>
        <ElButton @click="showAddDialog = false">取消</ElButton>
        <ElButton type="primary" @click="submitAdd">提交</ElButton>
      </template>
    </ElDialog>
  </div>
</template>

<style scoped>
.admin-deliveryman {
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

.deliverymen-wrap {
  background: #fff;
  border-radius: 8px;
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