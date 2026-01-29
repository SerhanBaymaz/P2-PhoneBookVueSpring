<template>
  <div class="list-records">
    <div class="header">
      <h3>📋 All Records</h3>
      <button @click="fetchRecords" class="btn-refresh" :disabled="loading">
        {{ loading ? '⏳ Loading...' : '🔄 Refresh' }}
      </button>
    </div>
    <div class="table-container">
      <table v-if="entries.length > 0" class="records-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Surname</th>
            <th>Age</th>
            <th>Email</th>
            <th>Phone Number</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="entry in entries" :key="entry.id">
            <td>{{ entry.id }}</td>
            <td>{{ entry.name }}</td>
            <td>{{ entry.surname }}</td>
            <td>{{ entry.age || '-' }}</td>
            <td>{{ entry.email || '-' }}</td>
            <td>{{ entry.phoneNumber }}</td>
            <td>
              <button @click="deleteEntry(entry.id!)" class="btn-delete-row" title="Delete">
                🗑️
              </button>
            </td>
          </tr>
        </tbody>
      </table>
      <p v-else-if="!loading" class="no-records">
        📭 No records found. Add some entries to get started!
      </p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { phoneBookApi } from '../api/phoneBookApi';
import type { PhoneBookEntry } from '../types/PhoneBookEntry';

const entries = ref<PhoneBookEntry[]>([]);
const loading = ref(false);

const fetchRecords = async () => {
  loading.value = true;
  try {
    const response = await phoneBookApi.getAllEntries();
    if (response.success) {
      entries.value = response.data || [];
    }
  } catch (error) {
    console.error('Failed to fetch records:', error);
    entries.value = [];
  } finally {
    loading.value = false;
  }
};

const deleteEntry = async (id: number) => {
  if (!confirm('Are you sure you want to delete this record?')) {
    return;
  }

  try {
    const response = await phoneBookApi.deleteById(id);
    if (response.success) {
      await fetchRecords();
    }
  } catch (error: any) {
    alert(error.response?.data?.message || 'Failed to delete record');
  }
};

// Expose refresh method
defineExpose({ fetchRecords });

onMounted(fetchRecords);
</script>

<style scoped>
.list-records {
  background: white;
  padding: 25px;
  border-radius: 12px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

h3 {
  color: #2c3e50;
  margin: 0;
}

.btn-refresh {
  padding: 10px 20px;
  background: linear-gradient(135deg, #2ecc71, #27ae60);
  color: white;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  font-size: 14px;
  font-weight: 600;
  transition: transform 0.2s, box-shadow 0.2s;
}

.btn-refresh:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(46, 204, 113, 0.4);
}

.btn-refresh:disabled {
  background: #bdc3c7;
  cursor: not-allowed;
}

.table-container {
  overflow-x: auto;
}

.records-table {
  width: 100%;
  border-collapse: collapse;
  border-radius: 8px;
  overflow: hidden;
}

.records-table th,
.records-table td {
  padding: 14px 12px;
  text-align: left;
  border-bottom: 1px solid #e0e0e0;
}

.records-table th {
  background: linear-gradient(135deg, #34495e, #2c3e50);
  color: white;
  font-weight: 600;
  text-transform: uppercase;
  font-size: 12px;
  letter-spacing: 0.5px;
}

.records-table tbody tr {
  transition: background-color 0.2s;
}

.records-table tbody tr:hover {
  background-color: #f8f9fa;
}

.records-table tbody tr:last-child td {
  border-bottom: none;
}

.btn-delete-row {
  background: none;
  border: none;
  cursor: pointer;
  font-size: 18px;
  padding: 5px 10px;
  border-radius: 4px;
  transition: background-color 0.2s;
}

.btn-delete-row:hover {
  background-color: rgba(231, 76, 60, 0.1);
}

.no-records {
  color: #7f8c8d;
  text-align: center;
  padding: 40px 20px;
  font-size: 16px;
}
</style>
