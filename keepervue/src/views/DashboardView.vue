<template>
  <div class="dashboard">
    <div class="page-title">仪表盘</div>

    <!-- 统计卡片 -->
    <el-row :gutter="16" class="stat-cards">
      <el-col :span="6" v-for="card in statCards" :key="card.key">
        <div class="stat-card" :style="{ borderTop: `4px solid ${card.color}` }">
          <div class="stat-info">
            <div class="stat-label">{{ card.label }}</div>
            <div class="stat-value" :style="{ color: card.color }">{{ card.value }}</div>
          </div>
          <i :class="card.icon" class="stat-icon" :style="{ color: card.color }"></i>
        </div>
      </el-col>
    </el-row>

    <!-- 库存预警 -->
    <el-row :gutter="16" style="margin-top:16px">
      <el-col :span="24">
        <el-card shadow="never">
          <div slot="header" class="card-header">
            <span><i class="el-icon-warning" style="color:#e6a23c;margin-right:6px"></i>库存预警耗材</span>
            <el-tag type="danger" size="mini">{{ warningList.length }} 种</el-tag>
          </div>
          <el-table :data="warningList" size="small" stripe>
            <el-table-column prop="code" label="编码" width="120"/>
            <el-table-column prop="name" label="耗材名称" />
            <el-table-column prop="categoryName" label="分类" width="120"/>
            <el-table-column prop="currentStock" label="当前库存" width="100" align="center">
              <template slot-scope="{row}">
                <el-tag type="danger">{{ row.currentStock }} {{ row.unit }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="minStock" label="最低库存" width="100" align="center"/>
            <el-table-column prop="storageLocation" label="存放位置" width="150"/>
            <el-table-column label="操作" width="100" align="center">
              <!-- eslint-disable-next-line vue/no-unused-vars -->
              <template slot-scope="scope">
                <el-button type="text" size="mini" @click="$router.push('/stock-in')">去入库</el-button>
              </template>
            </el-table-column>
          </el-table>
          <div v-if="warningList.length === 0" class="empty-tip">
            <i class="el-icon-circle-check" style="color:#67c23a;font-size:32px"></i>
            <p>所有耗材库存充足</p>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 近期操作记录 -->
    <el-row :gutter="16" style="margin-top:16px">
      <el-col :span="12">
        <el-card shadow="never">
          <div slot="header"><i class="el-icon-download" style="color:#409eff;margin-right:6px"></i>最近入库记录</div>
          <el-table :data="recentStockIn" size="small">
            <el-table-column prop="inNo" label="入库单号" width="160"/>
            <el-table-column prop="consumableName" label="耗材" />
            <el-table-column prop="quantity" label="数量" width="70" align="center"/>
            <el-table-column prop="inDate" label="日期" width="100"/>
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="never">
          <div slot="header"><i class="el-icon-upload2" style="color:#f56c6c;margin-right:6px"></i>最近出库记录</div>
          <el-table :data="recentStockOut" size="small">
            <el-table-column prop="outNo" label="出库单号" width="160"/>
            <el-table-column prop="consumableName" label="耗材" />
            <el-table-column prop="quantity" label="数量" width="70" align="center"/>
            <el-table-column prop="outDate" label="日期" width="100"/>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { getConsumables } from '@/api/consumable'
import { getStockIns } from '@/api/stockIn'
import { getStockOuts } from '@/api/stockOut'
import { getCategories } from '@/api/category'

export default {
  name: 'DashboardView',
  data() {
    return {
      statCards: [
        { key: 'consumables', label: '耗材总种类', value: 0, icon: 'el-icon-box', color: '#409eff' },
        { key: 'categories', label: '分类数量', value: 0, icon: 'el-icon-menu', color: '#67c23a' },
        { key: 'stockIn', label: '本月入库次数', value: 0, icon: 'el-icon-download', color: '#e6a23c' },
        { key: 'stockOut', label: '本月出库次数', value: 0, icon: 'el-icon-upload2', color: '#f56c6c' }
      ],
      warningList: [],
      recentStockIn: [],
      recentStockOut: []
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    async loadData() {
      try {
        const [consumables, categories, stockIn, stockOut] = await Promise.all([
          getConsumables({ page: 1, size: 1 }),
          getCategories(),
          getStockIns({ page: 1, size: 5 }),
          getStockOuts({ page: 1, size: 5 })
        ])
        this.statCards[0].value = consumables.data.total
        this.statCards[1].value = categories.data.length
        this.statCards[2].value = stockIn.data.total
        this.statCards[3].value = stockOut.data.total
        this.recentStockIn = stockIn.data.list
        this.recentStockOut = stockOut.data.list

        // 加载库存预警
        const warning = await getConsumables({ page: 1, size: 100, stockWarning: true })
        this.warningList = warning.data.list
      } catch {
        // 静默处理
      }
    }
  }
}
</script>

<style scoped>
.dashboard { padding: 0; }
.page-title { font-size: 20px; font-weight: 600; color: #1a1a1a; margin-bottom: 20px; }
.stat-cards { margin-bottom: 0; }
.stat-card {
  background: #fff;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 2px 8px rgba(0,0,0,0.06);
}
.stat-label { font-size: 13px; color: #999; margin-bottom: 8px; }
.stat-value { font-size: 28px; font-weight: 700; }
.stat-icon { font-size: 40px; opacity: 0.15; }
.card-header { display: flex; justify-content: space-between; align-items: center; font-weight: 600; }
.empty-tip { text-align: center; padding: 20px; color: #999; }
.empty-tip p { margin-top: 8px; }
</style>
