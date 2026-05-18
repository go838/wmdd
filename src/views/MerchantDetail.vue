<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElButton, ElCard, ElCol, ElImage, ElInput, ElMessage, ElRow } from 'element-plus'
import { useRoute } from 'vue-router'
import { merchantApi, dishApi, cartApi } from '../api'
import type { Merchant, Dish } from '../types'

const route = useRoute()
const merchantId = parseInt(route.params.id as string)

const merchant = ref<Merchant | null>(null)
const dishes = ref<Dish[]>([])
const categories = ref<string[]>([])
const activeCategory = ref('')
const searchKeyword = ref('')
const cart = ref<Record<number, number>>({})

onMounted(async () => {
  await loadMerchant()
  await loadDishes()
})

const loadMerchant = async () => {
  const response = await merchantApi.getById(merchantId)
  if (response.code === 200) {
    merchant.value = response.data
  }
}

const loadDishes = async () => {
  const response = await dishApi.getByMerchant(merchantId)
  if (response.code === 200) {
    dishes.value = response.data
    const cats = [...new Set(response.data.map(d => d.category))]
    categories.value = ['全部', ...cats]
    activeCategory.value = '全部'
  }
}

const filteredDishes = () => {
  let result = dishes.value
  if (activeCategory.value !== '全部') {
    result = result.filter(d => d.category === activeCategory.value)
  }
  if (searchKeyword.value) {
    result = result.filter(d => d.name.includes(searchKeyword.value))
  }
  return result
}

const addToCart = async (dish: Dish) => {
  const quantity = cart.value[dish.id] || 0
  if (quantity >= dish.stock) {
    ElMessage.warning('库存不足')
    return
  }
  
  try {
    await cartApi.addItem(merchantId, dish.id, 1)
    cart.value[dish.id] = quantity + 1
    ElMessage.success('已添加到购物车')
  } catch (error) {
    ElMessage.error('添加失败，请先登录')
  }
}

const getCartCount = (dishId: number) => {
  return cart.value[dishId] || 0
}

const decreaseCart = async (dish: Dish) => {
  const quantity = cart.value[dish.id] || 0
  if (quantity > 0) {
    cart.value[dish.id] = quantity - 1
    if (cart.value[dish.id] === 0) {
      await cartApi.deleteItem(dish.id)
    } else {
      await cartApi.updateQuantity(dish.id, cart.value[dish.id])
    }
  }
}
</script>

<template>
  <div class="merchant-detail">
    <div v-if="merchant" class="merchant-header">
      <ElCard class="merchant-card">
        <div class="merchant-info">
          <ElImage :src="merchant.logo || 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=restaurant%20logo%20design&image_size=square'" 
                   class="merchant-logo" />
          <div class="merchant-content">
            <h2>{{ merchant.name }}</h2>
            <p>{{ merchant.address }}</p>
            <p class="delivery-fee">配送费：¥{{ merchant.deliveryFee.toFixed(2) }}</p>
          </div>
        </div>
      </ElCard>
    </div>

    <div class="search-bar">
      <ElInput v-model="searchKeyword" placeholder="搜索菜品" class="search-input" />
    </div>

    <div class="category-tabs">
      <div 
        v-for="cat in categories" 
        :key="cat"
        :class="['category-tab', { active: activeCategory === cat }]"
        @click="activeCategory = cat"
      >
        {{ cat }}
      </div>
    </div>

    <div class="dishes-list">
      <ElRow :gutter="16">
        <ElCol v-for="dish in filteredDishes()" :key="dish.id" :span="12" class="dish-col">
          <ElCard class="dish-card">
            <div class="dish-image-wrap">
              <ElImage :src="dish.image" fit="cover" class="dish-image" />
              <span v-if="dish.status === 0" class="status-badge">已下架</span>
            </div>
            <div class="dish-info">
              <h3>{{ dish.name }}</h3>
              <p class="dish-desc">{{ dish.description }}</p>
              <div class="dish-footer">
                <span class="price">¥{{ dish.price.toFixed(2) }}</span>
                <span class="sales">月售 {{ dish.monthlySales }}</span>
              </div>
              <div v-if="dish.status === 1" class="cart-actions">
                <button class="cart-btn minus" @click="decreaseCart(dish)">-</button>
                <span class="cart-count">{{ getCartCount(dish.id) }}</span>
                <button class="cart-btn plus" @click="addToCart(dish)">+</button>
              </div>
            </div>
          </ElCard>
        </ElCol>
      </ElRow>
    </div>
  </div>
</template>

<style scoped>
.merchant-detail {
  padding: 20px;
}

.merchant-card {
  margin-bottom: 20px;
}

.merchant-info {
  display: flex;
  align-items: center;
}

.merchant-logo {
  width: 100px;
  height: 100px;
  border-radius: 50%;
  margin-right: 20px;
}

.merchant-content {
  flex: 1;
}

.merchant-content h2 {
  margin: 0 0 10px 0;
  font-size: 20px;
}

.merchant-content p {
  margin: 5px 0;
  color: #666;
}

.delivery-fee {
  color: #ff6b6b !important;
  font-weight: bold;
}

.search-bar {
  margin-bottom: 20px;
}

.search-input {
  width: 100%;
}

.category-tabs {
  display: flex;
  gap: 10px;
  margin-bottom: 20px;
  overflow-x: auto;
  padding-bottom: 10px;
}

.category-tab {
  padding: 8px 16px;
  background: #f5f5f5;
  border-radius: 20px;
  cursor: pointer;
  white-space: nowrap;
}

.category-tab.active {
  background: #ff6b6b;
  color: white;
}

.dishes-list {
  padding-bottom: 100px;
}

.dish-col {
  margin-bottom: 16px;
}

.dish-card {
  height: 100%;
}

.dish-image-wrap {
  position: relative;
  margin-bottom: 12px;
}

.dish-image {
  width: 100%;
  height: 150px;
  border-radius: 8px;
}

.status-badge {
  position: absolute;
  top: 8px;
  right: 8px;
  background: #999;
  color: white;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
}

.dish-info h3 {
  margin: 0 0 8px 0;
  font-size: 16px;
}

.dish-desc {
  margin: 0 0 12px 0;
  font-size: 12px;
  color: #666;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.dish-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.price {
  font-size: 18px;
  font-weight: bold;
  color: #ff6b6b;
}

.sales {
  font-size: 12px;
  color: #999;
}

.cart-actions {
  display: flex;
  align-items: center;
  justify-content: flex-end;
  gap: 12px;
}

.cart-btn {
  width: 32px;
  height: 32px;
  border: 1px solid #ddd;
  border-radius: 50%;
  background: white;
  cursor: pointer;
  font-size: 18px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.cart-btn:hover {
  background: #f5f5f5;
}

.cart-btn.plus {
  background: #ff6b6b;
  color: white;
  border-color: #ff6b6b;
}

.cart-count {
  min-width: 32px;
  text-align: center;
  font-size: 16px;
}
</style>