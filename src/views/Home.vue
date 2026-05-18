<script setup lang="ts">
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { useRouter } from 'vue-router'
import { Search, ChevronRight, Flame } from 'lucide-vue-next'
import DishCard from '../components/DishCard.vue'
import { dishes, categories } from '../api/mock'
import type { Dish } from '../types'

const router = useRouter()
const searchKeyword = ref('')
const currentSlide = ref(0)
const autoPlayTimer = ref<number | null>(null)

const banners = [
  {
    image: '/images/banner-1.svg',
    title: '新用户专享',
    subtitle: '首单立减20元'
  },
  {
    image: '/images/banner-2.svg',
    title: '限时特惠',
    subtitle: '热门菜品8折起'
  },
  {
    image: '/images/banner-3.svg',
    title: '新品上市',
    subtitle: '尝鲜体验价'
  }
]

const hotDishes = computed(() => dishes.filter(d => d.isHot).slice(0, 4))

const categoryDishes = computed(() => {
  return categories.slice(1, 5).map(cat => ({
    category: cat,
    dishes: dishes.filter(d => d.categoryId === cat.id).slice(0, 3)
  }))
})

const filteredDishes = computed(() => {
  if (!searchKeyword.value) return []
  return dishes.filter(d =>
    d.name.includes(searchKeyword.value) ||
    d.description.includes(searchKeyword.value)
  )
})

const goToCategory = (categoryId?: number) => {
  router.push({
    path: '/category',
    query: categoryId ? { id: categoryId } : {}
  })
}

const nextSlide = () => {
  currentSlide.value = (currentSlide.value + 1) % banners.length
}

const prevSlide = () => {
  currentSlide.value = (currentSlide.value - 1 + banners.length) % banners.length
}

const goToSlide = (index: number) => {
  currentSlide.value = index
}

onMounted(() => {
  autoPlayTimer.value = window.setInterval(nextSlide, 5000)
})

onUnmounted(() => {
  if (autoPlayTimer.value) {
    clearInterval(autoPlayTimer.value)
  }
})
</script>

<template>
  <div class="home">
    <div class="container">
      <div class="search-section">
        <div class="search-box">
          <Search class="search-icon" />
          <input
            v-model="searchKeyword"
            type="text"
            placeholder="搜索菜品..."
            class="search-input"
          />
        </div>
        <div v-if="searchKeyword" class="search-results">
          <div v-if="filteredDishes.length === 0" class="no-results">
            未找到相关菜品
          </div>
          <div class="results-grid">
            <DishCard v-for="dish in filteredDishes" :key="dish.id" :dish="dish" />
          </div>
        </div>
      </div>

      <div class="banner-section">
        <div class="banner-wrapper">
          <div
            class="banner-slide"
            :style="{ transform: `translateX(-${currentSlide * 100}%)` }"
          >
            <div
              v-for="(banner, index) in banners"
              :key="index"
              class="banner-item"
            >
              <img :src="banner.image" :alt="banner.title" class="banner-image" />
              <div class="banner-content">
                <h2 class="banner-title">{{ banner.title }}</h2>
                <p class="banner-subtitle">{{ banner.subtitle }}</p>
              </div>
            </div>
          </div>
          <div class="banner-dots">
            <span
              v-for="(_, index) in banners"
              :key="index"
              class="dot"
              :class="{ active: currentSlide === index }"
              @click="goToSlide(index)"
            />
          </div>
        </div>
      </div>

      <div class="category-section">
        <div class="section-header">
          <h3 class="section-title">菜品分类</h3>
          <div class="see-all" @click="goToCategory()">
            查看全部 <ChevronRight class="see-all-icon" />
          </div>
        </div>
        <div class="category-grid">
          <div
            v-for="cat in categories"
            :key="cat.id"
            class="category-item"
            @click="goToCategory(cat.id)"
          >
            <span class="category-icon">{{ cat.icon }}</span>
            <span class="category-name">{{ cat.name }}</span>
          </div>
        </div>
      </div>

      <div class="hot-section">
        <div class="section-header">
          <h3 class="section-title">
            <Flame class="title-icon" />
            热门推荐
          </h3>
        </div>
        <div class="dishes-grid">
          <DishCard v-for="dish in hotDishes" :key="dish.id" :dish="dish" />
        </div>
      </div>

      <div
        v-for="item in categoryDishes"
        :key="item.category.id"
        class="category-dishes-section"
      >
        <div class="section-header">
          <h3 class="section-title">
            <span class="category-icon-inline">{{ item.category.icon }}</span>
            {{ item.category.name }}
          </h3>
          <div class="see-all" @click="goToCategory(item.category.id)">
            更多 <ChevronRight class="see-all-icon" />
          </div>
        </div>
        <div class="dishes-grid">
          <DishCard v-for="dish in item.dishes" :key="dish.id" :dish="dish" />
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.home {
  padding: 20px 0 40px;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.search-section {
  margin-bottom: 24px;
}

.search-box {
  display: flex;
  align-items: center;
  background: white;
  border-radius: 50px;
  padding: 12px 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
  gap: 12px;
}

.search-icon {
  width: 20px;
  height: 20px;
  color: #999;
  flex-shrink: 0;
}

.search-input {
  flex: 1;
  border: none;
  outline: none;
  font-size: 15px;
  color: #333;
  background: transparent;
}

.search-input::placeholder {
  color: #ccc;
}

.search-results {
  margin-top: 16px;
}

.no-results {
  text-align: center;
  padding: 40px;
  color: #999;
}

.results-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));
  gap: 20px;
}

.banner-section {
  margin-bottom: 32px;
}

.banner-wrapper {
  position: relative;
  border-radius: 20px;
  overflow: hidden;
  height: 280px;
}

.banner-slide {
  display: flex;
  height: 100%;
  transition: transform 0.5s ease;
}

.banner-item {
  min-width: 100%;
  height: 100%;
  position: relative;
}

.banner-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.banner-content {
  position: absolute;
  left: 40px;
  top: 50%;
  transform: translateY(-50%);
  color: white;
  text-shadow: 0 2px 8px rgba(0, 0, 0, 0.3);
}

.banner-title {
  font-size: 36px;
  font-weight: 700;
  margin-bottom: 8px;
}

.banner-subtitle {
  font-size: 18px;
  opacity: 0.95;
}

.banner-dots {
  position: absolute;
  bottom: 20px;
  left: 50%;
  transform: translateX(-50%);
  display: flex;
  gap: 8px;
}

.dot {
  width: 10px;
  height: 10px;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.5);
  cursor: pointer;
  transition: all 0.3s ease;
}

.dot.active {
  background: white;
  width: 24px;
  border-radius: 5px;
}

.section-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 20px;
}

.section-title {
  font-size: 22px;
  font-weight: 700;
  color: #333;
  display: flex;
  align-items: center;
  gap: 8px;
}

.title-icon {
  color: #ff4757;
  width: 24px;
  height: 24px;
}

.category-icon-inline {
  font-size: 20px;
}

.see-all {
  display: flex;
  align-items: center;
  gap: 4px;
  color: #ff8c42;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.see-all:hover {
  color: #ff6b35;
}

.see-all-icon {
  width: 16px;
  height: 16px;
}

.category-section {
  margin-bottom: 32px;
}

.category-grid {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  gap: 16px;
}

.category-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 20px 12px;
  background: white;
  border-radius: 16px;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
}

.category-item:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 20px rgba(255, 140, 66, 0.15);
  background: linear-gradient(135deg, #fff9f2 0%, #ffffff 100%);
}

.category-icon {
  font-size: 32px;
  margin-bottom: 8px;
}

.category-name {
  font-size: 14px;
  font-weight: 500;
  color: #666;
}

.hot-section,
.category-dishes-section {
  margin-bottom: 32px;
}

.dishes-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

@media (max-width: 1024px) {
  .dishes-grid {
    grid-template-columns: repeat(3, 1fr);
  }

  .category-grid {
    grid-template-columns: repeat(4, 1fr);
  }
}

@media (max-width: 768px) {
  .container {
    padding: 0 15px;
  }

  .banner-wrapper {
    height: 200px;
  }

  .banner-content {
    left: 20px;
  }

  .banner-title {
    font-size: 24px;
  }

  .banner-subtitle {
    font-size: 14px;
  }

  .dishes-grid {
    grid-template-columns: repeat(2, 1fr);
    gap: 15px;
  }

  .category-grid {
    grid-template-columns: repeat(4, 1fr);
    gap: 12px;
  }

  .category-item {
    padding: 16px 8px;
  }

  .category-icon {
    font-size: 28px;
  }

  .category-name {
    font-size: 12px;
  }

  .section-title {
    font-size: 18px;
  }

  .results-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>
