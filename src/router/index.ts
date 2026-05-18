import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Home.vue'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('../views/Register.vue')
  },
  {
    path: '/category',
    name: 'Category',
    component: () => import('../views/Category.vue')
  },
  {
    path: '/merchant/:id',
    name: 'MerchantDetail',
    component: () => import('../views/MerchantDetail.vue')
  },
  {
    path: '/cart',
    name: 'Cart',
    component: () => import('../views/Cart.vue')
  },
  {
    path: '/order/confirm',
    name: 'OrderConfirm',
    component: () => import('../views/OrderConfirm.vue')
  },
  {
    path: '/order/list',
    name: 'OrderList',
    component: () => import('../views/OrderList.vue')
  },
  {
    path: '/order/detail/:id',
    name: 'OrderDetail',
    component: () => import('../views/OrderDetail.vue')
  },
  {
    path: '/user',
    name: 'User',
    component: () => import('../views/User.vue')
  },
  {
    path: '/user/address',
    name: 'AddressList',
    component: () => import('../views/AddressList.vue')
  },
  {
    path: '/user/address/edit/:id?',
    name: 'AddressEdit',
    component: () => import('../views/AddressEdit.vue')
  },
  {
    path: '/admin',
    name: 'Admin',
    component: () => import('../views/admin/AdminHome.vue')
  },
  {
    path: '/admin/merchant',
    name: 'AdminMerchant',
    component: () => import('../views/admin/AdminMerchant.vue')
  },
  {
    path: '/admin/merchant/audit',
    name: 'AdminMerchantAudit',
    component: () => import('../views/admin/AdminMerchantAudit.vue')
  },
  {
    path: '/admin/complaint',
    name: 'AdminComplaint',
    component: () => import('../views/admin/AdminComplaint.vue')
  },
  {
    path: '/admin/deliveryman',
    name: 'AdminDeliveryman',
    component: () => import('../views/admin/AdminDeliveryman.vue')
  },
  {
    path: '/admin/statistics',
    name: 'AdminStatistics',
    component: () => import('../views/admin/AdminStatistics.vue')
  },
  {
    path: '/merchant',
    name: 'MerchantHome',
    component: () => import('../views/merchant/MerchantHome.vue')
  },
  {
    path: '/merchant/dish',
    name: 'MerchantDish',
    component: () => import('../views/merchant/MerchantDish.vue')
  },
  {
    path: '/merchant/dish/edit/:id?',
    name: 'MerchantDishEdit',
    component: () => import('../views/merchant/MerchantDishEdit.vue')
  },
  {
    path: '/merchant/order',
    name: 'MerchantOrder',
    component: () => import('../views/merchant/MerchantOrder.vue')
  },
  {
    path: '/merchant/statistics',
    name: 'MerchantStatistics',
    component: () => import('../views/merchant/MerchantStatistics.vue')
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  const user = localStorage.getItem('user') ? JSON.parse(localStorage.getItem('user')!) : null
  
  if (to.path.startsWith('/admin')) {
    if (!token || !user || user.role !== 'ADMIN') {
      next('/login')
      return
    }
  }
  
  if (to.path.startsWith('/merchant')) {
    if (!token || !user || user.role !== 'MERCHANT') {
      next('/login')
      return
    }
  }
  
  if ((to.path === '/login' || to.path === '/register') && token) {
    next('/')
    return
  }
  
  next()
})

export default router