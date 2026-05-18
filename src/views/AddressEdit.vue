<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElButton, ElForm, ElFormItem, ElInput } from 'element-plus'
import { useRoute, useRouter } from 'vue-router'
import { addressApi } from '../api'
import type { Address } from '../types'

const route = useRoute()
const router = useRouter()
const addressId = route.params.id ? parseInt(route.params.id as string) : null

const form = ref({
  receiverName: '',
  receiverPhone: '',
  province: '',
  city: '',
  district: '',
  detail: '',
  isDefault: 0
})

onMounted(async () => {
  if (addressId) {
    await loadAddress()
  }
})

const loadAddress = async () => {
  try {
    const response = await addressApi.getById(addressId!)
    if (response.code === 200) {
      const addr = response.data
      form.value = {
        receiverName: addr.receiverName,
        receiverPhone: addr.receiverPhone,
        province: addr.province || '',
        city: addr.city || '',
        district: addr.district || '',
        detail: addr.detail,
        isDefault: addr.isDefault
      }
    }
  } catch (error) {
    console.error('加载地址失败')
  }
}

const handleSubmit = async () => {
  if (!form.value.receiverName || !form.value.receiverPhone || !form.value.detail) {
    alert('请填写完整信息')
    return
  }

  try {
    if (addressId) {
      await addressApi.update(addressId, form.value)
    } else {
      await addressApi.create(form.value as Omit<Address, 'id' | 'createdAt' | 'updatedAt'>)
    }
    router.push('/user/address')
  } catch (error) {
    console.error('保存地址失败')
  }
}
</script>

<template>
  <div class="address-edit">
    <h2 class="page-title">{{ addressId ? '编辑地址' : '添加地址' }}</h2>
    
    <ElForm :model="form" class="address-form">
      <ElFormItem label="收货人" prop="receiverName">
        <ElInput v-model="form.receiverName" placeholder="请输入收货人姓名" />
      </ElFormItem>
      <ElFormItem label="联系电话" prop="receiverPhone">
        <ElInput v-model="form.receiverPhone" placeholder="请输入联系电话" />
      </ElFormItem>
      <ElFormItem label="省" prop="province">
        <ElInput v-model="form.province" placeholder="请输入省份" />
      </ElFormItem>
      <ElFormItem label="市" prop="city">
        <ElInput v-model="form.city" placeholder="请输入城市" />
      </ElFormItem>
      <ElFormItem label="区" prop="district">
        <ElInput v-model="form.district" placeholder="请输入区县" />
      </ElFormItem>
      <ElFormItem label="详细地址" prop="detail">
        <ElInput v-model="form.detail" type="textarea" placeholder="请输入详细地址" :rows="3" />
      </ElFormItem>
      <ElFormItem>
        <label class="checkbox-label">
          <input type="checkbox" v-model="form.isDefault" :true-value="1" :false-value="0" />
          设为默认地址
        </label>
      </ElFormItem>
      <ElFormItem>
        <ElButton type="primary" class="submit-btn" @click="handleSubmit">
          {{ addressId ? '保存修改' : '添加地址' }}
        </ElButton>
      </ElFormItem>
    </ElForm>
  </div>
</template>

<style scoped>
.address-edit {
  padding: 20px;
}

.page-title {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 20px;
}

.address-form {
  max-width: 500px;
}

.checkbox-label {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
}

.submit-btn {
  width: 100%;
}
</style>