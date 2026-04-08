<template>
  <el-container class="layout-container">
    <!-- 侧边栏 -->
    <el-aside :width="isCollapse ? '64px' : '220px'" class="sidebar">
      <div class="logo">
        <i class="el-icon-box"></i>
        <span v-if="!isCollapse">Labkeeper</span>
      </div>
      <el-menu
        :default-active="$route.path"
        :collapse="isCollapse"
        :collapse-transition="false"
        router
        background-color="#001529"
        text-color="#ffffffa0"
        active-text-color="#ffffff"
        class="sidebar-menu"
      >
        <el-menu-item index="/dashboard">
          <i class="el-icon-odometer"></i>
          <span slot="title">仪表盘</span>
        </el-menu-item>
        <el-menu-item index="/consumables">
          <i class="el-icon-box"></i>
          <span slot="title">耗材管理</span>
        </el-menu-item>
        <el-menu-item index="/categories">
          <i class="el-icon-menu"></i>
          <span slot="title">分类管理</span>
        </el-menu-item>
        <el-menu-item index="/stock-in">
          <i class="el-icon-download"></i>
          <span slot="title">入库管理</span>
        </el-menu-item>
        <el-menu-item index="/stock-out">
          <i class="el-icon-upload2"></i>
          <span slot="title">出库管理</span>
        </el-menu-item>
        <el-menu-item v-if="isAdmin" index="/users">
          <i class="el-icon-user"></i>
          <span slot="title">用户管理</span>
        </el-menu-item>
      </el-menu>
    </el-aside>

    <el-container>
      <!-- 顶部导航栏 -->
      <el-header class="header">
        <div class="header-left">
          <i
            :class="isCollapse ? 'el-icon-s-unfold' : 'el-icon-s-fold'"
            class="collapse-btn"
            @click="isCollapse = !isCollapse"
          ></i>
          <el-breadcrumb separator="/" class="breadcrumb">
            <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ currentTitle }}</el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        <div class="header-right">
          <el-dropdown @command="handleCommand">
            <span class="user-info">
              <el-avatar :size="32" icon="el-icon-user-solid" style="background:#1a73e8;margin-right:8px"/>
              {{ userInfo && userInfo.realName || userInfo && userInfo.username }}
              <i class="el-icon-arrow-down" style="margin-left:4px;font-size:12px"></i>
            </span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="profile">
                <i class="el-icon-setting"></i> 个人设置
              </el-dropdown-item>
              <el-dropdown-item command="logout" divided>
                <i class="el-icon-switch-button"></i> 退出登录
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </div>
      </el-header>

      <!-- 主内容区 -->
      <el-main class="main-content">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
import { mapGetters } from 'vuex'

export default {
  name: 'LayoutView',
  data() {
    return { isCollapse: false }
  },
  computed: {
    ...mapGetters(['userInfo', 'isAdmin']),
    currentTitle() {
      return this.$route.meta && this.$route.meta.title || ''
    }
  },
  methods: {
    handleCommand(cmd) {
      if (cmd === 'logout') {
        this.$confirm('确定要退出登录吗？', '提示', { type: 'warning' }).then(() => {
          this.$store.dispatch('logout')
          this.$router.push('/login')
        }).catch(() => {})
      } else if (cmd === 'profile') {
        this.$router.push('/profile')
      }
    }
  }
}
</script>

<style scoped>
.layout-container { height: 100vh; }
.sidebar {
  background: #001529;
  transition: width 0.3s;
  overflow: hidden;
}
.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 18px;
  font-weight: bold;
  border-bottom: 1px solid #ffffff1a;
  gap: 10px;
}
.logo i { font-size: 24px; color: #1a73e8; }
.sidebar-menu { border-right: none; height: calc(100% - 60px); }
.header {
  height: 60px !important;
  background: #fff;
  border-bottom: 1px solid #eee;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
}
.header-left { display: flex; align-items: center; gap: 16px; }
.collapse-btn { font-size: 20px; cursor: pointer; color: #555; }
.collapse-btn:hover { color: #1a73e8; }
.breadcrumb { font-size: 13px; }
.header-right { display: flex; align-items: center; }
.user-info { display: flex; align-items: center; cursor: pointer; color: #333; font-size: 14px; }
.main-content { background: #f5f7fa; padding: 20px; overflow-y: auto; }
</style>
