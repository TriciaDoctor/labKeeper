<template>
  <div>
    <div class="page-title">个人设置</div>

    <el-row :gutter="20">
      <!-- 基本信息 -->
      <el-col :span="12">
        <el-card shadow="never">
          <div slot="header">基本信息</div>
          <el-form ref="infoForm" :model="infoForm" :rules="infoRules" label-width="80px" size="small">
            <el-form-item label="用户名">
              <el-input v-model="infoForm.username" disabled/>
            </el-form-item>
            <el-form-item label="真实姓名">
              <el-input v-model="infoForm.realName" placeholder="真实姓名"/>
            </el-form-item>
            <el-form-item label="邮箱">
              <el-input v-model="infoForm.email" placeholder="邮箱地址"/>
            </el-form-item>
            <el-form-item label="手机号">
              <el-input v-model="infoForm.phone" placeholder="手机号码"/>
            </el-form-item>
            <el-form-item label="角色">
              <el-tag :type="infoForm.role === 'ADMIN' ? 'danger' : 'primary'">
                {{ infoForm.role === 'ADMIN' ? '管理员' : '普通用户' }}
              </el-tag>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" :loading="infoLoading" @click="handleInfoSubmit">保存修改</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>

      <!-- 修改密码 -->
      <el-col :span="12">
        <el-card shadow="never">
          <div slot="header">修改密码</div>
          <el-form ref="pwdForm" :model="pwdForm" :rules="pwdRules" label-width="90px" size="small">
            <el-form-item label="原密码" prop="oldPassword">
              <el-input v-model="pwdForm.oldPassword" type="password" show-password placeholder="请输入原密码"/>
            </el-form-item>
            <el-form-item label="新密码" prop="newPassword">
              <el-input v-model="pwdForm.newPassword" type="password" show-password placeholder="请输入新密码（至少6位）"/>
            </el-form-item>
            <el-form-item label="确认密码" prop="confirmPassword">
              <el-input v-model="pwdForm.confirmPassword" type="password" show-password placeholder="请再次输入新密码"/>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" :loading="pwdLoading" @click="handlePwdSubmit">修改密码</el-button>
              <el-button @click="resetPwdForm">重置</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import { updateUser, changePassword } from '@/api/user'

export default {
  name: 'ProfileView',
  data() {
    const validateConfirm = (rule, value, callback) => {
      if (value !== this.pwdForm.newPassword) {
        callback(new Error('两次输入的密码不一致'))
      } else {
        callback()
      }
    }
    return {
      infoLoading: false,
      pwdLoading: false,
      infoForm: { username: '', realName: '', email: '', phone: '', role: '' },
      pwdForm: { oldPassword: '', newPassword: '', confirmPassword: '' },
      infoRules: {},
      pwdRules: {
        oldPassword: [{ required: true, message: '请输入原密码', trigger: 'blur' }],
        newPassword: [{ required: true, message: '请输入新密码', trigger: 'blur' }, { min: 6, message: '至少6个字符', trigger: 'blur' }],
        confirmPassword: [{ required: true, validator: validateConfirm, trigger: 'blur' }]
      }
    }
  },
  computed: { ...mapGetters(['userInfo']) },
  created() {
    if (this.userInfo) {
      this.infoForm = { ...this.userInfo }
    }
  },
  methods: {
    async handleInfoSubmit() {
      this.infoLoading = true
      try {
        await updateUser(this.userInfo.id, this.infoForm)
        this.$store.commit('SET_USER_INFO', { ...this.userInfo, ...this.infoForm })
        this.$message.success('信息更新成功')
      } finally {
        this.infoLoading = false
      }
    },
    handlePwdSubmit() {
      this.$refs.pwdForm.validate(async valid => {
        if (!valid) return
        this.pwdLoading = true
        try {
          await changePassword({ oldPassword: this.pwdForm.oldPassword, newPassword: this.pwdForm.newPassword })
          this.$message.success('密码修改成功，请重新登录')
          this.$store.dispatch('logout')
          this.$router.push('/login')
        } finally {
          this.pwdLoading = false
        }
      })
    },
    resetPwdForm() {
      this.$refs.pwdForm.resetFields()
    }
  }
}
</script>

<style scoped>
.page-title { font-size: 20px; font-weight: 600; color: #1a1a1a; margin-bottom: 20px; }
</style>
