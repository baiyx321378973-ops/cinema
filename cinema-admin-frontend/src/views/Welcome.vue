<!--
 * 欢迎页面
 *
 * @Author: Yuxuan
 * @Date: 2026-2-7
-->
<template>
  <div class="welcome-container">
    <div class="welcome-header">
      <h1>欢迎访问电影院管理后台</h1>
      <p class="welcome-subtitle">管理影院运营，掌控票房数据</p>
    </div>
    
    <div class="dashboard-grid">
      <div class="dashboard-card" @click="navigateTo('/hall')">
        <div class="card-icon hall-icon">
          <i class="iconfont icon-hall"></i>
        </div>
        <h3>影厅管理</h3>
        <p>管理影院影厅信息，包括座位布局和场次安排</p>
      </div>
      
      <div class="dashboard-card" @click="navigateTo('/session')">
        <div class="card-icon session-icon">
          <i class="iconfont icon-session"></i>
        </div>
        <h3>场次管理</h3>
        <p>管理电影场次，包括时间安排和票价设置</p>
      </div>
      
      <div class="dashboard-card" @click="navigateTo('/movie')">
        <div class="card-icon movie-icon">
          <i class="iconfont icon-movie"></i>
        </div>
        <h3>电影管理</h3>
        <p>管理电影信息，包括影片详情和排片安排</p>
      </div>
      
      <div class="dashboard-card" @click="navigateTo('/bill')">
        <div class="card-icon bill-icon">
          <i class="iconfont icon-bill"></i>
        </div>
        <h3>订单管理</h3>
        <p>管理用户订单，包括订单状态和支付记录</p>
      </div>
      
      <div class="dashboard-card" @click="navigateTo('/user')">
        <div class="card-icon user-icon">
          <i class="iconfont icon-user"></i>
        </div>
        <h3>用户管理</h3>
        <p>管理用户信息，包括账号状态和权限设置</p>
      </div>
      
      <div class="dashboard-card" @click="navigateTo('/cinema')">
        <div class="card-icon cinema-icon">
          <i class="iconfont icon-cinema"></i>
        </div>
        <h3>影院管理</h3>
        <p>管理影院信息，包括基本设置和联系方式</p>
      </div>
    </div>
    
    <div class="welcome-footer">
      <p>&copy; 2026 电影院管理系统. 保留所有权利.</p>
    </div>
  </div>
</template>

<script>
export default {
  name: "Welcome",
  methods: {
    navigateTo(path) {
      this.$router.push(path);
    }
  }
};
</script>

<style scoped>
.welcome-container {
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 40px 20px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: flex-start;
  position: relative;
  overflow: hidden;
}

/* 装饰元素 */
.welcome-container::before {
  content: '';
  position: absolute;
  top: -50%;
  left: -50%;
  width: 200%;
  height: 200%;
  background: radial-gradient(circle, rgba(255,255,255,0.1) 1px, transparent 1px);
  background-size: 50px 50px;
  animation: move 20s linear infinite;
  z-index: 0;
}

@keyframes move {
  0% {
    transform: translate(0, 0);
  }
  100% {
    transform: translate(50px, 50px);
  }
}

.welcome-header {
  text-align: center;
  margin-bottom: 60px;
  position: relative;
  z-index: 1;
}

.welcome-header h1 {
  font-size: 36px;
  font-weight: 700;
  color: white;
  margin-bottom: 10px;
  text-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.welcome-subtitle {
  font-size: 18px;
  color: rgba(255, 255, 255, 0.8);
  margin: 0;
}

.dashboard-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 30px;
  width: 100%;
  max-width: 1200px;
  margin-bottom: 60px;
  position: relative;
  z-index: 1;
}

.dashboard-card {
  background: rgba(255, 255, 255, 0.95);
  border-radius: 16px;
  padding: 30px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
  transition: all 0.3s ease;
  cursor: pointer;
  display: flex;
  flex-direction: column;
  align-items: center;
  text-align: center;
}

.dashboard-card:hover {
  transform: translateY(-10px);
  box-shadow: 0 15px 40px rgba(0, 0, 0, 0.15);
}

.card-icon {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 20px;
  font-size: 32px;
  color: white;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
  transition: all 0.3s ease;
}

.card-icon:hover {
  transform: scale(1.1);
}

.hall-icon {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.session-icon {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.movie-icon {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.bill-icon {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
}

.user-icon {
  background: linear-gradient(135deg, #fa709a 0%, #fee140 100%);
}

.cinema-icon {
  background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);
}

.dashboard-card h3 {
  font-size: 20px;
  font-weight: 600;
  color: #333;
  margin-bottom: 10px;
}

.dashboard-card p {
  font-size: 14px;
  color: #666;
  margin: 0;
  line-height: 1.5;
}

.welcome-footer {
  text-align: center;
  color: rgba(255, 255, 255, 0.7);
  font-size: 14px;
  position: relative;
  z-index: 1;
  margin-top: auto;
  padding-top: 20px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .welcome-header h1 {
    font-size: 28px;
  }
  
  .welcome-subtitle {
    font-size: 16px;
  }
  
  .dashboard-grid {
    grid-template-columns: 1fr;
    gap: 20px;
  }
  
  .dashboard-card {
    padding: 20px;
  }
  
  .card-icon {
    width: 60px;
    height: 60px;
    font-size: 24px;
  }
  
  .dashboard-card h3 {
    font-size: 18px;
  }
  
  .dashboard-card p {
    font-size: 13px;
  }
}
</style>
