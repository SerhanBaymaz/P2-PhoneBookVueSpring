<template>
  <nav class="side-menu">
    <h2 class="menu-title">📞 PhoneBook</h2>
    <ul class="menu-list">
      <li>
        <router-link to="/entity-management" class="menu-link" active-class="active">
          📋 Entity Management
        </router-link>
      </li>
      <li>
        <router-link to="/web-service-operations" class="menu-link" active-class="active">
          🌐 Web Service Operations
        </router-link>
      </li>
    </ul>
  </nav>
</template>

<style scoped>
.side-menu {
  width: 260px;
  min-height: 100vh;
  background: linear-gradient(180deg, #2c3e50 0%, #1a252f 100%);
  color: white;
  padding: 20px 0;
  box-shadow: 2px 0 10px rgba(0, 0, 0, 0.1);
}

.menu-title {
  text-align: center;
  padding: 20px;
  font-size: 1.5rem;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
  margin-bottom: 20px;
}

.menu-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.menu-link {
  display: block;
  padding: 15px 25px;
  color: rgba(255, 255, 255, 0.8);
  text-decoration: none;
  transition: all 0.3s ease;
  border-left: 4px solid transparent;
}

.menu-link:hover {
  background-color: rgba(255, 255, 255, 0.1);
  color: white;
  border-left-color: #3498db;
}

.menu-link.active {
  background-color: rgba(52, 152, 219, 0.3);
  color: white;
  border-left-color: #3498db;
}
</style>
