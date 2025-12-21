<template>
  <div class="admin-categories">
    <div class="page-header">
      <h1>分类管理</h1>
      <el-button type="primary" @click="showAddDialog = true">添加分类</el-button>
    </div>
    
    <el-card>
      <el-table :data="categories" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="分类名称" />
        <el-table-column prop="description" label="描述" />
        <el-table-column label="操作" width="200">
          <template #default="scope">
            <el-button type="primary" size="small" @click="editCategory(scope.row)">编辑</el-button>
            <el-button type="danger" size="small" @click="deleteCategory(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <!-- 添加/编辑分类对话框 -->
    <el-dialog
      v-model="showAddDialog"
      :title="editingCategory ? '编辑分类' : '添加分类'"
      width="500px"
    >
      <el-form :model="categoryForm" label-width="100px">
        <el-form-item label="分类名称">
          <el-input v-model="categoryForm.name" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="categoryForm.description" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showAddDialog = false">取消</el-button>
        <el-button type="primary" @click="saveCategory">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getCategories, createCategory, updateCategory, deleteCategory as deleteCategoryApi } from '../../api/category'

export default {
  name: 'AdminCategories',
  setup() {
    const categories = ref([])
    const showAddDialog = ref(false)
    const editingCategory = ref(null)
    
    const categoryForm = reactive({
      name: '',
      description: ''
    })
    
    const loadCategories = async () => {
      try {
        const data = await getCategories()
        categories.value = data || []
      } catch (error) {
        ElMessage.error('加载分类失败')
      }
    }
    
    const editCategory = (category) => {
      editingCategory.value = category
      Object.assign(categoryForm, {
        name: category.name,
        description: category.description
      })
      showAddDialog.value = true
    }
    
    const saveCategory = async () => {
      try {
        if (editingCategory.value) {
          await updateCategory(editingCategory.value.id, categoryForm)
          ElMessage.success('更新成功')
        } else {
          await createCategory(categoryForm)
          ElMessage.success('添加成功')
        }
        showAddDialog.value = false
        resetForm()
        loadCategories()
      } catch (error) {
        ElMessage.error('保存失败')
      }
    }
    
    const deleteCategory = async (id) => {
      try {
        await ElMessageBox.confirm('确定要删除这个分类吗？', '提示', {
          type: 'warning'
        })
        await deleteCategoryApi(id)
        ElMessage.success('删除成功')
        loadCategories()
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('删除失败')
        }
      }
    }
    
    const resetForm = () => {
      editingCategory.value = null
      Object.assign(categoryForm, {
        name: '',
        description: ''
      })
    }
    
    onMounted(() => {
      loadCategories()
    })
    
    return {
      categories,
      showAddDialog,
      editingCategory,
      categoryForm,
      editCategory,
      saveCategory,
      deleteCategory
    }
  }
}
</script>

<style scoped>
.admin-categories {
  padding: 20px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h1 {
  font-size: 24px;
  font-weight: 600;
  margin: 0;
}
</style>

