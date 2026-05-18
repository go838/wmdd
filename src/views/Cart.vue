<script setup lang="ts">
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { Plus, Minus, Trash2, ShoppingCart } from 'lucide-vue-next'
import { useCartStore } from '../stores/cart'
import { storeToRefs } from 'pinia'

const router = useRouter()
const cartStore = useCartStore()
const { items, selectedItems, totalPrice, selectedCount } = storeToRefs(cartStore)

const allSelected = computed(() => {
  return items.value.length > 0 && items.value.every(item => item.selected)
})

const toggleSelectAll = () => {
  cartStore.toggleSelectAll(!allSelected.value)
}

const goToCheckout = () => {
  if (selectedItems.value.length === 0) return
  router.push('/order/confirm')
}

const clearSelected = () => {
  if (selectedItems.value.length === 0) return
  cartStore.clearSelected()
}
</script>

<template>
  <div class="cart-page">
    <div class="container">
      <div class="page-header">
        <h1 class="page-title">
          <ShoppingCart class="title-icon" />
          购物车
        </h1>
        <p v-if="items.length > 0" class="item-count">共 {{ items.length }} 件商品</p>
      </div>

      <div v-if="items.length === 0" class="empty-cart">
        <div class="empty-icon">🛒</div>
        <h3 class="empty-title">购物车是空的</h3>
        <p class="empty-desc">快去挑选美味的菜品吧</p>
        <button class="go-shop-btn" @click="router.push('/category')">
          去点餐
        </button>
      </div>

      <div v-else class="cart-content">
        <div class="cart-list">
          <div
            v-for="item in items"
            :key="item.dishId"
            class="cart-item"
            :class="{ selected: item.selected }"
          >
            <div
              class="checkbox"
              :class="{ checked: item.selected }"
              @click="cartStore.toggleSelect(item.dishId)"
            >
              <span v-if="item.selected" class="check-icon">✓</span>
            </div>

            <img :src="item.dish.image" :alt="item.dish.name" class="item-image" />

            <div class="item-info">
              <h3 class="item-name">{{ item.dish.name }}</h3>
              <p class="item-desc">{{ item.dish.description }}</p>
              <div class="item-price">¥{{ item.dish.price }}</div>
            </div>

            <div class="quantity-control">
              <button class="qty-btn" @click="cartStore.removeFromCart(item.dishId)">
                <Minus class="qty-icon" />
              </button>
              <span class="quantity">{{ item.quantity }}</span>
              <button class="qty-btn plus" @click="cartStore.addToCart(item.dish)">
                <Plus class="qty-icon" />
              </button>
            </div>

            <div class="item-subtotal">
              <span class="subtotal-label">小计</span>
              <span class="subtotal-price">¥{{ item.dish.price * item.quantity }}</span>
            </div>

            <button
              class="delete-btn"
              @click="cartStore.deleteFromCart(item.dishId)"
            >
              <Trash2 class="delete-icon" />
            </button>
          </div>
        </div>

        <div class="cart-summary">
          <div class="summary-row select-all">
            <div
              class="checkbox"
              :class="{ checked: allSelected }"
              @click="toggleSelectAll"
            >
              <span v-if="allSelected" class="check-icon">✓</span>
            </div>
            <span class="select-all-text">全选</span>
            <button v-if="selectedCount > 0" class="clear-selected" @click="clearSelected">
              清除已选
            </button>
          </div>

          <div class="summary-divider"></div>

          <div class="summary-row">
            <span class="summary-label">已选商品</span>
            <span class="summary-value">{{ selectedCount }} 件</span>
          </div>

          <div class="summary-row total">
            <span class="summary-label">合计</span>
            <span class="summary-value total-price">¥{{ totalPrice }}</span>
          </div>

          <button
            class="checkout-btn"
            :class="{ disabled: selectedCount === 0 }"
            :disabled="selectedCount === 0"
            @click="goToCheckout"
          >
            去结算
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.cart-page {
  padding: 30px 0 60px;
  min-height: calc(100vh - 70px);
}

.container {
  max-width: 1000px;
  margin: 0 auto;
  padding: 0 20px;
}

.page-header {
  margin-bottom: 30px;
}

.page-title {
  font-size: 28px;
  font-weight: 700;
  color: #333;
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 4px;
}

.title-icon {
  color: #ff8c42;
  width: 28px;
  height: 28px;
}

.item-count {
  font-size: 14px;
  color: #999;
}

.empty-cart {
  text-align: center;
  padding: 80px 20px;
  background: white;
  border-radius: 20px;
}

.empty-icon {
  font-size: 80px;
  margin-bottom: 20px;
}

.empty-title {
  font-size: 20px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
}

.empty-desc {
  font-size: 14px;
  color: #999;
  margin-bottom: 24px;
}

.go-shop-btn {
  background: linear-gradient(135deg, #ff8c42 0%, #ff6b35 100%);
  color: white;
  border: none;
  padding: 12px 32px;
  border-radius: 50px;
  font-size: 15px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 4px 12px rgba(255, 140, 66, 0.3);
}

.go-shop-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(255, 140, 66, 0.4);
}

.cart-content {
  display: flex;
  gap: 24px;
}

.cart-list {
  flex: 1;
  background: white;
  border-radius: 16px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
}

.cart-item {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 16px;
  border-radius: 12px;
  transition: all 0.2s ease;
}

.cart-item:hover {
  background: #fff9f2;
}

.cart-item + .cart-item {
  border-top: 1px solid #f5f5f5;
}

.checkbox {
  width: 22px;
  height: 22px;
  border: 2px solid #ddd;
  border-radius: 6px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.2s ease;
  flex-shrink: 0;
}

.checkbox.checked {
  background: linear-gradient(135deg, #ff8c42 0%, #ff6b35 100%);
  border-color: #ff8c42;
}

.check-icon {
  color: white;
  font-size: 14px;
  font-weight: 700;
}

.item-image {
  width: 80px;
  height: 80px;
  border-radius: 12px;
  object-fit: cover;
  flex-shrink: 0;
}

.item-info {
  flex: 1;
  min-width: 0;
}

.item-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 4px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.item-desc {
  font-size: 13px;
  color: #999;
  margin-bottom: 6px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.item-price {
  font-size: 16px;
  font-weight: 700;
  color: #ff8c42;
}

.quantity-control {
  display: flex;
  align-items: center;
  gap: 12px;
  background: #f9f9f9;
  padding: 6px 12px;
  border-radius: 50px;
}

.qty-btn {
  width: 28px;
  height: 28px;
  border: none;
  border-radius: 50%;
  background: white;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.2s ease;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.06);
}

.qty-btn:hover {
  background: #fff9f2;
}

.qty-btn.plus {
  background: linear-gradient(135deg, #ff8c42 0%, #ff6b35 100%);
}

.qty-btn.plus:hover {
  transform: scale(1.1);
}

.qty-btn.plus .qty-icon {
  color: white;
}

.qty-icon {
  width: 14px;
  height: 14px;
  color: #666;
}

.quantity {
  font-size: 15px;
  font-weight: 600;
  color: #333;
  min-width: 20px;
  text-align: center;
}

.item-subtotal {
  text-align: right;
  min-width: 80px;
}

.subtotal-label {
  display: block;
  font-size: 12px;
  color: #999;
  margin-bottom: 2px;
}

.subtotal-price {
  font-size: 18px;
  font-weight: 700;
  color: #ff4757;
}

.delete-btn {
  width: 32px;
  height: 32px;
  border: none;
  border-radius: 50%;
  background: #fff5f5;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.2s ease;
  flex-shrink: 0;
}

.delete-btn:hover {
  background: #ffe0e0;
}

.delete-icon {
  width: 16px;
  height: 16px;
  color: #ff4757;
}

.cart-summary {
  width: 280px;
  background: white;
  border-radius: 16px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
  height: fit-content;
  position: sticky;
  top: 90px;
}

.summary-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 16px;
}

.summary-row.select-all {
  justify-content: flex-start;
  gap: 10px;
  margin-bottom: 0;
}

.select-all-text {
  font-size: 14px;
  font-weight: 500;
  color: #666;
}

.clear-selected {
  margin-left: auto;
  border: none;
  background: none;
  color: #ff4757;
  font-size: 13px;
  cursor: pointer;
}

.clear-selected:hover {
  text-decoration: underline;
}

.summary-divider {
  height: 1px;
  background: #f0f0f0;
  margin: 16px 0;
}

.summary-label {
  font-size: 14px;
  color: #666;
}

.summary-value {
  font-size: 14px;
  font-weight: 500;
  color: #333;
}

.summary-row.total {
  margin-bottom: 20px;
}

.summary-row.total .summary-label {
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.total-price {
  font-size: 24px;
  font-weight: 700;
  color: #ff4757;
}

.checkout-btn {
  width: 100%;
  background: linear-gradient(135deg, #ff8c42 0%, #ff6b35 100%);
  color: white;
  border: none;
  padding: 14px;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 4px 12px rgba(255, 140, 66, 0.3);
}

.checkout-btn:hover:not(.disabled) {
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(255, 140, 66, 0.4);
}

.checkout-btn.disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

@media (max-width: 768px) {
  .cart-page {
    padding: 20px 0 40px;
  }

  .container {
    padding: 0 15px;
  }

  .page-title {
    font-size: 22px;
  }

  .cart-content {
    flex-direction: column;
  }

  .cart-item {
    flex-wrap: wrap;
    gap: 12px;
  }

  .item-image {
    width: 60px;
    height: 60px;
  }

  .item-info {
    width: calc(100% - 130px);
  }

  .item-name {
    font-size: 14px;
  }

  .quantity-control {
    margin-left: 42px;
  }

  .item-subtotal {
    margin-left: auto;
    text-align: right;
  }

  .delete-btn {
    position: absolute;
    right: 20px;
    top: 20px;
  }

  .cart-item {
    position: relative;
    padding-right: 50px;
  }

  .cart-summary {
    width: 100%;
    position: static;
  }
}
</style>
