import request from '../utils/request'
import type { User, Merchant, Dish, CartItem, Order, Address, Delivery, Deliveryman, Complaint, Result } from '../types'

export const userApi = {
  register(phone: string, password: string): Promise<Result<User>> {
    return request.post('/user/register', { phone, password })
  },
  login(phone: string, password: string): Promise<Result<{ user: User; token: string }>> {
    return request.post('/user/login', { phone, password })
  },
  getMe(): Promise<Result<User>> {
    return request.get('/user/me')
  },
  update(user: Partial<User>): Promise<Result<User>> {
    return request.put('/user/update', user)
  }
}

export const merchantApi = {
  apply(merchant: Omit<Merchant, 'id' | 'status' | 'logo' | 'rejectReason' | 'createdAt' | 'updatedAt'>): Promise<Result<Merchant>> {
    return request.post('/merchant/apply', merchant)
  },
  list(): Promise<Result<Merchant[]>> {
    return request.get('/merchant/list')
  },
  pending(): Promise<Result<Merchant[]>> {
    return request.get('/merchant/pending')
  },
  getById(id: number): Promise<Result<Merchant>> {
    return request.get(`/merchant/${id}`)
  },
  audit(id: number, status: number, rejectReason?: string): Promise<Result<Merchant>> {
    return request.post(`/merchant/audit/${id}`, { status, rejectReason })
  },
  update(id: number, merchant: Partial<Merchant>): Promise<Result<Merchant>> {
    return request.put(`/merchant/${id}`, merchant)
  },
  delete(id: number): Promise<Result<void>> {
    return request.delete(`/merchant/${id}`)
  },
  active(): Promise<Result<Merchant[]>> {
    return request.get('/merchant/active')
  }
}

export const dishApi = {
  create(dish: Omit<Dish, 'id' | 'monthlySales' | 'createdAt' | 'updatedAt'>): Promise<Result<Dish>> {
    return request.post('/dish', dish)
  },
  getByMerchant(merchantId: number): Promise<Result<Dish[]>> {
    return request.get(`/dish/merchant/${merchantId}`)
  },
  getByCategory(merchantId: number, category: string): Promise<Result<Dish[]>> {
    return request.get(`/dish/category?merchantId=${merchantId}&category=${category}`)
  },
  search(merchantId: number, keyword: string): Promise<Result<Dish[]>> {
    return request.get(`/dish/search?merchantId=${merchantId}&keyword=${keyword}`)
  },
  getById(id: number): Promise<Result<Dish>> {
    return request.get(`/dish/${id}`)
  },
  update(id: number, dish: Partial<Dish>): Promise<Result<Dish>> {
    return request.put(`/dish/${id}`, dish)
  },
  delete(id: number): Promise<Result<void>> {
    return request.delete(`/dish/${id}`)
  },
  updateStatus(id: number, status: number): Promise<Result<Dish>> {
    return request.put(`/dish/status/${id}`, { status })
  },
  getCategories(merchantId: number): Promise<Result<string[]>> {
    return request.get(`/dish/categories/${merchantId}`)
  }
}

export const cartApi = {
  addItem(merchantId: number, dishId: number, quantity: number): Promise<Result<void>> {
    return request.post('/cart/add', { merchantId, dishId, quantity })
  },
  updateQuantity(dishId: number, quantity: number): Promise<Result<void>> {
    return request.put('/cart/update', { dishId, quantity })
  },
  deleteItem(dishId: number): Promise<Result<void>> {
    return request.delete(`/cart/${dishId}`)
  },
  clearCart(): Promise<Result<void>> {
    return request.delete('/cart/clear')
  },
  getCart(): Promise<Result<CartItem[]>> {
    return request.get('/cart')
  },
  groupByMerchant(): Promise<Result<Record<number, CartItem[]>>> {
    return request.get('/cart/group')
  }
}

export const orderApi = {
  create(merchantId: number, addressId: number, items: { dishId: number; dishName: string; dishImage: string; price: number; quantity: number }[], totalAmount: number, deliveryFee: number): Promise<Result<Order>> {
    return request.post('/order', { merchantId, addressId, items, totalAmount, deliveryFee })
  },
  getById(id: number): Promise<Result<Order>> {
    return request.get(`/order/${id}`)
  },
  getOrderDetail(id: number): Promise<Result<{ order: Order; items: { dishId: number; dishName: string; dishImage: string; price: number; quantity: number }[]; address: Address }>> {
    return request.get(`/order/detail/${id}`)
  },
  getUserOrders(): Promise<Result<Order[]>> {
    return request.get('/order/user')
  },
  getMerchantOrders(merchantId: number): Promise<Result<Order[]>> {
    return request.get(`/order/merchant/${merchantId}`)
  },
  payOrder(id: number, payType: string): Promise<Result<Order>> {
    return request.post(`/order/pay/${id}`, { payType })
  },
  acceptOrder(id: number): Promise<Result<Order>> {
    return request.post(`/order/accept/${id}`)
  },
  rejectOrder(id: number): Promise<Result<Order>> {
    return request.post(`/order/reject/${id}`)
  },
  cancelOrder(id: number): Promise<Result<Order>> {
    return request.post(`/order/cancel/${id}`)
  },
  applyRefund(id: number, reason: string): Promise<Result<Order>> {
    return request.post(`/order/refund/${id}`, { reason })
  }
}

export const addressApi = {
  create(address: Omit<Address, 'id' | 'createdAt' | 'updatedAt'>): Promise<Result<Address>> {
    return request.post('/address', address)
  },
  getByUser(): Promise<Result<Address[]>> {
    return request.get('/address')
  },
  getById(id: number): Promise<Result<Address>> {
    return request.get(`/address/${id}`)
  },
  update(id: number, address: Partial<Address>): Promise<Result<Address>> {
    return request.put(`/address/${id}`, address)
  },
  delete(id: number): Promise<Result<void>> {
    return request.delete(`/address/${id}`)
  },
  setDefault(addressId: number): Promise<Result<Address>> {
    return request.post(`/address/default/${addressId}`)
  }
}

export const deliveryApi = {
  create(orderId: number, deliverymanId: number): Promise<Result<Delivery>> {
    return request.post('/delivery', { orderId, deliverymanId })
  },
  getById(id: number): Promise<Result<Delivery>> {
    return request.get(`/delivery/${id}`)
  },
  getByOrderId(orderId: number): Promise<Result<Delivery>> {
    return request.get(`/delivery/order/${orderId}`)
  },
  getByDeliveryman(deliverymanId: number): Promise<Result<Delivery[]>> {
    return request.get(`/delivery/deliveryman/${deliverymanId}`)
  },
  updateStatus(id: number, status: string): Promise<Result<Delivery>> {
    return request.put(`/delivery/status/${id}`, { status })
  },
  assignDeliveryman(orderId: number, deliverymanId: number): Promise<Result<Delivery>> {
    return request.post('/delivery/assign', { orderId, deliverymanId })
  }
}

export const complaintApi = {
  create(orderId: number, content: string): Promise<Result<Complaint>> {
    return request.post('/complaint', { orderId, content })
  },
  getAll(): Promise<Result<Complaint[]>> {
    return request.get('/complaint/all')
  },
  getByUser(): Promise<Result<Complaint[]>> {
    return request.get('/complaint')
  },
  getById(id: number): Promise<Result<Complaint>> {
    return request.get(`/complaint/${id}`)
  },
  reply(id: number, reply: string): Promise<Result<Complaint>> {
    return request.post(`/complaint/reply/${id}`, { reply })
  }
}

export const deliverymanApi = {
  create(deliveryman: Omit<Deliveryman, 'id' | 'createdAt' | 'updatedAt'>): Promise<Result<Deliveryman>> {
    return request.post('/deliveryman', deliveryman)
  },
  list(): Promise<Result<Deliveryman[]>> {
    return request.get('/deliveryman')
  },
  getById(id: number): Promise<Result<Deliveryman>> {
    return request.get(`/deliveryman/${id}`)
  },
  update(id: number, deliveryman: Partial<Deliveryman>): Promise<Result<Deliveryman>> {
    return request.put(`/deliveryman/${id}`, deliveryman)
  },
  delete(id: number): Promise<Result<void>> {
    return request.delete(`/deliveryman/${id}`)
  },
  updateStatus(id: number, status: number): Promise<Result<Deliveryman>> {
    return request.put(`/deliveryman/status/${id}`, { status })
  }
}

export const statisticsApi = {
  getMerchantStatistics(merchantId: number, period: string = 'month'): Promise<Result<Record<string, any>>> {
    return request.get(`/statistics/merchant/${merchantId}?period=${period}`)
  },
  getPlatformStatistics(period: string = 'month'): Promise<Result<Record<string, any>>> {
    return request.get(`/statistics/platform?period=${period}`)
  },
  getMerchantRanking(period: string = 'month'): Promise<Result<Record<string, any>[]>> {
    return request.get(`/statistics/merchant/ranking?period=${period}`)
  },
  getDishRanking(merchantId: number, period: string = 'month'): Promise<Result<Record<string, any>[]>> {
    return request.get(`/statistics/dish/ranking/${merchantId}?period=${period}`)
  },
  getUserActivity(period: string = 'month'): Promise<Result<Record<string, any>>> {
    return request.get(`/statistics/user/activity?period=${period}`)
  }
}