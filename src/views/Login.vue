<script setup lang="ts">
import { ref } from 'vue'
import { ElButton, ElForm, ElFormItem, ElInput, ElMessage, ElTabPane, ElTabs } from 'element-plus'
import { userApi } from '../api'
import { useRouter } from 'vue-router'

const router = useRouter()
const phone = ref('')
const password = ref('')

const handleLogin = async () => {
  if (!phone.value || !password.value) {
    ElMessage.warning('请输入手机号和密码')
    return
  }
  
  try {
    const response = await userApi.login(phone.value, password.value)
    if (response.code === 200) {
      localStorage.setItem('token', response.data.token)
      localStorage.setItem('user', JSON.stringify(response.data.user))
      ElMessage.success('登录成功')
      
      if (response.data.user.role === 'ADMIN') {
        router.push('/admin')
      } else if (response.data.user.role === 'MERCHANT') {
        router.push('/merchant')
      } else {
        router.push('/')
      }
    }
  } catch (error) {
    ElMessage.error('登录失败，请检查账号密码')
  }
}
</script>

<template>
  <div class="login-container">
    <div class="login-box">
      <h2 class="title">欢迎登录</h2>
      <ElForm :model="{ phone, password }" class="login-form">
        <ElFormItem label="手机号" prop="phone">
          <ElInput v-model="phone" placeholder="请输入手机号" />
        </ElFormItem>
        <ElFormItem label="密码" prop="password">
          <ElInput v-model="password" type="password" placeholder="请输入密码" />
        </ElFormItem>
        <ElFormItem>
          <ElButton type="primary" class="login-btn" @click="handleLogin">登录</ElButton>
        </ElFormItem>
      </ElForm>
      <div class="link-area">
        <span>还没有账号？</span>
        <a href="/register" class="link">立即注册</a>
      </div>
      <div class="tips">
        <p>测试账号：</p>
        <p>普通用户：13800138001 / 123456</p>
        <p>平台管理员：13800138000 / 123456</p>
      </div>
    </div>
  </div>
</template>

<style scoped>
.login-container {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #ff6b6b 0%, #ffa502 100%);
}

.login-box {
  background: white;
  padding: 40px;
  border-radius: 16px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.15);
  width: 100%;
  max-width: 400px;
}

.title {
  text-align: center;
  margin-bottom: 30px;
  font-size: 24px;
  font-weight: bold;
  color: #333;
}

.login-form {
  margin-bottom: 20px;
}

.login-btn {
  width: 100%;
  height: 44px;
  font-size: 16px;
}

.link-area {
  text-align: center;
  margin-bottom: 20px;
}

.link {
  color: #ff6b6b;
  margin-left: 8px;
  text-decoration: none;
}

.tips {
  background: #f8f9fa;
  padding: 15px;
  border-radius: 8px;
  font-size: 12px;
  color: #666;
}

.tips p {
  margin: 5px 0;
}
</style>