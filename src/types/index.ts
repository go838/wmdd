export interface User {
  id: number
  phone: string
  nickname: string
  avatar: string
  role: string
  status: number
}

export interface Merchant {
  id: number
  name: string
  businessLicense: string
  contactName: string
  contactPhone: string
  address: string
  description: string
  logo: string
  deliveryFee: number
  status: number
  rejectReason: string
}

export interface Dish {
  id: number
  merchantId: number
  name: string
  image: string
  price: number
  category: string
  monthlySales: number
  stock: number
  description: string
  status: number
}

export interface CartItem {
  id: number
  userId: number
  merchantId: number
  dishId: number
  quantity: number
}

export interface Order {
  id: number
  orderNo: string
  userId: number
  merchantId: number
  addressId: number
  totalAmount: number
  deliveryFee: number
  status: string
  payType: string
  payTime: string
  refundReason: string
  refundTime: string
  createdAt: string
  updatedAt: string
}

export interface OrderItem {
  id: number
  orderId: number
  dishId: number
  dishName: string
  dishImage: string
  price: number
  quantity: number
}

export interface Address {
  id: number
  userId: number
  receiverName: string
  receiverPhone: string
  province: string
  city: string
  district: string
  detail: string
  isDefault: number
}

export interface Delivery {
  id: number
  orderId: number
  deliverymanId: number
  status: string
  pickUpTime: string
  deliverTime: string
}

export interface Deliveryman {
  id: number
  name: string
  phone: string
  idCard: string
  status: number
}

export interface Complaint {
  id: number
  userId: number
  orderId: number
  content: string
  status: string
  reply: string
}

export interface Result<T = any> {
  code: number
  message: string
  data: T
}