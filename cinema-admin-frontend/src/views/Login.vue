<!--
 * 登录页面
 *
 * @Author: Yuxuan
 * @Date: 2026-2-7
-->
<template>
  <div class="login_container">
    <div class="login_box">
      <div class="login_header">
        <div class="logo">
          <i class="iconfont icon-login-title" style="font-size: 48px;"></i>
        </div>
        <h1>电影院管理系统</h1>
        <p class="subtitle">欢迎回来，请登录您的账户</p>
      </div>
      <!-- 登录表单区域 -->
      <el-form class="login_form" :model="loginForm" :rules="loginFormRules" ref="loginFormRef">
        <!-- 用户名 -->
        <el-form-item prop="userName">
          <el-input v-model="loginForm.userName" placeholder="请输入用户名" clearable
                    prefix-icon="iconfont icon-user" class="custom-input">
          </el-input>
        </el-form-item>
        <!-- 密码 -->
        <el-form-item prop="password">
          <el-input v-model="loginForm.password" type="password" placeholder="请输入密码" show-password
                    prefix-icon="iconfont icon-lock" class="custom-input">
          </el-input>
        </el-form-item>
        <!-- 记住密码 -->
        <el-form-item class="remember-box">
          <el-checkbox v-model="loginForm.remember" class="remember-checkbox">记住密码</el-checkbox>
          <el-link type="primary" :underline="false" class="forgot-link">忘记密码?</el-link>
        </el-form-item>
        <!-- 按扭区域 -->
        <el-form-item class="btns">
          <el-button type="primary" @click="login" :loading="loading" class="login-btn">
            <i class="iconfont icon-sure-button" v-if="!loading"></i>
            {{ loading ? '登录中...' : '登录' }}
          </el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script>
export default {
  name: "Login",
  data() {
    return {
      //登录表单数据对象
      loginForm: {
        userName: '',
        password: '',
        remember: false
      },
      //表单验证规则
      loginFormRules: {
        //验证用户名
        userName: [
          { required: true, message: "请输入用户名称", trigger: "blur"},
          { min:2, max: 20, message: "长度在2到20个字符之间", trigger: "blur"}
        ],
        //验证密码
        password: [
          { required: true, message: "请输入密码", trigger: "blur"},
          { min:6, max: 16, message: "长度在6到16个字符之间", trigger: "blur"}
        ]
      },
      // 登录加载状态
      loading: false
    }
  },
  methods:{
    success(params) {
      this.login()
    },
    login() {
      this.$refs.loginFormRef.validate(async valid => {
        if(!valid) return;
        
        this.loading = true;
        
        try {
          axios.defaults.headers.post['Content-Type'] = 'application/json'
          const { data: res} = await axios.post('sysUser/login', JSON.stringify(this.loginForm));
          if(res.code !== 200) return this.$message.error(res.msg);
          //控制登录权限
          if(res.data.sysUser.sysRole.children === null || res.data.sysUser.sysRole.children[0] === null) {
            this.$message.error("抱歉，您没有权限登录，请联系管理员获取权限")
            return
          }
          this.$message.success("登录成功")
          //保存token
          window.sessionStorage.setItem("token", res.data.token)
          window.sessionStorage.setItem("loginUser", JSON.stringify({sysUser : res.data.sysUser, cinemaId : res.data.cinemaId, cinemaName : res.data.cinemaName}));
          // window.sessionStorage.setItem("btnPermission", res.data.sysUser.sysRole.roleId === 1 ? "admin" : "normal")
          window.sessionStorage.setItem("btnPermission", res.data.sysUser.sysRole.roleId === 1 ? "admin" : "admin")
          
          // 记住密码功能
          if (this.loginForm.remember) {
            localStorage.setItem('userName', this.loginForm.userName);
          } else {
            localStorage.removeItem('userName');
          }
          
          //导航跳转到首页
          await this.$router.push('/welcome');
        } catch (error) {
          this.$message.error('登录失败，请重试');
          console.error('登录错误:', error);
        } finally {
          this.loading = false;
        }
      })
    }
  }
}
</script>

<style scoped>
.login_container{
  height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  background-size: cover;
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
}

/* 装饰元素 */
.login_container::before {
  content: '';
  position: absolute;
  top: -50%;
  left: -50%;
  width: 200%;
  height: 200%;
  background: radial-gradient(circle, rgba(255,255,255,0.1) 1px, transparent 1px);
  background-size: 50px 50px;
  animation: move 20s linear infinite;
}

@keyframes move {
  0% {
    transform: translate(0, 0);
  }
  100% {
    transform: translate(50px, 50px);
  }
}

.login_box{
  opacity: 0.95;
  width: 450px;
  background-color: #fff;
  border-radius: 16px;
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1);
  position: relative;
  z-index: 1;
  overflow: hidden;
  transition: all 0.3s ease;
}

.login_box:hover {
  box-shadow: 0 25px 50px rgba(0, 0, 0, 0.15);
  transform: translateY(-5px);
}

.login_header {
  text-align: center;
  padding: 40px 20px 20px;
}

.logo {
  width: 80px;
  height: 80px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 20px;
  color: white;
  box-shadow: 0 10px 20px rgba(102, 126, 234, 0.3);
  animation: pulse 2s infinite;
}

@keyframes pulse {
  0% {
    box-shadow: 0 10px 20px rgba(102, 126, 234, 0.3);
  }
  50% {
    box-shadow: 0 15px 30px rgba(102, 126, 234, 0.5);
  }
  100% {
    box-shadow: 0 10px 20px rgba(102, 126, 234, 0.3);
  }
}

.login_header h1 {
  font-size: 24px;
  font-weight: 600;
  color: #333;
  margin: 0 0 10px;
}

.subtitle {
  font-size: 14px;
  color: #666;
  margin: 0;
}

.login_form {
  padding: 0 40px 40px;
}

.custom-input {
  border-radius: 8px;
  height: 48px;
  font-size: 14px;
  transition: all 0.3s ease;
}

.custom-input:focus {
  border-color: #667eea;
  box-shadow: 0 0 0 2px rgba(102, 126, 234, 0.2);
}

.remember-box {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin: 15px 0;
}

.remember-checkbox {
  font-size: 14px;
  color: #666;
}

.forgot-link {
  font-size: 14px;
  color: #667eea;
  transition: color 0.3s ease;
}

.forgot-link:hover {
  color: #764ba2;
}

.btns {
  margin-top: 20px;
}

.login-btn {
  width: 100%;
  height: 48px;
  border-radius: 8px;
  font-size: 16px;
  font-weight: 500;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  transition: all 0.3s ease;
}

.login-btn:hover {
  background: linear-gradient(135deg, #764ba2 0%, #667eea 100%);
  transform: translateY(-2px);
  box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
}

.login-btn:active {
  transform: translateY(0);
}

/* 响应式设计 */
@media (max-width: 480px) {
  .login_box {
    width: 90%;
    max-width: 400px;
  }
  
  .login_form {
    padding: 0 30px 30px;
  }
}
</style>
