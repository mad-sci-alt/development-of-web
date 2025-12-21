<template>
  <div class="profile-page">
    <Header />
    <!-- 动态背景层 -->
    <div class="animated-background">
      <canvas ref="canvasRef" class="background-canvas"></canvas>
      <div class="gradient-overlay"></div>
      <div class="particles-container" ref="particlesRef"></div>
      <div class="mouse-trail" ref="mouseTrailRef"></div>
      <div class="wave-layer wave-1"></div>
      <div class="wave-layer wave-2"></div>
      <div class="wave-layer wave-3"></div>
      <div class="glow-effect" :style="glowStyle"></div>
    </div>
    
    <div class="apple-section profile-section">
      <div class="apple-container">
        <h1 class="apple-title">个人中心</h1>
        <div class="profile-content">
          <div class="profile-card apple-card">
            <h2>个人信息</h2>
            <el-form :model="userInfo" label-width="100px" class="profile-form">
              <el-form-item label="用户名">
                <el-input v-model="userInfo.username" disabled />
              </el-form-item>
              <el-form-item label="邮箱">
                <el-input v-model="userInfo.email" />
              </el-form-item>
              <el-form-item label="手机号">
                <el-input v-model="userInfo.phone" />
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="updateProfile">保存</el-button>
              </el-form-item>
            </el-form>
          </div>
        </div>
      </div>
    </div>
    <Footer />
  </div>
</template>

<script>
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { ElMessage } from 'element-plus'
import Header from '../components/Header.vue'
import Footer from '../components/Footer.vue'
import { useStore } from 'vuex'

export default {
  name: 'Profile',
  components: {
    Header,
    Footer
  },
  setup() {
    const store = useStore()
    const userInfo = ref({
      username: '',
      email: '',
      phone: ''
    })
    
    // 背景相关引用
    const canvasRef = ref(null)
    const particlesRef = ref(null)
    const mouseTrailRef = ref(null)
    const mousePos = ref({ x: 0, y: 0 })
    const glowStyle = computed(() => ({
      left: mousePos.value.x + 'px',
      top: mousePos.value.y + 'px'
    }))
    
    let animationId = null
    let particles = []
    let trail = []
    let stars = []
    
    const loadUserInfo = () => {
      const info = store.state.user.userInfo
      if (info) {
        userInfo.value = { ...info }
      }
    }
    
    const updateProfile = () => {
      ElMessage.success('保存成功')
      // 这里应该调用更新接口
    }
    
    // 初始化Canvas粒子系统
    const initCanvas = () => {
      const canvas = canvasRef.value
      if (!canvas) return
      
      const ctx = canvas.getContext('2d')
      canvas.width = window.innerWidth
      canvas.height = window.innerHeight
      
      // 创建粒子
      particles = []
      for (let i = 0; i < 150; i++) {
        particles.push({
          x: Math.random() * canvas.width,
          y: Math.random() * canvas.height,
          radius: Math.random() * 2 + 1,
          vx: (Math.random() - 0.5) * 0.5,
          vy: (Math.random() - 0.5) * 0.5,
          color: `hsl(${Math.random() * 360}, 70%, 60%)`
        })
      }
      
      // 创建星星
      stars = []
      for (let i = 0; i < 100; i++) {
        stars.push({
          x: Math.random() * canvas.width,
          y: Math.random() * canvas.height,
          radius: Math.random() * 1.5 + 0.5,
          opacity: Math.random(),
          twinkleSpeed: Math.random() * 0.02 + 0.01
        })
      }
      
      const animate = () => {
        ctx.clearRect(0, 0, canvas.width, canvas.height)
        
        // 绘制星星
        stars.forEach(star => {
          star.opacity += star.twinkleSpeed
          if (star.opacity > 1 || star.opacity < 0) star.twinkleSpeed *= -1
          ctx.beginPath()
          ctx.arc(star.x, star.y, star.radius, 0, Math.PI * 2)
          ctx.fillStyle = `rgba(255, 255, 255, ${star.opacity})`
          ctx.fill()
        })
        
        // 更新和绘制粒子
        particles.forEach((particle, i) => {
          particle.x += particle.vx
          particle.y += particle.vy
          
          if (particle.x < 0 || particle.x > canvas.width) particle.vx *= -1
          if (particle.y < 0 || particle.y > canvas.height) particle.vy *= -1
          
          // 鼠标吸引效果
          const dx = mousePos.value.x - particle.x
          const dy = mousePos.value.y - particle.y
          const distance = Math.sqrt(dx * dx + dy * dy)
          if (distance < 150) {
            particle.vx += dx * 0.0001
            particle.vy += dy * 0.0001
          }
          
          // 绘制粒子
          ctx.beginPath()
          ctx.arc(particle.x, particle.y, particle.radius, 0, Math.PI * 2)
          ctx.fillStyle = particle.color
          ctx.fill()
          
          // 连接附近的粒子
          particles.slice(i + 1).forEach(other => {
            const dx = other.x - particle.x
            const dy = other.y - particle.y
            const distance = Math.sqrt(dx * dx + dy * dy)
            if (distance < 100) {
              ctx.beginPath()
              ctx.moveTo(particle.x, particle.y)
              ctx.lineTo(other.x, other.y)
              ctx.strokeStyle = `rgba(${Math.random() * 255}, ${Math.random() * 255}, ${Math.random() * 255}, ${0.3 * (1 - distance / 100)})`
              ctx.lineWidth = 0.5
              ctx.stroke()
            }
          })
        })
        
        animationId = requestAnimationFrame(animate)
      }
      
      animate()
      
      // 窗口大小改变时重新调整
      window.addEventListener('resize', () => {
        canvas.width = window.innerWidth
        canvas.height = window.innerHeight
      })
    }
    
    // 创建HTML粒子
    const createParticles = () => {
      const container = particlesRef.value
      if (!container) return
      
      for (let i = 0; i < 50; i++) {
        const particle = document.createElement('div')
        particle.className = 'floating-particle'
        particle.style.left = Math.random() * 100 + '%'
        particle.style.top = Math.random() * 100 + '%'
        particle.style.animationDelay = Math.random() * 5 + 's'
        particle.style.animationDuration = (Math.random() * 10 + 10) + 's'
        container.appendChild(particle)
      }
    }
    
    // 鼠标移动处理
    const handleMouseMove = (e) => {
      mousePos.value = { x: e.clientX, y: e.clientY }
      
      // 创建鼠标轨迹
      const trailDot = document.createElement('div')
      trailDot.className = 'trail-dot'
      trailDot.style.left = e.clientX + 'px'
      trailDot.style.top = e.clientY + 'px'
      mouseTrailRef.value.appendChild(trailDot)
      
      setTimeout(() => {
        if (trailDot.parentNode) {
          trailDot.parentNode.removeChild(trailDot)
        }
      }, 1000)
      
      // 限制轨迹数量
      if (mouseTrailRef.value.children.length > 20) {
        mouseTrailRef.value.removeChild(mouseTrailRef.value.firstChild)
      }
    }
    
    onMounted(() => {
      loadUserInfo()
      initCanvas()
      createParticles()
      window.addEventListener('mousemove', handleMouseMove)
    })
    
    onUnmounted(() => {
      if (animationId) {
        cancelAnimationFrame(animationId)
      }
      window.removeEventListener('mousemove', handleMouseMove)
      window.removeEventListener('resize', () => {})
    })
    
    return {
      userInfo,
      updateProfile,
      canvasRef,
      particlesRef,
      mouseTrailRef,
      glowStyle
    }
  }
}
</script>

<style scoped>
.profile-page {
  min-height: 100vh;
  position: relative;
  overflow: hidden;
}

/* 动态背景层 */
.animated-background {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 0;
  overflow: hidden;
}

.background-canvas {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 1;
}

/* 渐变叠加层 */
.gradient-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(
    135deg,
    rgba(102, 126, 234, 0.1) 0%,
    rgba(118, 75, 162, 0.1) 25%,
    rgba(255, 107, 107, 0.1) 50%,
    rgba(255, 159, 64, 0.1) 75%,
    rgba(102, 126, 234, 0.1) 100%
  );
  background-size: 400% 400%;
  animation: gradientShift 15s ease infinite;
  z-index: 2;
}

@keyframes gradientShift {
  0% { background-position: 0% 50%; }
  50% { background-position: 100% 50%; }
  100% { background-position: 0% 50%; }
}

/* 浮动粒子 */
.particles-container {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 3;
  pointer-events: none;
}

.floating-particle {
  position: absolute;
  width: 4px;
  height: 4px;
  background: radial-gradient(circle, rgba(255, 255, 255, 0.8) 0%, transparent 70%);
  border-radius: 50%;
  animation: float infinite ease-in-out;
  box-shadow: 0 0 10px rgba(255, 255, 255, 0.5);
}

@keyframes float {
  0%, 100% {
    transform: translate(0, 0) scale(1);
    opacity: 0.3;
  }
  25% {
    transform: translate(20px, -30px) scale(1.2);
    opacity: 0.8;
  }
  50% {
    transform: translate(-15px, -50px) scale(0.8);
    opacity: 0.5;
  }
  75% {
    transform: translate(30px, -20px) scale(1.1);
    opacity: 0.7;
  }
}

/* 鼠标轨迹 */
.mouse-trail {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 4;
  pointer-events: none;
}

.trail-dot {
  position: absolute;
  width: 8px;
  height: 8px;
  background: radial-gradient(circle, rgba(0, 113, 227, 0.8) 0%, transparent 70%);
  border-radius: 50%;
  transform: translate(-50%, -50%);
  animation: trailFade 1s ease-out forwards;
  box-shadow: 0 0 15px rgba(0, 113, 227, 0.6);
}

@keyframes trailFade {
  0% {
    opacity: 1;
    transform: translate(-50%, -50%) scale(1);
  }
  100% {
    opacity: 0;
    transform: translate(-50%, -50%) scale(0.3);
  }
}

/* 波浪层 */
.wave-layer {
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 200px;
  background: linear-gradient(
    to top,
    rgba(102, 126, 234, 0.1),
    transparent
  );
  z-index: 2;
  animation: wave 8s ease-in-out infinite;
}

.wave-1 {
  animation-delay: 0s;
  opacity: 0.7;
  clip-path: polygon(0 30%, 100% 20%, 100% 100%, 0 100%);
}

.wave-2 {
  animation-delay: -2s;
  opacity: 0.5;
  clip-path: polygon(0 40%, 100% 30%, 100% 100%, 0 100%);
  animation-duration: 10s;
}

.wave-3 {
  animation-delay: -4s;
  opacity: 0.3;
  clip-path: polygon(0 50%, 100% 40%, 100% 100%, 0 100%);
  animation-duration: 12s;
}

@keyframes wave {
  0%, 100% {
    transform: translateX(0) translateY(0);
  }
  50% {
    transform: translateX(-25px) translateY(-10px);
  }
}

/* 光晕效果 */
.glow-effect {
  position: absolute;
  width: 300px;
  height: 300px;
  background: radial-gradient(
    circle,
    rgba(0, 113, 227, 0.3) 0%,
    rgba(102, 126, 234, 0.2) 30%,
    transparent 70%
  );
  border-radius: 50%;
  transform: translate(-50%, -50%);
  pointer-events: none;
  z-index: 3;
  filter: blur(40px);
  transition: all 0.1s ease-out;
  animation: glowPulse 3s ease-in-out infinite;
}

@keyframes glowPulse {
  0%, 100% {
    transform: translate(-50%, -50%) scale(1);
    opacity: 0.5;
  }
  50% {
    transform: translate(-50%, -50%) scale(1.2);
    opacity: 0.8;
  }
}

/* 内容区域 */
.profile-section {
  position: relative;
  z-index: 10;
  background: rgba(251, 251, 253, 0.7);
  backdrop-filter: blur(10px);
}

.profile-content {
  margin-top: 40px;
  max-width: 600px;
  position: relative;
  z-index: 11;
}

.profile-card {
  padding: 40px;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(20px);
  border: 1px solid rgba(255, 255, 255, 0.3);
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
}

.profile-card h2 {
  font-size: 24px;
  margin-bottom: 30px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.profile-form {
  margin-top: 20px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .glow-effect {
    width: 200px;
    height: 200px;
  }
  
  .wave-layer {
    height: 150px;
  }
}
</style>

