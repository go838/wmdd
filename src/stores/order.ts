import { defineStore } from 'pinia'
import { ref } from 'vue'
import type { Order, Address, CartItem } from '../types'
import { storage } from '../utils/storage'
import { defaultAddress } from '../api/mock'

export const useOrderStore = defineStore('order', () => {
  const orders = ref<Order[]>(storage.getOrders())
  const address = ref<Address>(storage.getAddress() || defaultAddress)

  const createOrder = (items: CartItem[], remark: string) => {
    const totalPrice = items.reduce((sum, item) => sum + item.dish.price * item.quantity, 0)
    const order: Order = {
      id: Date.now().toString(),
      items,
      totalPrice,
      address: `${address.value.name} ${address.value.phone} ${address.value.detail}`,
      remark,
      status: 'pending',
      createTime: new Date().toISOString()
    }
    orders.value.unshift(order)
    saveOrders()
    return order
  }

  const updateOrderStatus = (orderId: string, status: Order['status']) => {
    const order = orders.value.find(o => o.id === orderId)
    if (order) {
      order.status = status
      saveOrders()
    }
  }

  const saveOrders = () => {
    storage.setOrders(orders.value)
  }

  const updateAddress = (newAddress: Address) => {
    address.value = newAddress
    storage.setAddress(newAddress)
  }

  return {
    orders,
    address,
    createOrder,
    updateOrderStatus,
    updateAddress
  }
})
