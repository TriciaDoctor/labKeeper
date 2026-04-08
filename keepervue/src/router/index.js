import Vue from 'vue'
import VueRouter from 'vue-router'
import store from '@/store'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/LoginView.vue'),
    meta: { requiresAuth: false }
  },
  {
    path: '/',
    component: () => import('@/views/LayoutView.vue'),
    meta: { requiresAuth: true },
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/DashboardView.vue'),
        meta: { title: '仪表盘', icon: 'el-icon-odometer' }
      },
      {
        path: 'consumables',
        name: 'Consumables',
        component: () => import('@/views/ConsumablesView.vue'),
        meta: { title: '耗材管理', icon: 'el-icon-box' }
      },
      {
        path: 'categories',
        name: 'Categories',
        component: () => import('@/views/CategoriesView.vue'),
        meta: { title: '分类管理', icon: 'el-icon-menu' }
      },
      {
        path: 'stock-in',
        name: 'StockIn',
        component: () => import('@/views/StockInView.vue'),
        meta: { title: '入库管理', icon: 'el-icon-download' }
      },
      {
        path: 'stock-out',
        name: 'StockOut',
        component: () => import('@/views/StockOutView.vue'),
        meta: { title: '出库管理', icon: 'el-icon-upload2' }
      },
      {
        path: 'users',
        name: 'Users',
        component: () => import('@/views/UsersView.vue'),
        meta: { title: '用户管理', icon: 'el-icon-user', requiresAdmin: true }
      },
      {
        path: 'profile',
        name: 'Profile',
        component: () => import('@/views/ProfileView.vue'),
        meta: { title: '个人设置', icon: 'el-icon-setting' }
      }
    ]
  },
  { path: '*', redirect: '/' }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

// 全局路由守卫
router.beforeEach((to, from, next) => {
  const isLoggedIn = store.getters.isLoggedIn
  if (to.meta.requiresAuth === false) {
    if (isLoggedIn && to.name === 'Login') {
      return next('/')
    }
    return next()
  }
  if (!isLoggedIn) {
    return next('/login')
  }
  if (to.meta.requiresAdmin && !store.getters.isAdmin) {
    return next('/dashboard')
  }
  next()
})

export default router
