import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import type { CartItem, Dish } from '../types'
import { storage } from '../utils/storage'

export const useCartStore = defineStore('cart', () => {
  const items = ref<CartItem[]>(storage.getCart())

  const totalCount = computed(() => {
    return items.value.reduce((sum, item) => sum + item.quantity, 0)
  })

  const selectedItems = computed(() => {
    return items.value.filter(item => item.selected)
  })

  const selectedCount = computed(() => {
    return selectedItems.value.reduce((sum, item) => sum + item.quantity, 0)
  })

  const totalPrice = computed(() => {
    return selectedItems.value.reduce((sum, item) => sum + item.dish.price * item.quantity, 0)
  })

  const addToCart = (dish: Dish) => {
    const existingItem = items.value.find(item => item.dishId === dish.id)
    if (existingItem) {
      existingItem.quantity++
    } else {
      items.value.push({
        dishId: dish.id,
        dish,
        quantity: 1,
        selected: true
      })
    }
    saveToStorage()
  }

  const removeFromCart = (dishId: number) => {
    const index = items.value.findIndex(item => item.dishId === dishId)
    if (index > -1) {
      if (items.value[index].quantity > 1) {
        items.value[index].quantity--
      } else {
        items.value.splice(index, 1)
      }
      saveToStorage()
    }
  }

  const deleteFromCart = (dishId: number) => {
    const index = items.value.findIndex(item => item.dishId === dishId)
    if (index > -1) {
      items.value.splice(index, 1)
      saveToStorage()
    }
  }

  const updateQuantity = (dishId: number, quantity: number) => {
    const item = items.value.find(item => item.dishId === dishId)
    if (item) {
      if (quantity <= 0) {
        deleteFromCart(dishId)
      } else {
        item.quantity = quantity
        saveToStorage()
      }
    }
  }

  const toggleSelect = (dishId: number) => {
    const item = items.value.find(item => item.dishId === dishId)
    if (item) {
      item.selected = !item.selected
      saveToStorage()
    }
  }

  const toggleSelectAll = (selected: boolean) => {
    items.value.forEach(item => {
      item.selected = selected
    })
    saveToStorage()
  }

  const clearCart = () => {
    items.value = []
    storage.clearCart()
  }

  const saveToStorage = () => {
    storage.setCart(items.value)
  }

  const clearSelected = () => {
    items.value = items.value.filter(item => !item.selected)
    saveToStorage()
  }

  return {
    items,
    totalCount,
    selectedItems,
    selectedCount,
    totalPrice,
    addToCart,
    removeFromCart,
    deleteFromCart,
    updateQuantity,
    toggleSelect,
    toggleSelectAll,
    clearCart,
    clearSelected
  }
})
