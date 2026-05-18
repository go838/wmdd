<script setup lang="ts">
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { MapPin, FileText, ChevronRight } from 'lucide-vue-next'
import { useCartStore } from '../stores/cart'
import { useOrderStore } from '../stores/order'
import { storeToRefs } from 'pinia'

const router = useRouter()
const cartStore = useCartStore()
const orderStore = useOrderStore()
const { selectedItems, totalPrice, selectedCount } = storeToRefs(cartStore)
const { address } = storeToRefs(orderStore)

const remark = ref('')
const showAddressForm = ref(false)
const editAddress = ref({ ...address.value })

if (selectedItems.value.length === 0) {
  router.push('/cart')
}

const openAddressForm = () => {
  editAddress.value = { ...address.value }
  showAddressForm.value = true
}

const saveAddress = () => {
  orderStore.updateAddress(editAddress.value)
  showAddressForm.value = false
}

const submitOrder = () => {
  orderStore.createOrder(selectedItems.value, remark.value)
  cartStore.clearSelected()
  router.push('/user')
}
</script>

<template>
  <div class="order-confirm-page">
    <div class="container">
      <div class="page-header">
        <h1 class="page-title">确认订单</h1>
      </div>

      <div class="order-content">
        <div class="order-main">
          <div class="address-section">
            <div class="section-header">
              <MapPin class="section-icon" />
              <span class="section-title">收货地址</span>
            </div>
            <div class="address-card" @click="openAddressForm">
              <div class="address-info">
                <div class="address-contact">
                  <span class="contact-name">{{ address.name }}</span>
                  <span class="contact-phone">{{ address.phone }}</span>
                </div>
                <p class="address-detail">{{ address.detail }}</p>
              </div>
              <ChevronRight class="arrow-icon" />
            </div>
          </div>

          <div class="items-section">
            <div class="section-header">
              <span class="section-icon">🍽️</span>
              <span class="section-title">菜品清单</span>
              <span class="item-count">共 {{ selectedCount }} 件</span>
            </div>
            <div class="items-list">
              <div v-for="item in selectedItems" :key="item.dishId" class="order-item">
                <img :src="item.dish.image" :alt="item.dish.name" class="item-image" />
                <div class="item-info">
                  <h3 class="item-name">{{ item.dish.name }}</h3>
                  <p class="item-price">¥{{ item.dish.price }}</p>
                </div>
                <span class="item-quantity">x{{ item.quantity }}</span>
                <span class="item-subtotal">¥{{ item.dish.price * item.quantity }}</span>
              </div>
            </div>
          </div>

          <div class="remark-section">
            <div class="section-header">
              <FileText class="section-icon" />
              <span class="section-title">订单备注</span>
            </div>
            <textarea
              v-model="remark"
              class="remark-input"
              placeholder="请输入备注信息，如：不要辣、少放盐等..."
            />
          </div>
        </div>

        <div class="order-summary">
          <div class="summary-card">
            <h3 class="summary-title">订单汇总</h3>
            <div class="summary-row">
              <span class="summary-label">菜品总价</span>
              <span class="summary-value">¥{{ totalPrice }}</span>
            </div>
            <div class="summary-row">
              <span class="summary-label">配送费</span>
              <span class="summary-value free">¥0</span>
            </div>
            <div class="summary-divider"></div>
            <div class="summary-row total">
              <span class="summary-label">应付金额</span>
              <span class="summary-value total-price">¥{{ totalPrice }}</span>
            </div>
            <button class="submit-btn" @click="submitOrder">
              提交订单
            </button>
          </div>
        </div>
      </div>
    </div>

    <div v-if="showAddressForm" class="modal-overlay" @click="showAddressForm = false">
      <div class="modal-content" @click.stop>
        <h3 class="modal-title">编辑收货地址</h3>
        <div class="form-group">
          <label class="form-label">收货人</label>
          <input v-model="editAddress.name" type="text" class="form-input" placeholder="请输入收货人姓名" />
        </div>
        <div class="form-group">
          <label class="form-label">联系电话</label>
          <input v-model="editAddress.phone" type="text" class="form-input" placeholder="请输入联系电话" />
        </div>
        <div class="form-group">
          <label class="form-label">详细地址</label>
          <textarea v-model="editAddress.detail" class="form-textarea" placeholder="请输入详细地址" />
        </div>
        <div class="modal-actions">
          <button class="btn cancel-btn" @click="showAddressForm = false">取消</button>
          <button class="btn confirm-btn" @click="saveAddress">保存</button>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.order-confirm-page {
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
}

.order-content {
  display: flex;
  gap: 24px;
}

.order-main {
  flex: 1;
}

.address-section,
.items-section,
.remark-section {
  background: white;
  border-radius: 16px;
  padding: 24px;
  margin-bottom: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
}

.section-header {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 20px;
}

.section-icon {
  width: 20px;
  height: 20px;
  color: #ff8c42;
}

.section-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.item-count {
  margin-left: auto;
  font-size: 14px;
  color: #999;
}

.address-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 16px;
  background: #fff9f2;
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.address-card:hover {
  background: #fff0e5;
}

.address-info {
  flex: 1;
}

.address-contact {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 6px;
}

.contact-name {
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.contact-phone {
  font-size: 14px;
  color: #999;
}

.address-detail {
  font-size: 14px;
  color: #666;
  margin: 0;
}

.arrow-icon {
  width: 20px;
  height: 20px;
  color: #999;
}

.items-list {
  display: flex;
  flex-direction: column;
}

.order-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 0;
  border-bottom: 1px solid #f5f5f5;
}

.order-item:last-child {
  border-bottom: none;
}

.item-image {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  object-fit: cover;
  flex-shrink: 0;
}

.item-info {
  flex: 1;
  min-width: 0;
}

.item-name {
  font-size: 14px;
  color: #333;
  margin-bottom: 4px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.item-price {
  font-size: 14px;
  color: #ff8c42;
}

.item-quantity {
  font-size: 14px;
  color: #666;
}

.item-subtotal {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  min-width: 80px;
  text-align: right;
}

.remark-input {
  width: 100%;
  height: 100px;
  padding: 12px 16px;
  border: 1px solid #eee;
  border-radius: 12px;
  font-size: 14px;
  resize: none;
  outline: none;
  transition: all 0.2s ease;
}

.remark-input:focus {
  border-color: #ff8c42;
  box-shadow: 0 0 0 3px rgba(255, 140, 66, 0.1);
}

.order-summary {
  width: 300px;
  flex-shrink: 0;
}

.summary-card {
  background: white;
  border-radius: 16px;
  padding: 24px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
  position: sticky;
  top: 90px;
}

.summary-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin-bottom: 20px;
}

.summary-row {
  display: flex;
  justify-content: space-between;
  margin-bottom: 12px;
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

.summary-value.free {
  color: #4CAF50;
}

.summary-divider {
  height: 1px;
  background: #f0f0f0;
  margin: 16px 0;
}

.summary-row.total {
  margin-bottom: 20px;
}

.summary-row.total .summary-label {
  font-size: 16px;
  font-weight: 600;
}

.total-price {
  font-size: 24px;
  font-weight: 700;
  color: #ff4757;
}

.submit-btn {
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

.submit-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(255, 140, 66, 0.4);
}

.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.modal-content {
  background: white;
  border-radius: 16px;
  padding: 24px;
  width: 400px;
  max-width: 90%;
}

.modal-title {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin-bottom: 20px;
}

.form-group {
  margin-bottom: 16px;
}

.form-label {
  display: block;
  font-size: 14px;
  color: #666;
  margin-bottom: 8px;
}

.form-input {
  width: 100%;
  padding: 10px 12px;
  border: 1px solid #eee;
  border-radius: 8px;
  font-size: 14px;
  outline: none;
  transition: all 0.2s ease;
}

.form-input:focus {
  border-color: #ff8c42;
  box-shadow: 0 0 0 3px rgba(255, 140, 66, 0.1);
}

.form-textarea {
  width: 100%;
  height: 80px;
  padding: 10px 12px;
  border: 1px solid #eee;
  border-radius: 8px;
  font-size: 14px;
  resize: none;
  outline: none;
  transition: all 0.2s ease;
}

.form-textarea:focus {
  border-color: #ff8c42;
  box-shadow: 0 0 0 3px rgba(255, 140, 66, 0.1);
}

.modal-actions {
  display: flex;
  gap: 12px;
  margin-top: 24px;
}

.btn {
  flex: 1;
  padding: 10px 16px;
  border-radius: 8px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.cancel-btn {
  background: #f5f5f5;
  border: none;
  color: #666;
}

.cancel-btn:hover {
  background: #e8e8e8;
}

.confirm-btn {
  background: linear-gradient(135deg, #ff8c42 0%, #ff6b35 100%);
  border: none;
  color: white;
}

.confirm-btn:hover {
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(255, 140, 66, 0.3);
}

@media (max-width: 768px) {
  .order-content {
    flex-direction: column;
  }

  .order-summary {
    width: 100%;
  }

  .summary-card {
    position: static;
  }
}
</style>
