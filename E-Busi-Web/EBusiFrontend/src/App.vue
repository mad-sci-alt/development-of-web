<script setup>
import { ref, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useStore } from 'vuex'
import { ElMessage } from 'element-plus'
import { apiService } from './services/api'

const router = useRouter()
const route = useRoute()
const store = useStore()
const searchQuery = ref('')

// �����Ƿ��¼
const isLoggedIn = computed(() => store.state.isLogin !== '0')
const username = computed(() => store.state.isLogin)

// ��������
const handleSearch = () => {
  if (searchQuery.value.trim()) {
    router.push(`/?goodsname=${encodeURIComponent(searchQuery.value.trim())}`)``
  } else {
    router.push('/')
  }
}

// �����˳���¼
const handleLogout = async () => {
  try {
    await apiService.user.logout()
    store.commit('changeLogin', '0')
    ElMessage.success('�˳���¼�ɹ�')
    router.push('/')
  } catch (error) {
    console.error('�˳���¼ʧ��:', error)
    ElMessage.error('�˳���¼ʧ��')
  }
}
</script>

<template>
  <div id="app">
    <!-- ������ -->
    <nav class="apple-navbar">
      <div class="navbar-container">
        <a class="navbar-brand" href="/">E-Shop</a>
        <ul class="nav-links">
          <li><router-link to="/" class="nav-link">��ҳ</router-link></li>
        </ul>
        <div class="nav-actions">
          <form class="apple-search" @submit.prevent="handleSearch">
            <input type="search" placeholder="������Ʒ" v-model="searchQuery" autocomplete="off">
            <button type="submit">����</button>
          </form>
          <div v-if="isLoggedIn">
            <router-link to="/cart" class="apple-button apple-button-outline">���ﳵ</router-link>
            <router-link to="/myOrders" class="apple-button apple-button-outline">�ҵĶ���</router-link>
            <span class="welcome-text">��ӭ, {{ username }}</span>
            <button @click="handleLogout" class="apple-button apple-button-outline">�˳�</button>
          </div>
          <div v-else>
            <router-link to="/login" class="apple-button">��¼</router-link>
          </div>
        </div>
      </div>
    </nav>

    <!-- ���������� -->
    <main class="main-content">
      <router-view/>
    </main>

    <!-- ҳ�� -->
    <footer class="apple-footer">
      <div class="apple-footer-content">
        <p>Copyright ? 2025 E-Busi-Web. All rights reserved.</p>
        <p>վ�������麽 | ��ϵ���䣺zsh421023@gmail.com</p>
      </div>
    </footer>
  </div>
</template>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;
  background-color: #f5f5f7;
  color: #1d1d1f;
  line-height: 1.6;
}

#app {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

/* ��������ʽ */
.apple-navbar {
  background-color: #ffffff;
  border-bottom: 1px solid #d2d2d7;
  position: sticky;
  top: 0;
  z-index: 100;
}

.navbar-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 60px;
}

.navbar-brand {
  font-size: 20px;
  font-weight: 600;
  color: #1d1d1f;
  text-decoration: none;
}

.nav-links {
  display: flex;
  list-style: none;
}

.nav-link {
  margin-right: 30px;
  color: #1d1d1f;
  text-decoration: none;
  font-size: 14px;
  font-weight: 500;
}

.nav-link.router-link-active {
  color: #0071e3;
}

.nav-actions {
  display: flex;
  align-items: center;
}

.apple-search {
  display: flex;
  margin-right: 20px;
}

.apple-search input {
  padding: 8px 12px;
  border: 1px solid #d2d2d7;
  border-radius: 4px 0 0 4px;
  font-size: 14px;
  width: 200px;
}

.apple-search button {
  padding: 8px 16px;
  background-color: #0071e3;
  color: white;
  border: none;
  border-radius: 0 4px 4px 0;
  cursor: pointer;
  font-size: 14px;
}

.apple-button {
  padding: 8px 16px;
  border-radius: 4px;
  font-size: 14px;
  font-weight: 500;
  text-decoration: none;
  cursor: pointer;
  margin-left: 10px;
  border: none;
  display: inline-block;
}

.apple-button-outline {
  background-color: transparent;
  color: #0071e3;
  border: 1px solid #0071e3;
}

.apple-button-outline:hover {
  background-color: rgba(0, 113, 227, 0.1);
}

.apple-button {
  background-color: #0071e3;
  color: white;
}

.apple-button:hover {
  background-color: #0077ed;
}

.welcome-text {
  font-size: 14px;
  color: #1d1d1f;
  margin: 0 10px;
}

/* ���������� */
.main-content {
  flex: 1;
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
  width: 100%;
}

/* ҳ����ʽ */
.apple-footer {
  background-color: #f5f5f7;
  border-top: 1px solid #d2d2d7;
  padding: 20px 0;
  margin-top: auto;
}

.apple-footer-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  text-align: center;
  font-size: 12px;
  color: #86868b;
}

.apple-footer-content p {
  margin: 5px 0;
}
</style>