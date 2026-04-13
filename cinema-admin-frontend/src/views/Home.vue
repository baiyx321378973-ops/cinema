<!--
 * 后台信息首页管理
 *
 * @Author: Yuxuan
 * @Date: 2026-2-7
-->
<template>
  <el-container class="home-container">
    <el-header class="header">
      <div class="header-left" @click="toWelcome">
        <img src="../assets/logo02.jpg" alt="" class="logo" />
        <h1 class="system-title">电影院管理系统</h1>
      </div>
      <div class="header-right">
        <el-button type="primary" @click="logout" icon="iconfont icon-login-out" class="logout-btn">
          退出
        </el-button>
      </div>
    </el-header>
    <el-container>
      <el-aside class="aside">
        <!--侧边栏菜单-->
        <el-menu
            class="sidebar-menu"
            background-color="#1f2d3d"
            text-color="#a0a6ab"
            active-text-color="#409eff"
            unique-opened
            :collapse="isCollapsed"
            :collapse-transition="true"
            :router="true"
            :default-active="$route.path">
          <!--一级菜单-->
          <el-submenu v-for="item in menuList"
                      :index="String(item.id)" :key="item.id">
            <!--一级菜单的模板区域-->
            <template slot="title">
              <!--图标-->
              <i :class="iconList[item.id]" class="menu-icon"></i>
              <!--文本-->
              <span class="menu-text">{{item.name}}</span>
            </template>
            <!--二级菜单-->
            <el-menu-item v-for="subItem in item.children"
                          :index="'/' + subItem.path" :key="subItem.id" class="sub-menu-item">
              <template slot="title">
                <!--图标-->
                <i class="iconfont icon-detail-button sub-menu-icon"></i>
                <!--文本-->
                <span class="sub-menu-text">{{ subItem.name }}</span>
              </template>
            </el-menu-item>
          </el-submenu>
        </el-menu>
      </el-aside>
      <el-main class="main">
        <router-view></router-view>
      </el-main>
    </el-container>
  </el-container>
</template>



<script>
export default {
  name: "Home",
  data() {
    return {
      //左侧菜单数据
      menuList: [],
      iconList: {
        '1': 'iconfont icon-home-menu',
        '2': 'iconfont icon-movieManage-menu',
        '3': 'iconfont icon-movieLow-menu',
        '4': 'iconfont icon-order-menu',
        '5': 'iconfont icon-user-menu',
        '6': 'iconfont icon-power-menu',
        '7': 'iconfont icon-userPower-menu',
        '8': 'iconfont icon-edit-button'
      },
      // 侧边栏折叠状态
      isCollapsed: false
    }
  },
  created(){
    this.getMenuList()
  },
  methods: {
    logout() {
      //清空sessionStorage
      window.sessionStorage.clear();
      this.$router.push('/login')
    },
    async getMenuList(){
      const loginUser = JSON.parse(window.sessionStorage.getItem("loginUser"))
      this.menuList = loginUser.sysUser.sysRole.children
      this.$router.push('/welcome')
    },
    // 菜单展开与闭合：点击事件
    toggleCollapse() {
      this.isCollapsed = !this.isCollapsed
    },
    toWelcome(){
      this.$router.push('/welcome')
    }
  }
}
</script>

<style scoped>

.home-container{
  height: 100vh;
  display: flex;
  flex-direction: column;
}

.header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 30px;
  height: 70px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.header-left {
  display: flex;
  align-items: center;
  cursor: pointer;
  transition: all 0.3s ease;
}

.header-left:hover {
  transform: translateY(-2px);
}

.logo {
  height: 50px;
  width: 50px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.2);
  margin-right: 15px;
}

.system-title {
  font-size: 24px;
  font-weight: 700;
  color: white;
  margin: 0;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.header-right {
  display: flex;
  align-items: center;
}

.logout-btn {
  background-color: rgba(255, 255, 255, 0.2);
  border-color: rgba(255, 255, 255, 0.3);
  color: white;
  transition: all 0.3s ease;
}

.logout-btn:hover {
  background-color: rgba(255, 255, 255, 0.3);
  border-color: rgba(255, 255, 255, 0.4);
}

.aside {
  width: 240px;
  background-color: #1f2d3d;
  transition: all 0.3s ease;
}

.aside.collapsed {
  width: 64px;
}

.sidebar-menu {
  border-radius: 0;
  height: 100%;
  background-color: #1f2d3d;
}

.menu-icon {
  font-size: 20px;
  margin-right: 10px;
  transition: all 0.3s ease;
}

.menu-text {
  font-size: 14px;
  font-weight: 500;
  transition: all 0.3s ease;
}

.sub-menu-item {
  padding-left: 30px !important;
  transition: all 0.3s ease;
}

.sub-menu-item:hover {
  background-color: rgba(255, 255, 255, 0.05) !important;
}

.sub-menu-icon {
  font-size: 16px;
  margin-right: 8px;
  color: #8c9198;
  transition: all 0.3s ease;
}

.sub-menu-text {
  font-size: 13px;
  transition: all 0.3s ease;
}

.el-menu-item.is-active {
  background-color: rgba(64, 158, 255, 0.1) !important;
  border-right: 3px solid #409eff;
}

.el-menu-item.is-active .sub-menu-icon {
  color: #409eff;
}

.el-menu-item.is-active .sub-menu-text {
  color: #409eff;
}

.el-submenu__title:hover {
  background-color: rgba(255, 255, 255, 0.05) !important;
}

.el-submenu__title.is-active {
  background-color: rgba(64, 158, 255, 0.1) !important;
}

.el-submenu__title.is-active .menu-icon {
  color: #409eff;
}

.el-submenu__title.is-active .menu-text {
  color: #409eff;
}

.main {
  flex: 1;
  background-color: #f0f2f5;
  padding: 20px;
  overflow-y: auto;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .header {
    padding: 0 20px;
  }
  
  .system-title {
    font-size: 20px;
  }
  
  .logo {
    height: 40px;
    width: 40px;
  }
  
  .aside {
    width: 200px;
  }
  
  .aside.collapsed {
    width: 56px;
  }
  
  .main {
    padding: 10px;
  }
}
</style>
