<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElButton, ElCard, ElDialog, ElForm, ElFormItem, ElTable, ElTableColumn } from 'element-plus'
import { Check, X } from 'lucide-vue-next'
import { merchantApi } from '../../api'
import type { Merchant } from '../../types'

const merchants = ref<Merchant[]>([])
const visible = ref(false)
const rejectReason = ref('')
const currentMerchant = ref<Merchant | null>(null)

onMounted(async () => {
  await loadMerchants()
})

const loadMerchants = async () => {
  const response = await merchantApi.pending()
  if (response.code === 200) {
    merchants.value = response.data
  }
}

const handleAudit = async (merchant: Merchant, status: number) => {
  if (status === 2 && !rejectReason.value) {
    currentMerchant.value = merchant
    visible.value = true
    return
  }
  
  try {
    await merchantApi.audit(merchant.id, status, status === 2 ? rejectReason.value : '')
    await loadMerchants()
    visible.value = false
    rejectReason.value = ''
  } catch (error) {
    console.error('审核失败')
  }
}

const confirmReject = () => {
  if (currentMerchant.value) {
    handleAudit(currentMerchant.value, 2)
  }
}
</script>

<template>
  <div class="admin-audit">
    <h2 class="page-title">商户审核</h2>
    
    <ElTable :data="merchants" border class="merchant-table">
      <ElTableColumn prop="id" label="ID" />
      <ElTableColumn prop="name" label="商户名称" />
      <ElTableColumn prop="contactName" label="联系人" />
      <ElTableColumn prop="contactPhone" label="联系电话" />
      <ElTableColumn prop="businessLicense" label="营业执照" />
      <ElTableColumn prop="address" label="地址" />
      <ElTableColumn label="操作">
        <template #default="scope">
          <ElButton type="success" size="small" icon="Check" @click="handleAudit(scope.row, 1)">
            通过
          </ElButton>
          <ElButton type="danger" size="small" icon="X" @click="handleAudit(scope.row, 2)">
            拒绝
          </ElButton>
        </template>
      </ElTableColumn>
    </ElTable>

    <ElDialog title="拒绝理由" v-model="visible" @close="rejectReason = ''">
      <ElForm>
        <ElFormItem label="拒绝理由">
          <textarea v-model="rejectReason" rows="3" class="reason-input"></textarea>
        </ElFormItem>
      </ElForm>
      <template #footer>
        <ElButton @click="visible = false">取消</ElButton>
        <ElButton type="primary" @click="confirmReject">确定</ElButton>
      </template>
    </ElDialog>
  </div>
</template>

<style scoped>
.admin-audit {
  padding: 20px;
}

.page-title {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 20px;
}

.merchant-table {
  width: 100%;
}

.reason-input {
  width: 100%;
  padding: 8px;
  border: 1px solid #d9d9d9;
  border-radius: 4px;
}
</style>