<template>
  <div class="delete-record">
    <h3>🗑️ Delete Record</h3>
    <div class="delete-options">
      <label class="radio-option">
        <input type="radio" v-model="deleteBy" value="name" />
        <span>Delete by Name</span>
      </label>
      <label class="radio-option">
        <input type="radio" v-model="deleteBy" value="phone" />
        <span>Delete by Phone Number</span>
      </label>
    </div>
    <form @submit.prevent="handleDelete" class="form">
      <div class="form-group">
        <label :for="deleteBy === 'name' ? 'delete-name' : 'delete-phone'">
          {{ deleteBy === 'name' ? 'Name' : 'Phone Number' }}
        </label>
        <input
          :id="deleteBy === 'name' ? 'delete-name' : 'delete-phone'"
          v-model="searchValue"
          :type="deleteBy === 'name' ? 'text' : 'tel'"
          :placeholder="deleteBy === 'name' ? 'Enter name to delete' : 'Enter phone number to delete'"
          required
        />
      </div>
      <button type="submit" class="btn-delete" :disabled="loading">
        {{ loading ? 'Deleting...' : '🗑️ Delete Record' }}
      </button>
    </form>
    <div v-if="message" :class="['message', success ? 'success' : 'error']">
      {{ message }}
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import { phoneBookApi } from '../api/phoneBookApi';

const emit = defineEmits(['recordDeleted']);

const deleteBy = ref<'name' | 'phone'>('name');
const searchValue = ref('');
const loading = ref(false);
const message = ref('');
const success = ref(false);

const handleDelete = async () => {
  if (!searchValue.value.trim()) {
    message.value = 'Please enter a value';
    success.value = false;
    return;
  }

  loading.value = true;
  message.value = '';

  try {
    let response;
    if (deleteBy.value === 'name') {
      response = await phoneBookApi.deleteByName(searchValue.value);
    } else {
      response = await phoneBookApi.deleteByPhone(searchValue.value);
    }

    if (response.success) {
      success.value = true;
      message.value = response.message || 'Record deleted successfully!';
      searchValue.value = '';
      emit('recordDeleted');
    } else {
      success.value = false;
      message.value = response.message || 'Failed to delete record';
    }
  } catch (error: any) {
    success.value = false;
    message.value = error.response?.data?.message || 'An error occurred while deleting the record';
  } finally {
    loading.value = false;
  }
};
</script>

<style scoped>
.delete-record {
  background: white;
  padding: 25px;
  border-radius: 12px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

h3 {
  margin-bottom: 20px;
  color: #2c3e50;
}

.delete-options {
  display: flex;
  gap: 25px;
  margin-bottom: 20px;
}

.radio-option {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 10px 15px;
  border-radius: 8px;
  border: 2px solid #e0e0e0;
  transition: all 0.3s;
}

.radio-option:has(input:checked) {
  border-color: #e74c3c;
  background-color: rgba(231, 76, 60, 0.05);
}

.radio-option input {
  accent-color: #e74c3c;
}

.form {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.form-group label {
  font-weight: 600;
  color: #34495e;
  font-size: 14px;
}

.form-group input {
  padding: 12px;
  border: 2px solid #e0e0e0;
  border-radius: 8px;
  font-size: 14px;
  transition: border-color 0.3s, box-shadow 0.3s;
}

.form-group input:focus {
  border-color: #e74c3c;
  box-shadow: 0 0 0 3px rgba(231, 76, 60, 0.1);
}

.btn-delete {
  padding: 14px;
  background: linear-gradient(135deg, #e74c3c, #c0392b);
  color: white;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  font-size: 16px;
  font-weight: 600;
  transition: transform 0.2s, box-shadow 0.2s;
}

.btn-delete:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(231, 76, 60, 0.4);
}

.btn-delete:disabled {
  background: #bdc3c7;
  cursor: not-allowed;
}

.message {
  margin-top: 15px;
  padding: 12px 16px;
  border-radius: 8px;
  font-weight: 500;
}

.message.success {
  background-color: #d4edda;
  color: #155724;
  border: 1px solid #c3e6cb;
}

.message.error {
  background-color: #f8d7da;
  color: #721c24;
  border: 1px solid #f5c6cb;
}
</style>
