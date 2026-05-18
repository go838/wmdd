const CART_KEY = 'food_order_cart'
const ORDER_KEY = 'food_order_orders'
const ADDRESS_KEY = 'food_order_address'

export const storage = {
  getCart() {
    const data = localStorage.getItem(CART_KEY)
    return data ? JSON.parse(data) : []
  },
  setCart(cart: any[]) {
    localStorage.setItem(CART_KEY, JSON.stringify(cart))
  },
  clearCart() {
    localStorage.removeItem(CART_KEY)
  },
  getOrders() {
    const data = localStorage.getItem(ORDER_KEY)
    return data ? JSON.parse(data) : []
  },
  setOrders(orders: any[]) {
    localStorage.setItem(ORDER_KEY, JSON.stringify(orders))
  },
  getAddress() {
    const data = localStorage.getItem(ADDRESS_KEY)
    return data ? JSON.parse(data) : null
  },
  setAddress(address: any) {
    localStorage.setItem(ADDRESS_KEY, JSON.stringify(address))
  }
}
