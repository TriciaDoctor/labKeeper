<template>
  <div>
    <div class="page-header">
      <span class="page-title">耗材管理</span>
      <el-button v-if="isAdmin" type="primary" icon="el-icon-plus" @click="openDialog()">新增耗材</el-button>
    </div>

    <!-- 搜索栏 -->
    <el-card shadow="never" class="search-card">
      <el-form :inline="true" :model="query" size="small">
        <el-form-item label="耗材名称">
          <el-input v-model="query.name" placeholder="请输入名称" clearable @clear="loadData"/>
        </el-form-item>
        <el-form-item label="耗材编码">
          <el-input v-model="query.code" placeholder="请输入编码" clearable @clear="loadData"/>
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="query.categoryId" placeholder="全部分类" clearable>
            <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id"/>
          </el-select>
        </el-form-item>
        <el-form-item label="库存预警">
          <el-select v-model="query.stockWarning" placeholder="全部" clearable>
            <el-option label="预警中" :value="true"/>
            <el-option label="库存正常" :value="false"/>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="loadData">查询</el-button>
          <el-button icon="el-icon-refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 数据表格 -->
    <el-card shadow="never" style="margin-top:12px">
      <el-table :data="tableData" v-loading="loading" stripe border size="small">
        <el-table-column prop="code" label="编码" width="120"/>
        <el-table-column prop="name" label="名称" min-width="130"/>
        <el-table-column prop="categoryName" label="分类" width="110"/>
        <el-table-column prop="specification" label="规格" width="100"/>
        <el-table-column prop="unit" label="单位" width="70" align="center"/>
        <el-table-column prop="brand" label="品牌" width="100"/>
        <el-table-column prop="currentStock" label="当前库存" width="90" align="center">
          <template slot-scope="{row}">
            <el-tag :type="row.stockWarning ? 'danger' : 'success'" size="mini">
              {{ row.currentStock }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="minStock" label="最低库存" width="90" align="center"/>
        <el-table-column prop="price" label="单价(元)" width="90" align="right">
          <template slot-scope="{row}">{{ row.price ? Number(row.price).toFixed(2) : '-' }}</template>
        </el-table-column>
        <el-table-column prop="storageLocation" label="存放位置" width="120"/>
        <el-table-column label="操作" width="150" align="center" fixed="right">
          <template slot-scope="{row}">
            <el-button v-if="isAdmin" type="text" size="mini" @click="openDialog(row)">编辑</el-button>
            <el-button v-if="isAdmin" type="text" size="mini" style="color:#f56c6c" @click="handleDelete(row)">删除</el-button>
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
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="600px" @close="resetForm">
      <el-form ref="form" :model="form" :rules="rules" label-width="90px" size="small">
        <el-row :gutter="12">
          <el-col :span="12">
            <el-form-item label="耗材编码" prop="code">
              <el-input v-model="form.code" placeholder="请输入编码"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="耗材名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入名称"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="12">
          <el-col :span="12">
            <el-form-item label="分类" prop="categoryId">
              <el-select v-model="form.categoryId" placeholder="请选择分类" style="width:100%">
                <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id"/>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="规格">
              <el-input v-model="form.specification" placeholder="规格型号"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="12">
          <el-col :span="12">
            <el-form-item label="单位">
              <el-input v-model="form.unit" placeholder="如：个、瓶、箱"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="品牌">
              <el-input v-model="form.brand" placeholder="品牌"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="12">
          <el-col :span="12">
            <el-form-item label="供应商">
              <el-input v-model="form.supplier" placeholder="供应商"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="单价(元)">
              <el-input-number v-model="form.price" :min="0" :precision="2" style="width:100%"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="12">
          <el-col :span="12">
            <el-form-item label="最低库存">
              <el-input-number v-model="form.minStock" :min="0" style="width:100%"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="存放位置">
              <el-input v-model="form.storageLocation" placeholder="存放位置"/>
            </el-form-item>
          </el-col>
        </el-row>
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
import { getConsumables, createConsumable, updateConsumable, deleteConsumable } from '@/api/consumable'
import { getCategories } from '@/api/category'

export default {
  name: 'ConsumablesView',
  data() {
    return {
      loading: false,
      submitting: false,
      tableData: [],
      categories: [],
      total: 0,
      query: { name: '', code: '', categoryId: null, stockWarning: null, page: 1, size: 10 },
      dialogVisible: false,
      editId: null,
      form: { code: '', name: '', categoryId: null, specification: '', unit: '', brand: '', supplier: '', minStock: 0, price: null, storageLocation: '', remark: '' },
      rules: {
        code: [{ required: true, message: '请输入编码', trigger: 'blur' }],
        name: [{ required: true, message: '请输入名称', trigger: 'blur' }],
        categoryId: [{ required: true, message: '请选择分类', trigger: 'change' }]
      }
    }
  },
  computed: {
    ...mapGetters(['isAdmin']),
    dialogTitle() { return this.editId ? '编辑耗材' : '新增耗材' }
  },
  created() {
    this.loadData()
    this.loadCategories()
  },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const res = await getConsumables(this.query)
        this.tableData = res.data.list
        this.total = res.data.total
      } finally {
        this.loading = false
      }
    },
    async loadCategories() {
      const res = await getCategories()
      this.categories = res.data
    },
    resetQuery() {
      this.query = { name: '', code: '', categoryId: null, stockWarning: null, page: 1, size: 10 }
      this.loadData()
    },
    openDialog(row) {
      if (row) {
        this.editId = row.id
        this.form = { ...row }
      } else {
        this.editId = null
        this.form = { code: '', name: '', categoryId: null, specification: '', unit: '', brand: '', supplier: '', minStock: 0, price: null, storageLocation: '', remark: '' }
      }
      this.dialogVisible = true
    },
    resetForm() {
      this.$refs.form && this.$refs.form.clearValidate()
    },
    handleSubmit() {
      this.$refs.form.validate(async valid => {
        if (!valid) return
        this.submitting = true
        try {
          if (this.editId) {
            await updateConsumable(this.editId, this.form)
            this.$message.success('更新成功')
          } else {
            await createConsumable(this.form)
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
      this.$confirm(`确定删除耗材「${row.name}」吗？`, '警告', { type: 'warning' }).then(async () => {
        await deleteConsumable(row.id)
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
