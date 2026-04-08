<template>
  <div>
    <div class="page-header">
      <span class="page-title">用户管理</span>
      <el-button type="primary" icon="el-icon-plus" @click="openDialog()">新增用户</el-button>
    </div>

    <!-- 搜索栏 -->
    <el-card shadow="never" class="search-card">
      <el-form :inline="true" :model="query" size="small">
        <el-form-item label="用户名">
          <el-input v-model="query.username" placeholder="用户名" clearable/>
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="query.realName" placeholder="真实姓名" clearable/>
        </el-form-item>
        <el-form-item label="角色">
          <el-select v-model="query.role" placeholder="全部" clearable>
            <el-option label="管理员" value="ADMIN"/>
            <el-option label="普通用户" value="USER"/>
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="query.status" placeholder="全部" clearable>
            <el-option label="启用" :value="1"/>
            <el-option label="禁用" :value="0"/>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="loadData">查询</el-button>
          <el-button icon="el-icon-refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="never" style="margin-top:12px">
      <el-table :data="tableData" v-loading="loading" stripe border size="small">
        <el-table-column prop="id" label="ID" width="60" align="center"/>
        <el-table-column prop="username" label="用户名" width="120"/>
        <el-table-column prop="realName" label="真实姓名" width="110"/>
        <el-table-column prop="email" label="邮箱" min-width="160"/>
        <el-table-column prop="phone" label="电话" width="130"/>
        <el-table-column prop="role" label="角色" width="100" align="center">
          <template slot-scope="{row}">
            <el-tag :type="row.role === 'ADMIN' ? 'danger' : 'primary'" size="mini">
              {{ row.role === 'ADMIN' ? '管理员' : '普通用户' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="90" align="center">
          <template slot-scope="{row}">
            <el-switch :value="row.status === 1" @change="val => toggleStatus(row, val)" :disabled="row.id === currentUserId"/>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="140" align="center">
          <template slot-scope="{row}">
            <el-button type="text" size="mini" @click="openDialog(row)">编辑</el-button>
            <el-button type="text" size="mini" style="color:#f56c6c" @click="handleDelete(row)" :disabled="row.id === currentUserId">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        style="margin-top:12px;text-align:right"
        background
        layout="total, sizes, prev, pager, next"
        :total="total"
        :page-size="query.size"
        :current-page="query.page"
        @size-change="s => { query.size = s; loadData() }"
        @current-change="p => { query.page = p; loadData() }"
      />
    </el-card>

    <!-- 新增/编辑对话框 -->
    <el-dialog :title="editId ? '编辑用户' : '新增用户'" :visible.sync="dialogVisible" width="500px" @close="resetForm">
      <el-form ref="form" :model="form" :rules="rules" label-width="80px" size="small">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="form.username" placeholder="用户名" :disabled="!!editId"/>
        </el-form-item>
        <el-form-item label="密码" :prop="editId ? undefined : 'password'">
          <el-input v-model="form.password" type="password" show-password :placeholder="editId ? '不修改请留空' : '请输入密码（至少6位）'"/>
        </el-form-item>
        <el-form-item label="真实姓名">
          <el-input v-model="form.realName" placeholder="真实姓名"/>
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email" placeholder="邮箱地址"/>
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="form.phone" placeholder="手机号码"/>
        </el-form-item>
        <el-row :gutter="12">
          <el-col :span="12">
            <el-form-item label="角色" prop="role">
              <el-select v-model="form.role" style="width:100%">
                <el-option label="管理员" value="ADMIN"/>
                <el-option label="普通用户" value="USER"/>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态">
              <el-select v-model="form.status" style="width:100%">
                <el-option label="启用" :value="1"/>
                <el-option label="禁用" :value="0"/>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitting" @click="handleSubmit">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import { getUsers, createUser, updateUser, updateUserStatus, deleteUser } from '@/api/user'

export default {
  name: 'UsersView',
  data() {
    return {
      loading: false,
      submitting: false,
      tableData: [],
      total: 0,
      query: { username: '', realName: '', role: '', status: null, page: 1, size: 10 },
      dialogVisible: false,
      editId: null,
      form: { username: '', password: '', realName: '', email: '', phone: '', role: 'USER', status: 1 },
      rules: {
        username: [{ required: true, message: '请输入用户名', trigger: 'blur' }, { min: 3, message: '至少3个字符', trigger: 'blur' }],
        password: [{ required: true, message: '请输入密码', trigger: 'blur' }, { min: 6, message: '至少6个字符', trigger: 'blur' }],
        role: [{ required: true, message: '请选择角色', trigger: 'change' }]
      }
    }
  },
  computed: {
    ...mapGetters(['userInfo']),
    currentUserId() { return this.userInfo && this.userInfo.id }
  },
  created() { this.loadData() },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const res = await getUsers(this.query)
        this.tableData = res.data.list
        this.total = res.data.total
      } finally {
        this.loading = false
      }
    },
    resetQuery() {
      this.query = { username: '', realName: '', role: '', status: null, page: 1, size: 10 }
      this.loadData()
    },
    openDialog(row) {
      if (row) {
        this.editId = row.id
        this.form = { username: row.username, password: '', realName: row.realName, email: row.email, phone: row.phone, role: row.role, status: row.status }
      } else {
        this.editId = null
        this.form = { username: '', password: '', realName: '', email: '', phone: '', role: 'USER', status: 1 }
      }
      this.dialogVisible = true
    },
    resetForm() { this.$refs.form && this.$refs.form.clearValidate() },
    handleSubmit() {
      this.$refs.form.validate(async valid => {
        if (!valid) return
        this.submitting = true
        try {
          const data = { ...this.form }
          if (this.editId && !data.password) delete data.password
          if (this.editId) {
            await updateUser(this.editId, data)
            this.$message.success('更新成功')
          } else {
            await createUser(data)
            this.$message.success('新增成功')
          }
          this.dialogVisible = false
          this.loadData()
        } finally {
          this.submitting = false
        }
      })
    },
    async toggleStatus(row, val) {
      await updateUserStatus(row.id, val ? 1 : 0)
      row.status = val ? 1 : 0
      this.$message.success('状态更新成功')
    },
    handleDelete(row) {
      this.$confirm(`确定删除用户「${row.username}」吗？`, '警告', { type: 'warning' }).then(async () => {
        await deleteUser(row.id)
        this.$message.success('删除成功')
        this.loadData()
      }).catch(() => {})
    }
  }
}
</script>

<style scoped>
.page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 16px; }
.page-title { font-size: 20px; font-weight: 600; color: #1a1a1a; }
.search-card { margin-bottom: 0; }
</style>
