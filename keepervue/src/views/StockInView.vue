<template>
  <div>
    <div class="page-header">
      <span class="page-title">入库管理</span>
      <el-button type="primary" icon="el-icon-plus" @click="openDialog()">新增入库</el-button>
    </div>

    <!-- 搜索栏 -->
    <el-card shadow="never" class="search-card">
      <el-form :inline="true" :model="query" size="small">
        <el-form-item label="耗材">
          <el-select v-model="query.consumableId" placeholder="全部耗材" clearable filterable style="width:160px">
            <el-option v-for="c in consumables" :key="c.id" :label="c.name" :value="c.id"/>
          </el-select>
        </el-form-item>
        <el-form-item label="供应商">
          <el-input v-model="query.supplier" placeholder="供应商" clearable/>
        </el-form-item>
        <el-form-item label="日期范围">
          <el-date-picker
            v-model="dateRange"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            value-format="yyyy-MM-dd"
            style="width:240px"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="loadData">查询</el-button>
          <el-button icon="el-icon-refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="never" style="margin-top:12px">
      <el-table :data="tableData" v-loading="loading" stripe border size="small">
        <el-table-column prop="inNo" label="入库单号" width="160"/>
        <el-table-column prop="consumableName" label="耗材名称" min-width="120"/>
        <el-table-column prop="consumableCode" label="编码" width="100"/>
        <el-table-column prop="specification" label="规格" width="100"/>
        <el-table-column prop="quantity" label="数量" width="80" align="center"/>
        <el-table-column prop="unit" label="单位" width="60" align="center"/>
        <el-table-column prop="price" label="单价(元)" width="90" align="right">
          <template slot-scope="{row}">{{ row.price ? Number(row.price).toFixed(2) : '-' }}</template>
        </el-table-column>
        <el-table-column prop="totalAmount" label="总金额" width="90" align="right">
          <template slot-scope="{row}">{{ row.totalAmount ? Number(row.totalAmount).toFixed(2) : '-' }}</template>
        </el-table-column>
        <el-table-column prop="supplier" label="供应商" width="120"/>
        <el-table-column prop="inDate" label="入库日期" width="100"/>
        <el-table-column prop="expireDate" label="过期日期" width="100"/>
        <el-table-column prop="batchNo" label="批次号" width="120"/>
        <el-table-column prop="operatorName" label="操作人" width="90"/>
        <el-table-column label="操作" width="80" align="center" fixed="right">
          <template slot-scope="{row}">
            <el-button type="text" size="mini" style="color:#f56c6c" @click="handleDelete(row)">删除</el-button>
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

    <!-- 新增入库对话框 -->
    <el-dialog title="新增入库记录" :visible.sync="dialogVisible" width="560px" @close="resetForm">
      <el-form ref="form" :model="form" :rules="rules" label-width="90px" size="small">
        <el-form-item label="耗材" prop="consumableId">
          <el-select v-model="form.consumableId" placeholder="请选择耗材" filterable style="width:100%">
            <el-option v-for="c in consumables" :key="c.id" :value="c.id"
              :label="`${c.name} (当前库存: ${c.currentStock} ${c.unit || ''})`"/>
          </el-select>
        </el-form-item>
        <el-row :gutter="12">
          <el-col :span="12">
            <el-form-item label="入库数量" prop="quantity">
              <el-input-number v-model="form.quantity" :min="1" style="width:100%"/>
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
            <el-form-item label="入库日期" prop="inDate">
              <el-date-picker v-model="form.inDate" type="date" value-format="yyyy-MM-dd" placeholder="选择日期" style="width:100%"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="过期日期">
              <el-date-picker v-model="form.expireDate" type="date" value-format="yyyy-MM-dd" placeholder="选择日期" style="width:100%"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="供应商">
          <el-input v-model="form.supplier" placeholder="供应商"/>
        </el-form-item>
        <el-form-item label="批次号">
          <el-input v-model="form.batchNo" placeholder="批次号"/>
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
import { getStockIns, createStockIn, deleteStockIn } from '@/api/stockIn'
import { getConsumables } from '@/api/consumable'

export default {
  name: 'StockInView',
  data() {
    return {
      loading: false,
      submitting: false,
      tableData: [],
      consumables: [],
      total: 0,
      dateRange: null,
      query: { consumableId: null, supplier: '', startDate: '', endDate: '', page: 1, size: 10 },
      dialogVisible: false,
      form: { consumableId: null, quantity: 1, price: null, supplier: '', inDate: '', expireDate: '', batchNo: '', remark: '' },
      rules: {
        consumableId: [{ required: true, message: '请选择耗材', trigger: 'change' }],
        quantity: [{ required: true, message: '请输入数量', trigger: 'blur' }],
        inDate: [{ required: true, message: '请选择入库日期', trigger: 'change' }]
      }
    }
  },
  watch: {
    dateRange(val) {
      if (val && val.length === 2) {
        this.query.startDate = val[0]
        this.query.endDate = val[1]
      } else {
        this.query.startDate = ''
        this.query.endDate = ''
      }
    }
  },
  created() {
    this.loadData()
    this.loadConsumables()
  },
  methods: {
    async loadData() {
      this.loading = true
      try {
        const res = await getStockIns(this.query)
        this.tableData = res.data.list
        this.total = res.data.total
      } finally {
        this.loading = false
      }
    },
    async loadConsumables() {
      const res = await getConsumables({ page: 1, size: 1000 })
      this.consumables = res.data.list
    },
    resetQuery() {
      this.dateRange = null
      this.query = { consumableId: null, supplier: '', startDate: '', endDate: '', page: 1, size: 10 }
      this.loadData()
    },
    openDialog() {
      this.form = { consumableId: null, quantity: 1, price: null, supplier: '', inDate: '', expireDate: '', batchNo: '', remark: '' }
      this.dialogVisible = true
    },
    resetForm() { this.$refs.form && this.$refs.form.clearValidate() },
    handleSubmit() {
      this.$refs.form.validate(async valid => {
        if (!valid) return
        this.submitting = true
        try {
          await createStockIn(this.form)
          this.$message.success('入库成功')
          this.dialogVisible = false
          this.loadData()
          this.loadConsumables()
        } finally {
          this.submitting = false
        }
      })
    },
    handleDelete(row) {
      this.$confirm(`确定删除入库记录「${row.inNo}」吗？此操作将回滚库存。`, '警告', { type: 'warning' }).then(async () => {
        await deleteStockIn(row.id)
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
