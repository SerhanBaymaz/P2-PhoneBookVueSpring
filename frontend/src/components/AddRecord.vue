<template>
  <div class="add-record">
    <h3>➕ Add New Record</h3>
    <form @submit.prevent="handleSubmit" class="form">
      <div class="form-row">
        <div class="form-group">
          <label for="name">Name *</label>
          <input
            id="name"
            v-model="form.name"
            type="text"
            placeholder="Enter name"
            required
          />
        </div>
        <div class="form-group">
          <label for="surname">Surname *</label>
          <input
            id="surname"
            v-model="form.surname"
            type="text"
            placeholder="Enter surname"
            required
          />
        </div>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label for="age">Age</label>
          <input
            id="age"
            v-model.number="form.age"
            type="number"
            min="1"
            max="150"
            placeholder="Enter age"
          />
        </div>
        <div class="form-group">
          <label for="email">Email</label>
          <input
            id="email"
            v-model="form.email"
            type="email"
            placeholder="Enter email"
          />
        </div>
      </div>
      <div class="form-group full-width">
        <label for="phone">Phone Number *</label>
        <input
          id="phone"
          v-model="form.phoneNumber"
          type="tel"
          placeholder="e.g. +905551234567"
          required
        />
      </div>
      <button type="submit" class="btn-submit" :disabled="loading">
        {{ loading ? 'Adding...' : '➕ Add Record' }}
      </button>
    </form>
    <div v-if="message" :class="['message', success ? 'success' : 'error']">
      {{ message }}
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue';
import { phoneBookApi } from '../api/phoneBookApi';
import type { PhoneBookEntry } from '../types/PhoneBookEntry';

const emit = defineEmits(['recordAdded']);

const form = reactive<PhoneBookEntry>({
  name: '',
  surname: '',
  age: undefined,
  email: '',
  phoneNumber: '',
});

const loading = ref(false);
const message = ref('');
const success = ref(false);

const resetForm = () => {
  form.name = '';
  form.surname = '';
  form.age = undefined;
  form.email = '';
  form.phoneNumber = '';
};

const handleSubmit = async () => {
  loading.value = true;
  message.value = '';

  try {
    const response = await phoneBookApi.addEntry(form);
    if (response.success) {
      success.value = true;
      message.value = response.message || 'Record added successfully!';
      resetForm();
      emit('recordAdded');
    } else {
      success.value = false;
      message.value = response.message || 'Failed to add record';
    }
  } catch (error: any) {
    success.value = false;
    message.value = error.response?.data?.message || 'An error occurred while adding the record';
  } finally {
    loading.value = false;
  }
};
</script>

<style scoped>
.add-record {
  background: white;
  padding: 25px;
  border-radius: 12px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

h3 {
  margin-bottom: 20px;
  color: #2c3e50;
}

.form {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 15px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.form-group.full-width {
  grid-column: 1 / -1;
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
  border-color: #3498db;
  box-shadow: 0 0 0 3px rgba(52, 152, 219, 0.1);
}

.btn-submit {
  padding: 14px;
  background: linear-gradient(135deg, #3498db, #2980b9);
  color: white;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  font-size: 16px;
  font-weight: 600;
  transition: transform 0.2s, box-shadow 0.2s;
  margin-top: 10px;
}

.btn-submit:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(52, 152, 219, 0.4);
}

.btn-submit:disabled {
  background: #bdc3c7;
  cursor: not-allowed;
  transform: none;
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

@media (max-width: 600px) {
  .form-row {
    grid-template-columns: 1fr;
  }
}
</style>
