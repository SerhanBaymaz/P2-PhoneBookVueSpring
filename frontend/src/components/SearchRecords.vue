<template>
  <div class="search-records">
    <h3>🔍 Search Records</h3>
    <form @submit.prevent="handleSearch" class="search-form">
      <input
        v-model="searchQuery"
        type="text"
        class="search-input"
        placeholder="Search by name, surname, or phone number..."
      />
      <button type="submit" class="btn-search" :disabled="loading">
        {{ loading ? '⏳ Searching...' : '🔍 Search' }}
      </button>
    </form>

    <div v-if="searched" class="results-section">
      <div class="results-header">
        <span class="results-count">
          Found {{ results.length }} result{{ results.length !== 1 ? 's' : '' }}
          <span v-if="lastQuery">for "{{ lastQuery }}"</span>
        </span>
        <button v-if="results.length > 0" @click="clearSearch" class="btn-clear">
          ✕ Clear
        </button>
      </div>

      <div class="table-container" v-if="results.length > 0">
        <table class="records-table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Surname</th>
              <th>Age</th>
              <th>Email</th>
              <th>Phone Number</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="entry in results" :key="entry.id">
              <td>{{ entry.id }}</td>
              <td>{{ entry.name }}</td>
              <td>{{ entry.surname }}</td>
              <td>{{ entry.age || '-' }}</td>
              <td>{{ entry.email || '-' }}</td>
              <td>{{ entry.phoneNumber }}</td>
            </tr>
          </tbody>
        </table>
      </div>
      <p v-else class="no-results">
        😕 No records found matching your search criteria.
      </p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import { phoneBookApi } from '../api/phoneBookApi';
import type { PhoneBookEntry } from '../types/PhoneBookEntry';

const searchQuery = ref('');
const results = ref<PhoneBookEntry[]>([]);
const loading = ref(false);
const searched = ref(false);
const lastQuery = ref('');

const handleSearch = async () => {
  if (!searchQuery.value.trim()) return;

  loading.value = true;
  searched.value = true;
  lastQuery.value = searchQuery.value;

  try {
    const response = await phoneBookApi.searchByQuery(searchQuery.value);
    if (response.success) {
      results.value = response.data || [];
    } else {
      results.value = [];
    }
  } catch (error) {
    console.error('Search failed:', error);
    results.value = [];
  } finally {
    loading.value = false;
  }
};

const clearSearch = () => {
  searchQuery.value = '';
  results.value = [];
  searched.value = false;
  lastQuery.value = '';
};
</script>

<style scoped>
.search-records {
  background: white;
  padding: 25px;
  border-radius: 12px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

h3 {
  margin-bottom: 20px;
  color: #2c3e50;
}

.search-form {
  display: flex;
  gap: 12px;
  margin-bottom: 25px;
}

.search-input {
  flex: 1;
  padding: 14px 16px;
  border: 2px solid #e0e0e0;
  border-radius: 8px;
  font-size: 15px;
  transition: border-color 0.3s, box-shadow 0.3s;
}

.search-input:focus {
  border-color: #9b59b6;
  box-shadow: 0 0 0 3px rgba(155, 89, 182, 0.1);
}

.btn-search {
  padding: 14px 28px;
  background: linear-gradient(135deg, #9b59b6, #8e44ad);
  color: white;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  font-size: 15px;
  font-weight: 600;
  white-space: nowrap;
  transition: transform 0.2s, box-shadow 0.2s;
}

.btn-search:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(155, 89, 182, 0.4);
}

.btn-search:disabled {
  background: #bdc3c7;
  cursor: not-allowed;
}

.results-section {
  margin-top: 10px;
}

.results-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #e0e0e0;
}

.results-count {
  color: #7f8c8d;
  font-size: 14px;
}

.btn-clear {
  padding: 6px 12px;
  background: #f8f9fa;
  border: 1px solid #e0e0e0;
  border-radius: 6px;
  cursor: pointer;
  font-size: 13px;
  color: #7f8c8d;
  transition: all 0.2s;
}

.btn-clear:hover {
  background: #e0e0e0;
  color: #34495e;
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
  background: linear-gradient(135deg, #9b59b6, #8e44ad);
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

.no-results {
  color: #7f8c8d;
  text-align: center;
  padding: 40px 20px;
  font-size: 16px;
}
</style>
