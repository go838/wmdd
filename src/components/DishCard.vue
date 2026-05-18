<script setup lang="ts">
import { computed } from 'vue'
import { Plus, Minus, ShoppingCart as CartIcon } from 'lucide-vue-next'
import type { Dish } from '../types'
import { useCartStore } from '../stores/cart'

interface Props {
  dish: Dish
}

const props = defineProps<Props>()
const cartStore = useCartStore()

const cartItem = computed(() => {
  return cartStore.items.find(item => item.dishId === props.dish.id)
})

const quantity = computed(() => cartItem.value?.quantity || 0)

const addToCart = () => {
  cartStore.addToCart(props.dish)
}

const removeFromCart = () => {
  cartStore.removeFromCart(props.dish.id)
}
</script>

<template>
  <div class="dish-card">
    <div class="dish-image-wrapper">
      <img :src="dish.image" :alt="dish.name" class="dish-image" />
      <div v-if="dish.isHot" class="hot-badge">🔥 热销</div>
    </div>
    <div class="dish-content">
      <h3 class="dish-name">{{ dish.name }}</h3>
      <p class="dish-desc">{{ dish.description }}</p>
      <div class="dish-footer">
        <div class="dish-price">
          <span class="price-symbol">¥</span>
          <span class="price-value">{{ dish.price }}</span>
        </div>
        <div class="cart-actions">
          <button
            v-if="quantity > 0"
            class="action-btn minus"
            @click.stop="removeFromCart"
          >
            <Minus class="btn-icon" />
          </button>
          <span v-if="quantity > 0" class="quantity">{{ quantity }}</span>
          <button class="action-btn plus" @click.stop="addToCart">
            <Plus class="btn-icon" />
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.dish-card {
  background: white;
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.06);
  transition: all 0.3s ease;
  cursor: pointer;
}

.dish-card:hover {
  transform: translateY(-6px);
  box-shadow: 0 12px 24px rgba(255, 140, 66, 0.15);
}

.dish-image-wrapper {
  position: relative;
  height: 180px;
  overflow: hidden;
}

.dish-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.dish-card:hover .dish-image {
  transform: scale(1.05);
}

.hot-badge {
  position: absolute;
  top: 12px;
  left: 12px;
  background: linear-gradient(135deg, #ff4757 0%, #ff6b81 100%);
  color: white;
  font-size: 12px;
  font-weight: 600;
  padding: 4px 10px;
  border-radius: 20px;
  box-shadow: 0 2px 8px rgba(255, 71, 87, 0.3);
}

.dish-content {
  padding: 16px;
}

.dish-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin: 0 0 8px 0;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.dish-desc {
  font-size: 13px;
  color: #999;
  margin: 0 0 12px 0;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.dish-footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.dish-price {
  display: flex;
  align-items: baseline;
  gap: 2px;
}

.price-symbol {
  font-size: 14px;
  color: #ff8c42;
  font-weight: 600;
}

.price-value {
  font-size: 22px;
  color: #ff8c42;
  font-weight: 700;
}

.cart-actions {
  display: flex;
  align-items: center;
  gap: 8px;
}

.action-btn {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  border: none;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.2s ease;
}

.action-btn.minus {
  background: #f5f5f5;
  color: #666;
}

.action-btn.minus:hover {
  background: #e8e8e8;
  transform: scale(1.1);
}

.action-btn.plus {
  background: linear-gradient(135deg, #ff8c42 0%, #ff6b35 100%);
  color: white;
  box-shadow: 0 2px 8px rgba(255, 140, 66, 0.3);
}

.action-btn.plus:hover {
  transform: scale(1.1);
  box-shadow: 0 4px 12px rgba(255, 140, 66, 0.4);
}

.btn-icon {
  width: 16px;
  height: 16px;
}

.quantity {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  min-width: 20px;
  text-align: center;
}
</style>
