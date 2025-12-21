# 商品图片管理使用指南

## 图片存储位置

### 静态资源目录
- **路径**: `backend/src/main/resources/static/`
- **访问URL**: `/api/static/文件名`
- **示例**: 
  - 文件: `iphone15.png`
  - URL: `/api/static/iphone15.png`
  - 完整URL: `http://localhost:8080/api/static/iphone15.png`

### 上传文件目录
- **路径**: `backend/uploads/` (项目根目录下)
- **访问URL**: `/api/uploads/文件名`
- **示例**:
  - 上传后文件名: `a1b2c3d4-e5f6-7890-abcd-ef1234567890.jpg`
  - URL: `/api/uploads/a1b2c3d4-e5f6-7890-abcd-ef1234567890.jpg`

## 图片URL填写方式

### 方式1: 使用静态资源（推荐用于已有图片）

如果图片已经放在 `backend/src/main/resources/static/` 目录下：

1. **直接填写文件名**:
   ```
   iphone15.png
   ```
   系统会自动转换为: `/api/static/iphone15.png`

2. **填写完整路径**:
   ```
   /api/static/iphone15.png
   ```

3. **使用"选择静态图片"按钮**:
   - 点击"选择静态图片"按钮
   - 输入文件名（如：`iphone15.png`）
   - 系统自动填充完整URL

### 方式2: 上传新图片

1. **点击上传区域**:
   - 在商品编辑/添加页面，点击图片上传区域
   - 选择本地图片文件（支持 jpg, png, gif 等格式）
   - 文件大小限制：10MB

2. **自动生成URL**:
   - 上传成功后，系统自动生成唯一文件名
   - URL格式: `/api/uploads/唯一文件名.扩展名`
   - 自动填充到图片URL字段

### 方式3: 使用外部图片URL

如果使用外部图片链接：

```
https://example.com/images/product.jpg
```

或

```
http://example.com/images/product.jpg
```

## 当前可用的静态图片

根据项目结构，以下图片已经可用：

- `iphone15.png` → `/api/static/iphone15.png`
- `cottonTS.png` → `/api/static/cottonTS.png`
- `JavaProgramming.png` → `/api/static/JavaProgramming.png`

## 使用示例

### 在商品管理页面

1. **添加新商品时**:
   - 点击"添加商品"
   - 在"商品图片"字段：
     - **方式A**: 点击上传区域，选择本地图片上传
     - **方式B**: 点击"选择静态图片"按钮，输入 `iphone15.png`
     - **方式C**: 直接在输入框输入 `/api/static/iphone15.png`

2. **编辑商品时**:
   - 点击"编辑"按钮
   - 修改图片URL或上传新图片
   - 保存即可

## 注意事项

1. **静态资源路径**:
   - 静态资源文件需要放在 `backend/src/main/resources/static/` 目录
   - 文件需要重新编译才能生效（或重启服务）

2. **上传文件路径**:
   - 上传的文件保存在 `backend/uploads/` 目录
   - 如果目录不存在，系统会自动创建

3. **URL格式**:
   - 相对路径会自动添加 `/api` 前缀
   - 完整URL（http/https开头）会直接使用
   - 纯文件名会自动识别为静态资源

4. **图片显示**:
   - 商品列表会显示图片缩略图
   - 如果图片加载失败，会显示占位图

## 常见问题

### Q: 图片上传后无法显示？
A: 检查：
1. 后端服务是否正常运行
2. 文件是否成功上传到 `uploads` 目录
3. URL是否正确（查看浏览器Network标签）

### Q: 静态图片无法访问？
A: 检查：
1. 文件是否在 `backend/src/main/resources/static/` 目录
2. 文件名是否正确（区分大小写）
3. 是否重启了后端服务

### Q: 如何添加新的静态图片？
A: 
1. 将图片文件复制到 `backend/src/main/resources/static/` 目录
2. 重启后端服务
3. 使用文件名或完整URL即可

## API接口说明

### 上传图片接口
- **URL**: `POST /api/file/upload`
- **参数**: `file` (MultipartFile)
- **返回**: 
```json
{
  "code": 200,
  "message": "上传成功",
  "data": {
    "url": "/api/uploads/xxx.jpg",
    "filename": "xxx.jpg",
    "originalFilename": "original.jpg"
  }
}
```

### 静态资源访问
- **URL**: `GET /api/static/{filename}`
- **示例**: `GET /api/static/iphone15.png`

