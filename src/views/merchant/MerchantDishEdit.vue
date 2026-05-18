<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElButton, ElForm, ElFormItem, ElInput, ElMessage } from 'element-plus'
import { useRoute, useRouter } from 'vue-router'
import { dishApi } from '../../api'
import type { Dish } from '../../types'

const route = useRoute()
const router = useRouter()
const dishId = route.params.id ? parseInt(route.params.id as string) : null

const form = ref({
  name: '',
  price: 0,
  category: '',
  stock: 0,
  description: '',
  image: ''
})

const merchantId = 1

onMounted(async () => {
  if (dishId) {
    await loadDish()
  }
})

const loadDish = async () => {
  try {
    const response = await dishApi.getById(dishId!)
    if (response.code === 200) {
      const d = response.data
      form.value = {
        name: d.name,
        price: d.price,
        category: d.category,
        stock: d.stock,
        description: d.description,
        image: d.image
      }
    }
  } catch (error) {
    console.error('加载菜品失败')
  }
}

const handleSubmit = async () => {
  if (!form.value.name || form.value.price <= 0 || form.value.stock < 0) {
    ElMessage.warning('请填写完整信息')
    return
  }

  try {
    const data = {
      merchantId,
      ...form.value
    }
    
    if (dishId) {
      await dishApi.update(dishId, data)
    } else {
      await dishApi.create(data as Omit<Dish, 'id' | 'monthlySales' | 'createdAt' | 'updatedAt'>)
    }
    router.push('/merchant/dish')
  } catch (error) {
    ElMessage.error('保存失败')
  }
}
</script>

<template>
  <div class="dish-edit">
    <h2 class="page-title">{{ dishId ? '编辑菜品' : '添加菜品' }}</h2>
    
    <ElForm :model="form" class="dish-form">
      <ElFormItem label="菜品名称" prop="name">
        <ElInput v-model="form.name" placeholder="请输入菜品名称" />
      </ElFormItem>
      <ElFormItem label="价格" prop="price">
        <ElInput v-model.number="form.price" placeholder="请输入价格" />
      </ElFormItem>
      <ElFormItem label="分类" prop="category">
        <ElInput v-model="form.category" placeholder="请输入分类" />
      </ElFormItem>
      <ElFormItem label="库存" prop="stock">
        <ElInput v-model.number="form.stock" placeholder="请输入库存" />
      </ElFormItem>
      <ElFormItem label="描述" prop="description">
        <ElInput v-model="form.description" type="textarea" :rows="3" placeholder="请输入菜品描述" />
      </ElFormItem>
      <ElFormItem label="图片URL" prop="image">
        <ElInput v-model="form.image" placeholder="请输入图片URL" />
      </ElFormItem>
      <ElFormItem>
        <ElButton type="primary" class="submit-btn" @click="handleSubmit">
          {{ dishId ? '保存修改' : '添加菜品' }}
        </ElButton>
      </ElFormItem>
    </ElForm>
  </div>
</template>

<style scoped>
.dish-edit {
  padding: 20px;
}

.page-title {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 20px;
}

.dish-form {
  max-width: 500px;
}

.submit-btn {
  width: 100%;
}
</style>