<template>
  <div class="app-container">
    <header class="header" :class="{ 'header-scrolled': scrolled }">
      <div class="header-inner">
        <a href="/welcome" style="text-decoration: none; display: flex; align-items: center;">
          <div class="logo">
            <img src="../assets/homeLogo.jpg" alt="电影院" />
            <span>雷霆影院</span>
          </div>
        </a>
        <el-menu
            :default-active="activeUrl"
            class="nav-menu"
            mode="horizontal"
            :router="true"
            active-text-color="#f5576c"
            text-color="#333">
          <el-menu-item :index="item.path" v-for="item in menuList" :key="item.id">{{item.name}}</el-menu-item>
        </el-menu>
        <div class="searchContainer">
          <el-input 
            v-model="kw" 
            class="searchBar" 
            placeholder="搜索电影"
            @keyup.enter="search"
          >
            <el-button 
              slot="append" 
              icon="iconfont el-icon-search" 
              type="primary" 
              circle 
              @click="search"
            ></el-button>
          </el-input>
        </div>
        <el-dropdown @command="handleCommand" trigger="click">
          <span class="el-dropdown-link">
            <el-avatar :src="url" :size="40">{{url === '' || url === null ? '用户': ''}}</el-avatar>
            <i class="el-icon-arrow-down el-icon--right icon-arrow"></i>
          </span>
          <el-dropdown-menu slot="dropdown">
            <el-dropdown-item command="userMenu" v-if="isToken">
              <i class="el-icon-user"></i> 个人中心
            </el-dropdown-item>
            <el-dropdown-item command="logout" v-if="isToken">
              <i class="el-icon-switch-button"></i> 退出
            </el-dropdown-item>
            <el-dropdown-item command="login" v-if="!isToken">
              <i class="el-icon-connection"></i> 登录
            </el-dropdown-item>
            <el-dropdown-item command="register" v-if="!isToken">
              <i class="el-icon-plus"></i> 注册账号
            </el-dropdown-item>
          </el-dropdown-menu>
        </el-dropdown>
      </div>
    </header>
    <!-- 占位元素，确保头部不会覆盖内容 -->
    <div class="header-placeholder"></div>
    <main class="main">
      <router-view></router-view>
    </main>
    <footer class="footer">
      <div class="footer-content">
        <div class="footer-section">
          <h3>关于我们</h3>
          <p>电影院致力于为观众提供优质的观影体验，拥有最新的影片资源和舒适的观影环境。</p>
        </div>
        <div class="footer-section">
          <h3>快速链接</h3>
          <ul>
            <li><a href="/home">首页</a></li>
            <li><a href="/movie">影片</a></li>
            <li><a href="/rankingList">榜单</a></li>
            <li><a href="/aboutUs">关于</a></li>
          </ul>
        </div>
        <div class="footer-section">
          <h3>联系我们</h3>
          <p>电话：123-4567-8910</p>
          <p>邮箱：info@cinema.com</p>
          <p>地址：北京市朝阳区某某大厦</p>
        </div>
      </div>
      <div class="footer-bottom">
        <p>&copy; 2026 电影院. 保留所有权利.</p>
      </div>
      <el-backtop :right="40" :bottom="40"></el-backtop>
    </footer>
  </div>
</template>

<script>
export default {
  name: "Welcome",
  data() {
    return {
      isToken: '',
      cinemaInfo: '',
      url: '',
      activeUrl: this.$route.path.substring(0, this.$route.path.indexOf('/',1) === -1 ? this.$route.path.length : this.$route.path.indexOf('/',1)),
      menuList: [
        {
          id: 1,
          name: '首页',
          path: '/home'
        },
        {
          id: 2,
          name: '影片',
          path: '/movie'
        },
        {
          id: 3,
          name: '榜单',
          path: '/rankingList'
        },
        {
          id: 4,
          name: '关于',
          path: '/aboutUs'
        }
      ],
      //搜索关键字
      kw: '',
      // 滚动状态
      scrolled: false
    }
  },
  created() {
    this.getCinemaInfo()
    this.isToken = window.sessionStorage.getItem("token")
    if (window.sessionStorage.getItem('loginUser')) {
      const userPicture = JSON.parse(window.sessionStorage.getItem('loginUser')).userPicture
      if (userPicture) {
        const picture = JSON.parse(userPicture)
        if(picture !== null && picture.length > 0) {
          this.url = this.global.base + picture[0]
        }
      }
    }
    // 添加滚动事件监听
    window.addEventListener('scroll', this.handleScroll)
  },
  beforeDestroy() {
    // 移除滚动事件监听
    window.removeEventListener('scroll', this.handleScroll)
  },
  watch: {
    '$route'() {
      this.activeUrl = this.$route.path.substring(0, this.$route.path.indexOf('/',1) === -1 ? this.$route.path.length : this.$route.path.indexOf('/',1))
    }
  },
  methods: {
    async getCinemaInfo(){
      const _this = this
      await axios.get('sysCinema').then(resp => {
        _this.cinemaInfo = resp.data.data
      })
    },
    handleSelect(key, keyPath) {
      console.log(key, keyPath);
    },
    search() {
      let tmp = this.kw
      this.$router.push('/search/searchMovie?kw=' + tmp)
      this.kw = ''
    },
    handleCommand(command) {
      if(command === 'logout') {
        window.sessionStorage.clear();
        return this.$router.push('/login')
      }
      this.$router.push('/' + command)
    },
    toWelcome() {
      this.$router.push('/welcome')
    },
    handleScroll() {
      this.scrolled = window.scrollY > 50
    }
  }
}
</script>

<style scoped>
.app-container {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.header-placeholder {
  height: 80px;
  flex-shrink: 0;
}

.header {
  height: 80px;
  background-color: rgba(255, 255, 255, 0.95);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 1000;
  transition: all 0.3s ease;
}

.header-scrolled {
  background-color: rgba(255, 255, 255, 0.98);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.header-inner {
  width: 85%;
  max-width: 1400px;
  margin: 0 auto;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 100%;
}

.logo {
  display: flex;
  align-items: center;
  gap: 10px;
}

.logo img {
  height: 40px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.logo span {
  font-size: 24px;
  font-weight: 700;
  color: #333;
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}

.nav-menu {
  border-bottom: 0 !important;
  height: 100%;
  flex: 1;
  margin: 0 20px;
  display: flex;
  justify-content: space-around;
  align-items: center;
  gap: 10px;
}

.el-menu-item {
  font-size: 20px;
  font-weight: 600;
  font-family: 'Microsoft YaHei', 'PingFang SC', 'SimHei', sans-serif;
  transition: all 0.3s ease;
  position: relative;
  padding: 15px 20px;
  border-radius: 8px;
  line-height: 1;
  vertical-align: middle;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.1);
  flex: 1;
  text-align: center;
  max-width: 140px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.el-menu-item:hover {
  color: #f5576c !important;
  background-color: rgba(245, 87, 108, 0.1) !important;
  transform: translateY(-2px);
}

.el-menu-item.is-active {
  font-weight: 600;
  color: #f5576c !important;
  background-color: rgba(245, 87, 108, 0.1) !important;
}

.el-menu-item.is-active::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 50%;
  transform: translateX(-50%);
  width: 20px;
  height: 3px;
  background-color: #f5576c;
  border-radius: 3px;
}

.searchContainer {
  flex: 0 0 300px;
}

.searchBar {
  border-radius: 25px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  transition: all 0.3s ease;
}

.searchBar:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.searchBar >>> input {
  border-radius: 25px 0 0 25px;
  height: 40px;
}

.searchBar >>> .el-input-group__append {
  border-radius: 0 25px 25px 0;
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  border: none;
  color: white;
  cursor: pointer;
  transition: all 0.3s ease;
}

.searchBar >>> .el-input-group__append:hover {
  background: linear-gradient(135deg, #f5576c 0%, #f093fb 100%);
}

.el-dropdown-link {
  width: 80px;
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  transition: all 0.3s ease;
  padding: 8px 12px;
  border-radius: 8px;
}

.el-dropdown-link:hover {
  background-color: rgba(0, 0, 0, 0.05);
}

.icon-arrow {
  transition: all 0.2s ease-in-out;
}

.el-dropdown-link:hover .icon-arrow {
  transform: rotate(180deg) scale(1);
}

.main {
  flex: 1;
  min-height: calc(100vh - 180px);
  background-color: rgba(255, 255, 255, 0.9);
  border-radius: 16px;
  margin: 20px auto;
  width: 85%;
  max-width: 1400px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
  padding: 20px;
}

.footer {
  background-color: rgba(255, 255, 255, 0.9);
  padding: 40px 0 20px;
  margin-top: auto;
  border-top: 1px solid #e9ecef;
  border-radius: 16px 16px 0 0;
  margin: 20px auto 0;
  width: 85%;
  max-width: 1400px;
  box-shadow: 0 -4px 20px rgba(0, 0, 0, 0.1);
}

.footer-content {
  width: 90%;
  max-width: 1200px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 40px;
}

.footer-section {
  flex: 1;
  min-width: 250px;
}

.footer-section h3 {
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 15px;
  color: #333;
  position: relative;
  padding-bottom: 8px;
}

.footer-section h3::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 40px;
  height: 3px;
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  border-radius: 3px;
}

.footer-section p {
  color: #666;
  line-height: 1.6;
  margin-bottom: 10px;
}

.footer-section ul {
  list-style: none;
  padding: 0;
  margin: 0;
}

.footer-section ul li {
  margin-bottom: 10px;
}

.footer-section ul li a {
  color: #666;
  text-decoration: none;
  transition: all 0.3s ease;
  display: inline-block;
  position: relative;
  padding-left: 15px;
}

.footer-section ul li a::before {
  content: '→';
  position: absolute;
  left: 0;
  top: 0;
  color: #f5576c;
  transition: all 0.3s ease;
  transform: translateX(-5px);
  opacity: 0;
}

.footer-section ul li a:hover {
  color: #f5576c;
  transform: translateX(5px);
}

.footer-section ul li a:hover::before {
  transform: translateX(0);
  opacity: 1;
}

.footer-bottom {
  width: 90%;
  max-width: 1200px;
  margin: 30px auto 0;
  padding-top: 20px;
  border-top: 1px solid #e9ecef;
  text-align: center;
  color: #666;
  font-size: 14px;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .header-inner {
    width: 90%;
  }
  
  .main {
    width: 90%;
  }
  
  .footer {
    width: 90%;
  }
  
  .footer-content {
    width: 95%;
  }
  
  .footer-bottom {
    width: 95%;
  }
}

@media (max-width: 992px) {
  .searchContainer {
    flex: 0 0 250px;
  }
  
  .nav-menu {
    margin: 0 20px;
  }
  
  .el-menu-item {
    margin: 0 10px;
    font-size: 15px;
  }
}

@media (max-width: 768px) {
  .header {
    height: 70px;
  }
  
  .main {
    margin-top: 70px;
    min-height: calc(100vh - 190px);
  }
  
  .header-inner {
    flex-wrap: wrap;
    align-items: center;
    padding: 10px 0;
  }
  
  .logo {
    flex: 1 0 100%;
    margin-bottom: 10px;
  }
  
  .nav-menu {
    flex: 1;
    margin: 0;
  }
  
  .searchContainer {
    flex: 0 0 200px;
  }
  
  .el-dropdown-link {
    width: auto;
  }
  
  .footer-content {
    flex-direction: column;
    gap: 30px;
  }
  
  .footer-section {
    min-width: 100%;
  }
}

@media (max-width: 576px) {
  .searchContainer {
    flex: 0 0 100%;
    order: 3;
    margin-top: 10px;
  }
  
  .nav-menu {
    flex: 1;
    order: 1;
  }
  
  .el-dropdown-link {
    order: 2;
  }
  
  .el-menu-item {
    font-size: 14px;
    margin: 0 5px;
  }
}
</style>
