import { createRouter, createWebHistory } from 'vue-router'
import Dashboard from '@/views/Dashboard.vue'
export default createRouter({
  history: createWebHistory(),
  routes: [{ path: '/', redirect: '/dashboard' }, { path: '/dashboard', component: Dashboard }]
})
