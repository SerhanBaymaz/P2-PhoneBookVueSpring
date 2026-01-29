<template>
  <div class="webservice-operations">
    <h1>🌐 Web Service Operations</h1>
    <p class="description">Test and interact with the PhoneBook REST API endpoints.</p>

    <div class="info-card">
      <h3>📡 API Endpoints</h3>
      <div class="endpoints-grid">
        <div class="endpoint">
          <span class="method post">POST</span>
          <code>/api/entity/add</code>
          <span class="desc">Add a new record</span>
        </div>
        <div class="endpoint">
          <span class="method get">GET</span>
          <code>/api/entity/list</code>
          <span class="desc">List all records</span>
        </div>
        <div class="endpoint">
          <span class="method get">GET</span>
          <code>/api/entity/search/{name}</code>
          <span class="desc">Search by name</span>
        </div>
        <div class="endpoint">
          <span class="method get">GET</span>
          <code>/api/entity/search?query=</code>
          <span class="desc">Search by query</span>
        </div>
        <div class="endpoint">
          <span class="method delete">DELETE</span>
          <code>/api/entity/delete/{name}</code>
          <span class="desc">Delete by name</span>
        </div>
        <div class="endpoint">
          <span class="method delete">DELETE</span>
          <code>/api/entity/delete/phone/{phone}</code>
          <span class="desc">Delete by phone</span>
        </div>
      </div>
    </div>

    <div class="operations-grid">
      <div class="operation-section">
        <AddRecord @record-added="refreshList" />
      </div>
      <div class="operation-section">
        <DeleteRecord @record-deleted="refreshList" />
      </div>
    </div>

    <div class="full-width-section">
      <SearchRecords />
    </div>

    <div class="full-width-section">
      <ListRecords ref="listRef" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import AddRecord from '../components/AddRecord.vue';
import DeleteRecord from '../components/DeleteRecord.vue';
import ListRecords from '../components/ListRecords.vue';
import SearchRecords from '../components/SearchRecords.vue';

const listRef = ref<InstanceType<typeof ListRecords> | null>(null);

const refreshList = () => {
  if (listRef.value) {
    listRef.value.fetchRecords();
  }
};
</script>

<style scoped>
.webservice-operations {
  max-width: 1200px;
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

.info-card {
  background: white;
  padding: 25px;
  border-radius: 12px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  margin-bottom: 25px;
}

.info-card h3 {
  color: #2c3e50;
  margin-bottom: 20px;
}

.endpoints-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 12px;
}

.endpoint {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 15px;
  background: #f8f9fa;
  border-radius: 8px;
  border: 1px solid #e0e0e0;
}

.method {
  padding: 4px 10px;
  border-radius: 4px;
  font-size: 11px;
  font-weight: 700;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.method.get {
  background-color: #d4edda;
  color: #155724;
}

.method.post {
  background-color: #cce5ff;
  color: #004085;
}

.method.delete {
  background-color: #f8d7da;
  color: #721c24;
}

.endpoint code {
  font-family: 'Consolas', 'Monaco', monospace;
  font-size: 13px;
  color: #2c3e50;
  flex: 1;
}

.endpoint .desc {
  font-size: 12px;
  color: #7f8c8d;
}

.operations-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 25px;
  margin-bottom: 25px;
}

.operation-section {
  min-width: 0;
}

.full-width-section {
  margin-bottom: 25px;
}

@media (max-width: 850px) {
  .operations-grid {
    grid-template-columns: 1fr;
  }
  
  .endpoints-grid {
    grid-template-columns: 1fr;
  }
}
</style>
