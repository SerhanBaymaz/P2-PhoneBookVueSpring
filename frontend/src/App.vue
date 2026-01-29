<script setup lang="ts">
import SideMenu from './components/SideMenu.vue'
</script>

<template>
  <div class="app-container">
    <SideMenu />
    <main class="main-content">
      <router-view />
    </main>
  </div>
</template>

<style scoped>
.app-container {
  display: flex;
  min-height: 100vh;
}

.main-content {
  flex: 1;
  padding: 30px;
  background-color: #f5f7fa;
  overflow-y: auto;
}
</style>
