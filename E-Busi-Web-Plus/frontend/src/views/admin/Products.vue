<template>
  <div class="admin-products">
    <div class="page-header">
      <h1>商品管理</h1>
      <el-button type="primary" @click="showAddDialog = true">添加商品</el-button>
    </div>
    
    <el-card>
      <el-table :data="products" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column label="图片" width="100">
          <template #default="scope">
            <img 
              v-if="scope.row.image" 
              :src="getImageUrl(scope.row.image)" 
              style="width: 60px; height: 60px; object-fit: cover; border-radius: 4px;"
              @error="handleImageError"
            />
            <span v-else style="color: #999;">无图片</span>
          </template>
        </el-table-column>
        <el-table-column prop="name" label="商品名称" />
        <el-table-column prop="price" label="价格" width="120">
          <template #default="scope">
            ¥{{ scope.row.price }}
          </template>
        </el-table-column>
        <el-table-column prop="stock" label="库存" width="120">
          <template #default="scope">
            <el-tag :type="getStockTagType(scope.row.stock)">
              {{ scope.row.stock }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">
              {{ scope.row.status === 1 ? '上架' : '下架' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="280">
          <template #default="scope">
            <el-button type="primary" size="small" @click="editProduct(scope.row)">编辑</el-button>
            <el-button type="warning" size="small" @click="showPriceDialogHandler(scope.row)">调价</el-button>
            <el-button type="danger" size="small" @click="deleteProduct(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <!-- 添加/编辑商品对话框 -->
    <el-dialog
      v-model="showAddDialog"
      :title="editingProduct ? '编辑商品' : '添加商品'"
      width="600px"
    >
      <el-form :model="productForm" label-width="100px">
        <el-form-item label="商品名称">
          <el-input v-model="productForm.name" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="productForm.description" type="textarea" :rows="3" />
        </el-form-item>
        <el-form-item label="价格">
          <el-input-number v-model="productForm.price" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="库存">
          <el-input-number v-model="productForm.stock" :min="0" />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="productForm.categoryId" placeholder="选择分类">
            <el-option
              v-for="category in categories"
              :key="category.id"
              :label="category.name"
              :value="category.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="productForm.status">
            <el-radio :label="1">上架</el-radio>
            <el-radio :label="0">下架</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="商品图片">
          <div class="image-upload-container">
            <el-upload
              class="image-uploader"
              :action="uploadAction"
              :headers="uploadHeaders"
              :show-file-list="false"
              :on-success="handleImageSuccess"
              :before-upload="beforeImageUpload"
              accept="image/*"
            >
              <img v-if="productForm.image" :src="getImageUrl(productForm.image)" class="product-image-preview" />
              <el-icon v-else class="image-uploader-icon"><Plus /></el-icon>
            </el-upload>
            <div class="image-url-input">
              <el-input 
                v-model="productForm.image" 
                placeholder="或直接输入图片URL"
                style="margin-top: 10px;"
              >
                <template #prepend>
                  <el-button @click="selectStaticImage">选择静态图片</el-button>
                </template>
              </el-input>
            </div>
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showAddDialog = false">取消</el-button>
        <el-button type="primary" @click="saveProduct">保存</el-button>
      </template>
    </el-dialog>
    
    <!-- 调价对话框 -->
    <el-dialog
      v-model="showPriceDialog"
      title="商品调价"
      width="500px"
    >
      <el-form :model="priceForm" label-width="100px">
        <el-form-item label="商品名称">
          <el-input v-model="priceForm.productName" disabled />
        </el-form-item>
        <el-form-item label="当前价格">
          <el-input v-model="priceForm.oldPrice" disabled>
            <template #append>¥</template>
          </el-input>
        </el-form-item>
        <el-form-item label="新价格" required>
          <el-input-number 
            v-model="priceForm.newPrice" 
            :min="0" 
            :precision="2"
            style="width: 100%;"
          >
            <template #prepend>¥</template>
          </el-input-number>
        </el-form-item>
        <el-form-item label="调价原因">
          <el-select v-model="priceForm.reason" placeholder="选择调价原因" style="width: 100%;">
            <el-option label="促销活动" value="促销活动" />
            <el-option label="正常调价" value="正常调价" />
            <el-option label="成本变化" value="成本变化" />
            <el-option label="其他" value="其他" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showPriceDialog = false">取消</el-button>
        <el-button type="primary" @click="updatePrice">确定调价</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { getProducts, createProduct, updateProduct, deleteProduct as deleteProductApi } from '../../api/product'
import { getCategories } from '../../api/category'
import { getStockThreshold, updateProductPrice } from '../../api/admin'
import { uploadFile } from '../../api/file'
import store from '../../store'

export default {
  name: 'AdminProducts',
  setup() {
    const products = ref([])
    const categories = ref([])
    const showAddDialog = ref(false)
    const editingProduct = ref(null)
    const stockThreshold = ref(10)
    const showPriceDialog = ref(false)
    
    const priceForm = reactive({
      productId: null,
      productName: '',
      oldPrice: 0,
      newPrice: 0,
      reason: '促销活动'
    })
    
    const productForm = reactive({
      name: '',
      description: '',
      price: 0,
      stock: 0,
      categoryId: null,
      status: 1,
      image: ''
    })
    
    const uploadAction = computed(() => {
      return '/api/file/upload'
    })
    
    const uploadHeaders = computed(() => {
      const token = store.state.user.token
      return {
        'Authorization': `Bearer ${token}`
      }
    })
    
    const getImageUrl = (url) => {
      if (!url) return ''
      // 如果是完整URL，直接返回
      if (url.startsWith('http://') || url.startsWith('https://')) {
        return url
      }
      // 如果是相对路径，添加API前缀
      if (url.startsWith('/api/')) {
        return url
      }
      // 如果是静态资源文件名，添加静态资源路径
      if (!url.includes('/')) {
        return `/api/static/${url}`
      }
      return url
    }
    
    const handleImageSuccess = (response) => {
      if (response.code === 200 && response.data) {
        productForm.image = response.data.url
        ElMessage.success('图片上传成功')
      } else {
        ElMessage.error(response.message || '图片上传失败')
      }
    }
    
    const beforeImageUpload = (file) => {
      const isImage = file.type.startsWith('image/')
      const isLt10M = file.size / 1024 / 1024 < 10
      
      if (!isImage) {
        ElMessage.error('只能上传图片文件!')
        return false
      }
      if (!isLt10M) {
        ElMessage.error('图片大小不能超过10MB!')
        return false
      }
      return true
    }
    
    const selectStaticImage = () => {
      ElMessageBox.prompt('请输入静态图片文件名（如：iphone15.png）', '选择静态图片', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPlaceholder: '例如: iphone15.png'
      }).then(({ value }) => {
        if (value) {
          productForm.image = `/api/static/${value}`
          ElMessage.success('已设置静态图片')
        }
      }).catch(() => {})
    }
    
    const handleImageError = (event) => {
      event.target.src = '/placeholder.jpg'
    }
    
    const loadProducts = async () => {
      try {
        const data = await getProducts()
        products.value = data || []
      } catch (error) {
        ElMessage.error('加载商品失败')
      }
    }
    
    const loadCategories = async () => {
      try {
        const data = await getCategories()
        categories.value = data || []
      } catch (error) {
        console.error('加载分类失败:', error)
      }
    }
    
    const loadStockThreshold = async () => {
      try {
        const data = await getStockThreshold()
        stockThreshold.value = data.threshold || 10
      } catch (error) {
        console.error('加载库存阈值失败:', error)
      }
    }
    
    const getStockTagType = (stock) => {
      if (stock === 0) return 'danger'
      if (stock <= stockThreshold.value) return 'warning'
      return 'success'
    }
    
    const editProduct = (product) => {
      editingProduct.value = product
      Object.assign(productForm, {
        name: product.name,
        description: product.description,
        price: product.price,
        stock: product.stock,
        categoryId: product.categoryId,
        status: product.status,
        image: product.image
      })
      showAddDialog.value = true
    }
    
    const saveProduct = async () => {
      try {
        if (editingProduct.value) {
          await updateProduct(editingProduct.value.id, productForm)
          ElMessage.success('更新成功')
        } else {
          await createProduct(productForm)
          ElMessage.success('添加成功')
        }
        showAddDialog.value = false
        resetForm()
        loadProducts()
      } catch (error) {
        ElMessage.error('保存失败')
      }
    }
    
    const deleteProduct = async (id) => {
      try {
        await ElMessageBox.confirm('确定要删除这个商品吗？', '提示', {
          type: 'warning'
        })
        await deleteProductApi(id)
        ElMessage.success('删除成功')
        loadProducts()
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('删除失败')
        }
      }
    }
    
    const showPriceDialogHandler = (product) => {
      priceForm.productId = product.id
      priceForm.productName = product.name
      priceForm.oldPrice = product.price
      priceForm.newPrice = product.price
      priceForm.reason = '促销活动'
      showPriceDialog.value = true
    }
    
    const updatePrice = async () => {
      if (!priceForm.newPrice || priceForm.newPrice <= 0) {
        ElMessage.warning('请输入有效的价格')
        return
      }
      
      if (priceForm.newPrice === priceForm.oldPrice) {
        ElMessage.warning('新价格与当前价格相同')
        return
      }
      
      try {
        await updateProductPrice(priceForm.productId, priceForm.newPrice, priceForm.reason)
        ElMessage.success('价格更新成功')
        showPriceDialog.value = false
        loadProducts()
      } catch (error) {
        ElMessage.error('价格更新失败')
      }
    }
    
    const resetForm = () => {
      editingProduct.value = null
      Object.assign(productForm, {
        name: '',
        description: '',
        price: 0,
        stock: 0,
        categoryId: null,
        status: 1,
        image: ''
      })
    }
    
    onMounted(() => {
      loadProducts()
      loadCategories()
      loadStockThreshold()
    })
    
    return {
      products,
      categories,
      showAddDialog,
      editingProduct,
      productForm,
      stockThreshold,
      uploadAction,
      uploadHeaders,
      Plus,
      getImageUrl,
      handleImageSuccess,
      beforeImageUpload,
      selectStaticImage,
      handleImageError,
      getStockTagType,
      editProduct,
      saveProduct,
      deleteProduct,
      showPriceDialog,
      priceForm,
      showPriceDialogHandler,
      updatePrice
    }
  }
}
</script>

<style scoped>
.admin-products {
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

.image-upload-container {
  width: 100%;
}

.image-uploader {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  width: 178px;
  height: 178px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #fafafa;
}

.image-uploader:hover {
  border-color: #409eff;
}

.image-uploader-icon {
  font-size: 28px;
  color: #8c939d;
}

.product-image-preview {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.image-url-input {
  width: 100%;
}
</style>

