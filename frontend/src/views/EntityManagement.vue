<template>
  <div class="entity-management">
    <h1>📋 Entity Management</h1>
    <p class="description">Manage your phone book entries - add, delete, list, and search records.</p>

    <div class="tabs">
      <button
        v-for="tab in tabs"
        :key="tab.id"
        :class="['tab-btn', { active: activeTab === tab.id }]"
        @click="activeTab = tab.id"
      >
        {{ tab.label }}
      </button>
    </div>

    <div class="tab-content">
      <AddRecord v-if="activeTab === 'add'" @record-added="refreshList" />
      <DeleteRecord v-if="activeTab === 'delete'" @record-deleted="refreshList" />
      <ListRecords v-if="activeTab === 'list'" ref="listRef" />
      <SearchRecords v-if="activeTab === 'search'" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import AddRecord from '../components/AddRecord.vue';
import DeleteRecord from '../components/DeleteRecord.vue';
import ListRecords from '../components/ListRecords.vue';
import SearchRecords from '../components/SearchRecords.vue';

const tabs = [
  { id: 'add', label: '➕ Add Record' },
  { id: 'delete', label: '🗑️ Delete Record' },
  { id: 'list', label: '📋 List Records' },
  { id: 'search', label: '🔍 Search Records' },
];

const activeTab = ref('add');
const listRef = ref<InstanceType<typeof ListRecords> | null>(null);

const refreshList = () => {
  if (listRef.value) {
    listRef.value.fetchRecords();
  }
};
</script>

<style scoped>
.entity-management {
  max-width: 950px;
  margin: 0 auto;
}

h1 {
  color: #2c3e50;
  margin-bottom: 8px;
  font-size: 2rem;
}

.description {
  color: #7f8c8d;
  margin-bottom: 25px;
  font-size: 15px;
}

.tabs {
  display: flex;
  gap: 10px;
  margin-bottom: 25px;
  flex-wrap: wrap;
  background: white;
  padding: 10px;
  border-radius: 12px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
}

.tab-btn {
  padding: 12px 24px;
  border: 2px solid #e0e0e0;
  background-color: white;
  border-radius: 8px;
  cursor: pointer;
  font-size: 14px;
  font-weight: 500;
  color: #7f8c8d;
  transition: all 0.3s ease;
}

.tab-btn:hover {
  border-color: #3498db;
  color: #3498db;
}

.tab-btn.active {
  background: linear-gradient(135deg, #3498db, #2980b9);
  color: white;
  border-color: #3498db;
}

.tab-content {
  margin-top: 10px;
}
</style>
