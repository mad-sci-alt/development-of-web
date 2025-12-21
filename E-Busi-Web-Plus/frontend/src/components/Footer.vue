<template>
  <footer class="footer">
    <div class="footer-container">
      <div class="footer-content">
        <div class="footer-section">
          <h3 class="footer-title">关于我们</h3>
          <p class="footer-text">E-Busi-Web-Plus 是一个现代化的电商平台，致力于为用户提供优质的购物体验。</p>
        </div>
        
        <div class="footer-section">
          <h3 class="footer-title">联系方式</h3>
          <div class="footer-contact">
            <p class="footer-text">
              <strong>站主：</strong>张书航
            </p>
            <p class="footer-text">
              <strong>联系邮箱：</strong>
              <a href="mailto:zsh421023@gmail.com" class="footer-link">zsh421023@gmail.com</a>
            </p>
          </div>
        </div>
        
        <div class="footer-section">
          <h3 class="footer-title">快速链接</h3>
          <ul class="footer-links">
            <li><router-link to="/" class="footer-link">首页</router-link></li>
            <li><router-link to="/products" class="footer-link">商品列表</router-link></li>
            <li v-if="isAuthenticated"><router-link to="/cart" class="footer-link">购物车</router-link></li>
            <li v-if="isAuthenticated"><router-link to="/favorites" class="footer-link">我的收藏</router-link></li>
            <li v-if="isAuthenticated"><router-link to="/orders" class="footer-link">我的订单</router-link></li>
          </ul>
        </div>
        
        <div class="footer-section">
          <h3 class="footer-title">服务支持</h3>
          <ul class="footer-links">
            <li><a href="#" class="footer-link" @click.prevent>购物指南</a></li>
            <li><a href="#" class="footer-link" @click.prevent>配送说明</a></li>
            <li><a href="#" class="footer-link" @click.prevent>退换货政策</a></li>
            <li><a href="#" class="footer-link" @click.prevent>常见问题</a></li>
          </ul>
        </div>
      </div>
      
      <div class="footer-bottom">
        <div class="footer-copyright">
          <p>&copy; {{ currentYear }} E-Busi-Web-Plus. All rights reserved.</p>
          <p class="footer-credit">站主：张书航 | 联系邮箱：<a href="mailto:zsh421023@gmail.com" class="footer-link">zsh421023@gmail.com</a></p>
        </div>
      </div>
    </div>
  </footer>
</template>

<script>
import { computed } from 'vue'
import { useStore } from 'vuex'

export default {
  name: 'Footer',
  setup() {
    const store = useStore()
    const currentYear = new Date().getFullYear()
    
    const isAuthenticated = computed(() => {
      return !!store.state.user.token
    })
    
    return {
      currentYear,
      isAuthenticated
    }
  }
}
</script>

<style scoped>
.footer {
  background: #1d1d1f;
  color: #f5f5f7;
  padding: 60px 0 20px;
  margin-top: 80px;
}

.footer-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.footer-content {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 40px;
  margin-bottom: 40px;
}

.footer-section {
  min-width: 0;
}

.footer-title {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 16px;
  color: #f5f5f7;
}

.footer-text {
  font-size: 14px;
  line-height: 1.6;
  color: #86868b;
  margin-bottom: 8px;
}

.footer-contact {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.footer-links {
  list-style: none;
  padding: 0;
  margin: 0;
}

.footer-links li {
  margin-bottom: 10px;
}

.footer-link {
  color: #86868b;
  text-decoration: none;
  font-size: 14px;
  transition: color 0.3s;
}

.footer-link:hover {
  color: #0071e3;
  text-decoration: underline;
}

.footer-bottom {
  border-top: 1px solid #424245;
  padding-top: 20px;
  margin-top: 40px;
}

.footer-copyright {
  text-align: center;
  color: #86868b;
  font-size: 13px;
}

.footer-copyright p {
  margin: 8px 0;
}

.footer-credit {
  margin-top: 12px;
  font-size: 12px;
}

@media (max-width: 768px) {
  .footer {
    padding: 40px 0 20px;
  }
  
  .footer-content {
    grid-template-columns: 1fr;
    gap: 30px;
  }
  
  .footer-copyright {
    text-align: left;
  }
}
</style>

