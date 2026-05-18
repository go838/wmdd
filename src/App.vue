<script setup lang="ts">
import NavBar from './components/NavBar.vue'
import CartFloatButton from './components/CartFloatButton.vue'
</script>

<template>
  <div class="app">
    <NavBar />
    <main class="main-content">
      <router-view />
    </main>
    <CartFloatButton />
  </div>
</template>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial,
    sans-serif;
  background: #fff9f2;
  color: #333;
}

.app {
  min-height: 100vh;
}

.main-content {
  padding-top: 70px;
  min-height: calc(100vh - 70px);
}

@media (max-width: 768px) {
  .main-content {
    padding-top: 60px;
  }
}
</style>
