<script setup lang="ts">
import { useRouter } from 'vue-router'
import { ShoppingCart } from 'lucide-vue-next'
import { useCartStore } from '../stores/cart'
import { storeToRefs } from 'pinia'

const router = useRouter()
const cartStore = useCartStore()
const { totalCount, totalPrice } = storeToRefs(cartStore)

const goToCart = () => {
  router.push('/cart')
}
</script>

<template>
  <Transition name="float">
    <div v-if="totalCount > 0" class="cart-float" @click="goToCart">
      <div class="cart-icon-wrapper">
        <ShoppingCart class="cart-icon" />
        <span class="cart-badge">{{ totalCount > 99 ? '99+' : totalCount }}</span>
      </div>
      <div class="cart-info">
        <span class="cart-price">¥{{ totalPrice }}</span>
        <span class="cart-tip">去结算</span>
      </div>
    </div>
  </Transition>
</template>

<style scoped>
.cart-float {
  position: fixed;
  bottom: 30px;
  right: 30px;
  background: linear-gradient(135deg, #ff8c42 0%, #ff6b35 100%);
  border-radius: 50px;
  padding: 12px 20px;
  display: flex;
  align-items: center;
  gap: 12px;
  cursor: pointer;
  box-shadow: 0 8px 24px rgba(255, 140, 66, 0.4);
  transition: all 0.3s ease;
  z-index: 999;
}

.cart-float:hover {
  transform: scale(1.05);
  box-shadow: 0 12px 32px rgba(255, 140, 66, 0.5);
}

.cart-icon-wrapper {
  position: relative;
}

.cart-icon {
  width: 28px;
  height: 28px;
  color: white;
}

.cart-badge {
  position: absolute;
  top: -8px;
  right: -8px;
  background: white;
  color: #ff8c42;
  font-size: 12px;
  font-weight: 700;
  padding: 2px 7px;
  border-radius: 12px;
  min-width: 20px;
  text-align: center;
}

.cart-info {
  display: flex;
  flex-direction: column;
  align-items: flex-end;
  color: white;
}

.cart-price {
  font-size: 18px;
  font-weight: 700;
}

.cart-tip {
  font-size: 12px;
  opacity: 0.9;
}

.float-enter-active,
.float-leave-active {
  transition: all 0.3s ease;
}

.float-enter-from,
.float-leave-to {
  opacity: 0;
  transform: translateY(20px) scale(0.8);
}
</style>
