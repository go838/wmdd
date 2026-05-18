<script setup lang="ts">
import { useRouter, useRoute } from 'vue-router'
import { Home, Grid3X3, ShoppingCart, User } from 'lucide-vue-next'
import { useCartStore } from '../stores/cart'
import { storeToRefs } from 'pinia'

const router = useRouter()
const route = useRoute()
const cartStore = useCartStore()
const { totalCount } = storeToRefs(cartStore)

const menuItems = [
  { path: '/', icon: Home, label: '首页' },
  { path: '/category', icon: Grid3X3, label: '分类' },
  { path: '/cart', icon: ShoppingCart, label: '购物车', showBadge: true },
  { path: '/user', icon: User, label: '我的' }
]

const navigate = (path: string) => {
  router.push(path)
}
</script>

<template>
  <nav class="navbar">
    <div class="navbar-container">
      <div class="logo">
        <span class="logo-icon">🍽️</span>
        <span class="logo-text">美食点餐</span>
      </div>
      <div class="nav-menu">
        <div
          v-for="item in menuItems"
          :key="item.path"
          class="nav-item"
          :class="{ active: route.path === item.path }"
          @click="navigate(item.path)"
        >
          <div class="nav-icon-wrapper">
            <component :is="item.icon" class="nav-icon" />
            <span v-if="item.showBadge && totalCount > 0" class="nav-badge">
              {{ totalCount > 99 ? '99+' : totalCount }}
            </span>
          </div>
          <span class="nav-label">{{ item.label }}</span>
        </div>
      </div>
    </div>
  </nav>
</template>

<style scoped>
.navbar {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  background: linear-gradient(135deg, #fff9f2 0%, #ffffff 100%);
  box-shadow: 0 2px 12px rgba(255, 140, 66, 0.1);
  z-index: 1000;
}

.navbar-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  height: 70px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.logo {
  display: flex;
  align-items: center;
  gap: 10px;
  cursor: pointer;
}

.logo-icon {
  font-size: 28px;
}

.logo-text {
  font-size: 22px;
  font-weight: 700;
  background: linear-gradient(135deg, #ff8c42 0%, #ff6b35 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.nav-menu {
  display: flex;
  gap: 8px;
}

.nav-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 8px 16px;
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.3s ease;
  color: #666;
}

.nav-item:hover {
  background: rgba(255, 140, 66, 0.1);
  color: #ff8c42;
  transform: translateY(-2px);
}

.nav-item.active {
  background: linear-gradient(135deg, #ff8c42 0%, #ff6b35 100%);
  color: white;
  box-shadow: 0 4px 12px rgba(255, 140, 66, 0.3);
}

.nav-icon-wrapper {
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
}

.nav-icon {
  width: 22px;
  height: 22px;
}

.nav-badge {
  position: absolute;
  top: -8px;
  right: -12px;
  background: #ff4757;
  color: white;
  font-size: 10px;
  font-weight: 600;
  padding: 2px 6px;
  border-radius: 10px;
  min-width: 18px;
  text-align: center;
}

.nav-label {
  font-size: 12px;
  margin-top: 4px;
  font-weight: 500;
}

@media (max-width: 768px) {
  .navbar-container {
    height: 60px;
    padding: 0 15px;
  }

  .logo-text {
    font-size: 18px;
  }

  .nav-item {
    padding: 6px 12px;
  }

  .nav-label {
    display: none;
  }
}
</style>
