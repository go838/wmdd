import type { Dish, Category, Address } from '../types'

export const categories: Category[] = [
  { id: 1, name: '热销推荐', icon: '🔥' },
  { id: 2, name: '主食', icon: '🍚' },
  { id: 3, name: '热菜', icon: '🍳' },
  { id: 4, name: '凉菜', icon: '🥗' },
  { id: 5, name: '汤品', icon: '🍲' },
  { id: 6, name: '饮品', icon: '🥤' },
  { id: 7, name: '甜点', icon: '🍰' }
]

export const dishes: Dish[] = [
  {
    id: 1,
    name: '红烧肉',
    price: 58,
    image: '/images/dish-1.svg',
    categoryId: 3,
    description: '肥而不腻，入口即化的经典红烧肉',
    isHot: true
  },
  {
    id: 2,
    name: '宫保鸡丁',
    price: 42,
    image: '/images/dish-2.svg',
    categoryId: 3,
    description: '香辣可口，花生香脆的宫保鸡丁',
    isHot: true
  },
  {
    id: 3,
    name: '麻婆豆腐',
    price: 28,
    image: '/images/dish-3.svg',
    categoryId: 3,
    description: '麻辣鲜香，嫩滑可口的麻婆豆腐',
    isHot: true
  },
  {
    id: 4,
    name: '白米饭',
    price: 3,
    image: '/images/dish-4.svg',
    categoryId: 2,
    description: '香软可口的东北大米',
    isHot: false
  },
  {
    id: 5,
    name: '蛋炒饭',
    price: 18,
    image: '/images/dish-5.svg',
    categoryId: 2,
    description: '粒粒分明，蛋香四溢',
    isHot: false
  },
  {
    id: 6,
    name: '凉皮',
    price: 15,
    image: '/images/dish-6.svg',
    categoryId: 4,
    description: '清爽解腻，酸辣开胃',
    isHot: false
  },
  {
    id: 7,
    name: '拍黄瓜',
    price: 12,
    image: '/images/dish-7.svg',
    categoryId: 4,
    description: '清脆爽口，蒜香浓郁',
    isHot: false
  },
  {
    id: 8,
    name: '番茄蛋汤',
    price: 18,
    image: '/images/dish-8.svg',
    categoryId: 5,
    description: '酸甜可口，营养丰富',
    isHot: false
  },
  {
    id: 9,
    name: '紫菜蛋花汤',
    price: 16,
    image: '/images/dish-9.svg',
    categoryId: 5,
    description: '清淡鲜美，老少皆宜',
    isHot: false
  },
  {
    id: 10,
    name: '可乐',
    price: 6,
    image: '/images/dish-10.svg',
    categoryId: 6,
    description: '冰爽可口的碳酸饮料',
    isHot: false
  },
  {
    id: 11,
    name: '橙汁',
    price: 12,
    image: '/images/dish-11.svg',
    categoryId: 6,
    description: '鲜榨橙汁，维C满满',
    isHot: false
  },
  {
    id: 12,
    name: '提拉米苏',
    price: 32,
    image: '/images/dish-12.svg',
    categoryId: 7,
    description: '意式经典，浓郁咖啡香',
    isHot: true
  },
  {
    id: 13,
    name: '水煮鱼',
    price: 68,
    image: '/images/dish-13.svg',
    categoryId: 3,
    description: '麻辣鲜香，鱼片嫩滑',
    isHot: true
  },
  {
    id: 14,
    name: '糖醋里脊',
    price: 48,
    image: '/images/dish-14.svg',
    categoryId: 3,
    description: '酸甜适中，外酥里嫩',
    isHot: false
  },
  {
    id: 15,
    name: '芒果布丁',
    price: 22,
    image: '/images/dish-15.svg',
    categoryId: 7,
    description: '芒果味浓郁，口感细腻',
    isHot: false
  }
]

export const defaultAddress: Address = {
  id: 1,
  name: '张三',
  phone: '13800138000',
  detail: '北京市朝阳区某某街道123号',
  isDefault: true
}
