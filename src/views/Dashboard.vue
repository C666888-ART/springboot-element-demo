<template>
  <el-card>
    <template #header>
      <div class="card-header">
        <span>用户管理</span>
        <el-button type="primary" @click="openDialog()">新增用户</el-button>
      </div>
    </template>

    <!-- 搜索栏 -->
    <el-form inline>
      <el-form-item label="用户名">
        <el-input v-model="query.username" placeholder="请输入" @keyup.enter="loadTable"/>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="loadTable">查询</el-button>
        <el-button @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 表格 -->
    <el-table :data="tableData" @selection-change="handleSelection">
      <el-table-column type="selection" width="55"/>
      <el-table-column prop="id" label="ID" width="60"/>
      <el-table-column prop="username" label="用户名"/>
      <el-table-column prop="email" label="邮箱"/>
      <el-table-column label="操作" width="180">
        <template #default="{row}">
          <el-button size="small" @click="openDialog(row)">编辑</el-button>
          <el-popconfirm title="确定删除？" @confirm="remove(row.id)">
            <template #reference><el-button size="small" type="danger">删除</el-button></template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <el-pagination
      background
      layout="prev, pager, next"
      :total="total"
      v-model:current-page="query.page"
      @current-change="loadTable"
      style="margin-top:20px;justify-content:center"
    />

    <!-- 新增 / 编辑弹窗 -->
    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑用户' : '新增用户'" width="400">
      <el-form :model="form" label-width="60">
        <el-form-item label="用户名"><el-input v-model="form.username"/></el-form-item>
        <el-form-item label="邮箱"><el-input v-model="form.email"/></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible=false">取消</el-button>
        <el-button type="primary" @click="save">确定</el-button>
      </template>
    </el-dialog>

    <!-- 批量 & 导出 -->
    <el-button type="danger" :disabled="!multipleSelection.length" @click="batchRemove">批量删除</el-button>
    <el-button type="success" @click="exportExcel">导出 Excel</el-button>
  </el-card>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import axios from 'axios'
import { ElMessage } from 'element-plus'

const tableData = ref([])
const total = ref(0)
const query = reactive({ page: 0, size: 10, username: '' })
const dialogVisible = ref(false)
const form = reactive({ id: null, username: '', email: '' })
const multipleSelection = ref([])

const loadTable = async () => {
  const { data } = await axios.get('/api/users', { params: query })
  tableData.value = data.content          // 对齐后端字段
  total.value = data.totalElements
}
onMounted(loadTable)

const resetQuery = () => {
  query.username = ''
  loadTable()
}
const handleSelection = rows => multipleSelection.value = rows

const openDialog = row => {
  Object.assign(form, row || { id: null, username: '', email: '' })
  dialogVisible.value = true
}

const save = async () => {
  try {
    await axios.post('/api/users', form)
    ElMessage.success('保存成功')
    dialogVisible.value = false
    loadTable()
  } catch (e) {
    ElMessage.error(e.response?.data || '保存失败')
  }
}

const remove = async id => {
  await axios.delete(`/api/users/${id}`)
  ElMessage.success('删除成功')
  loadTable()
}

const batchRemove = async () => {
  const ids = multipleSelection.value.map(r => r.id).join(',')
  await axios.delete(`/api/users/batch/${ids}`)
  ElMessage.success('批量删除成功')
  loadTable()
}

const exportExcel = () => window.open('/api/users/export')
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
