<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import DishCard from '../components/DishCard.vue'
import { dishes, categories } from '../api/mock'

const route = useRoute()
const activeCategoryId = ref(1)

const filteredDishes = computed(() => {
  if (activeCategoryId.value === 1) {
    return dishes
  }
  return dishes.filter(d => d.categoryId === activeCategoryId.value)
})

const selectCategory = (id: number) => {
  activeCategoryId.value = id
}

onMounted(() => {
  const categoryId = route.query.id as string
  if (categoryId) {
    activeCategoryId.value = parseInt(categoryId)
  }
})
</script>

<template>
  <div class="category-page">
    <div class="container">
      <div class="page-header">
        <h1 class="page-title">菜品菜单</h1>
        <p class="page-subtitle">精选美味，新鲜送达</p>
      </div>

      <div class="content-wrapper">
        <aside class="sidebar">
          <div class="category-list">
            <div
              v-for="cat in categories"
              :key="cat.id"
              class="category-item"
              :class="{ active: activeCategoryId === cat.id }"
              @click="selectCategory(cat.id)"
            >
              <span class="cat-icon">{{ cat.icon }}</span>
              <span class="cat-name">{{ cat.name }}</span>
              <span class="cat-count">
                {{ cat.id === 1 ? dishes.length : dishes.filter(d => d.categoryId === cat.id).length }}
              </span>
            </div>
          </div>
        </aside>

        <main class="main-content">
          <div class="category-header">
            <span class="current-cat-icon">{{ categories.find(c => c.id === activeCategoryId)?.icon }}</span>
            <span class="current-cat-name">{{ categories.find(c => c.id === activeCategoryId)?.name }}</span>
            <span class="dish-count">共 {{ filteredDishes.length }} 道菜品</span>
          </div>

          <div v-if="filteredDishes.length === 0" class="empty-state">
            <div class="empty-icon">🍽️</div>
            <p class="empty-text">该分类暂无菜品</p>
          </div>

          <div v-else class="dishes-grid">
            <DishCard v-for="dish in filteredDishes" :key="dish.id" :dish="dish" />
          </div>
        </main>
      </div>
    </div>
  </div>
</template>

<style scoped>
.category-page {
  padding: 30px 0 60px;
  min-height: calc(100vh - 70px);
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.page-header {
  text-align: center;
  margin-bottom: 40px;
}

.page-title {
  font-size: 32px;
  font-weight: 700;
  color: #333;
  margin-bottom: 8px;
}

.page-subtitle {
  font-size: 16px;
  color: #999;
}

.content-wrapper {
  display: flex;
  gap: 30px;
}

.sidebar {
  width: 240px;
  flex-shrink: 0;
}

.category-list {
  background: white;
  border-radius: 16px;
  padding: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
  position: sticky;
  top: 90px;
}

.category-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 14px 16px;
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.category-item:hover {
  background: #fff9f2;
}

.category-item.active {
  background: linear-gradient(135deg, #ff8c42 0%, #ff6b35 100%);
  color: white;
}

.cat-icon {
  font-size: 22px;
  width: 28px;
  text-align: center;
}

.cat-name {
  flex: 1;
  font-size: 15px;
  font-weight: 500;
}

.cat-count {
  font-size: 13px;
  background: rgba(0, 0, 0, 0.06);
  padding: 2px 8px;
  border-radius: 10px;
}

.category-item.active .cat-count {
  background: rgba(255, 255, 255, 0.3);
}

.main-content {
  flex: 1;
}

.category-header {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 24px;
  padding: 16px 20px;
  background: white;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
}

.current-cat-icon {
  font-size: 24px;
}

.current-cat-name {
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.dish-count {
  margin-left: auto;
  font-size: 14px;
  color: #999;
}

.empty-state {
  text-align: center;
  padding: 80px 20px;
  background: white;
  border-radius: 16px;
}

.empty-icon {
  font-size: 64px;
  margin-bottom: 16px;
}

.empty-text {
  font-size: 16px;
  color: #999;
}

.dishes-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}

@media (max-width: 1024px) {
  .dishes-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .category-page {
    padding: 20px 0 40px;
  }

  .container {
    padding: 0 15px;
  }

  .page-title {
    font-size: 24px;
  }

  .content-wrapper {
    flex-direction: column;
    gap: 20px;
  }

  .sidebar {
    width: 100%;
  }

  .category-list {
    display: flex;
    overflow-x: auto;
    padding: 12px;
    gap: 10px;
    position: static;
  }

  .category-list::-webkit-scrollbar {
    display: none;
  }

  .category-item {
    flex-shrink: 0;
    padding: 10px 14px;
    flex-direction: column;
    gap: 4px;
    min-width: 80px;
  }

  .cat-icon {
    font-size: 24px;
  }

  .cat-name {
    font-size: 12px;
  }

  .cat-count {
    font-size: 11px;
  }

  .dishes-grid {
    grid-template-columns: repeat(2, 1fr);
    gap: 15px;
  }
}
</style>
