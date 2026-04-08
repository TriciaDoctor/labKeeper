<template>
  <div>
    <div class="page-header">
      <span class="page-title">分类管理</span>
      <el-button v-if="isAdmin" type="primary" icon="el-icon-plus" @click="openDialog()">新增分类</el-button>
    </div>

    <el-card shadow="never">
      <el-table :data="tableData" v-loading="loading" stripe border size="small">
        <el-table-column prop="name" label="分类名称" min-width="150"/>
        <el-table-column prop="code" label="分类编码" width="130"/>
        <el-table-column prop="sort" label="排序" width="80" align="center"/>
        <el-table-column prop="remark" label="备注" />
        <el-table-column prop="createTime" label="创建时间" width="170"/>
        <el-table-column label="操作" width="140" align="center">
          <template slot-scope="{row}">
            <el-button v-if="isAdmin" type="text" size="mini" @click="openDialog(row)">编辑</el-button>
            <el-button v-if="isAdmin" type="text" size="mini" style="color:#f56c6c" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="editId ? '编辑分类' : '新增分类'" :visible.sync="dialogVisible" width="480px" @close="resetForm">
      <el-form ref="form" :model="form" :rules="rules" label-width="80px" size="small">
        <el-form-item label="分类名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入分类名称"/>
        </el-form-item>
        <el-form-item label="分类编码">
          <el-input v-model="form.code" placeholder="分类编码（可选）"/>
        </el-form-item>
        <el-form-item label="上级分类">
          <el-select v-model="form.parentId" placeholder="无上级（顶级分类）" clearable style="width:100%">
            <el-option v-for="c in tableData.filter(c => c.id !== editId)" :key="c.id" :label="c.name" :value="c.id"/>
          </el-select>
        </el-form-item>
        <el-form-item label="排序">
          <el-input-number v-model="form.sort" :min="0" style="width:100%"/>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" :rows="2" placeholder="备注信息"/>
        </el-form-item>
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
import { getCategories, createCategory, updateCategory, deleteCategory } from '@/api/category'

export default {
  name: 'CategoriesView',
  data() {
    return {
      loading: false,
      submitting: false,
      tableData: [],
      dialogVisible: false,
      editId: null,
      form: { name: '', code: '', parentId: null, sort: 0, remark: '' },
      rules: {
        name: [{ required: true, message: '请输入分类名称', trigger: 'blur' }]
      }
    }
  },
  computed: { ...mapGetters(['isAdmin']) },
  created() { this.loadData() },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const res = await getCategories()
        this.tableData = res.data
      } finally {
        this.loading = false
      }
    },
    openDialog(row) {
      if (row) {
        this.editId = row.id
        this.form = { name: row.name, code: row.code, parentId: row.parentId, sort: row.sort, remark: row.remark }
      } else {
        this.editId = null
        this.form = { name: '', code: '', parentId: null, sort: 0, remark: '' }
      }
      this.dialogVisible = true
    },
    resetForm() { this.$refs.form && this.$refs.form.clearValidate() },
    handleSubmit() {
      this.$refs.form.validate(async valid => {
        if (!valid) return
        this.submitting = true
        try {
          if (this.editId) {
            await updateCategory(this.editId, this.form)
            this.$message.success('更新成功')
          } else {
            await createCategory(this.form)
            this.$message.success('新增成功')
          }
          this.dialogVisible = false
          this.loadData()
        } finally {
          this.submitting = false
        }
      })
    },
    handleDelete(row) {
      this.$confirm(`确定删除分类「${row.name}」吗？删除前请确保该分类下无耗材。`, '警告', { type: 'warning' }).then(async () => {
        await deleteCategory(row.id)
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
</style>
