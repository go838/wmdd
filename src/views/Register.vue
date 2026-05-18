<script setup lang="ts">
import { ref } from 'vue'
import { ElButton, ElForm, ElFormItem, ElInput, ElMessage } from 'element-plus'
import { userApi } from '../api'
import { useRouter } from 'vue-router'

const router = useRouter()
const phone = ref('')
const password = ref('')
const confirmPassword = ref('')

const handleRegister = async () => {
  if (!phone.value || !password.value || !confirmPassword.value) {
    ElMessage.warning('请填写完整信息')
    return
  }
  
  if (password.value !== confirmPassword.value) {
    ElMessage.warning('两次输入的密码不一致')
    return
  }
  
  if (!/^1[3-9]\d{9}$/.test(phone.value)) {
    ElMessage.warning('请输入正确的手机号')
    return
  }
  
  try {
    const response = await userApi.register(phone.value, password.value)
    if (response.code === 200) {
      ElMessage.success('注册成功，请登录')
      router.push('/login')
    }
  } catch (error) {
    ElMessage.error('注册失败，请稍后重试')
  }
}
</script>

<template>
  <div class="register-container">
    <div class="register-box">
      <h2 class="title">用户注册</h2>
      <ElForm :model="{ phone, password, confirmPassword }" class="register-form">
        <ElFormItem label="手机号" prop="phone">
          <ElInput v-model="phone" placeholder="请输入手机号" />
        </ElFormItem>
        <ElFormItem label="密码" prop="password">
          <ElInput v-model="password" type="password" placeholder="请输入密码" />
        </ElFormItem>
        <ElFormItem label="确认密码" prop="confirmPassword">
          <ElInput v-model="confirmPassword" type="password" placeholder="请再次输入密码" />
        </ElFormItem>
        <ElFormItem>
          <ElButton type="primary" class="register-btn" @click="handleRegister">注册</ElButton>
        </ElFormItem>
      </ElForm>
      <div class="link-area">
        <span>已有账号？</span>
        <a href="/login" class="link">立即登录</a>
      </div>
    </div>
  </div>
</template>

<style scoped>
.register-container {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #4ecdc4 0%, #44a08d 100%);
}

.register-box {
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

.register-form {
  margin-bottom: 20px;
}

.register-btn {
  width: 100%;
  height: 44px;
  font-size: 16px;
}

.link-area {
  text-align: center;
}

.link {
  color: #4ecdc4;
  margin-left: 8px;
  text-decoration: none;
}
</style>