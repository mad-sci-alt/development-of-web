package com.ebusi.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/file")
public class FileController {
    
    @Value("${file.upload.path:./uploads}")
    private String uploadPath;
    
    @Value("${server.servlet.context-path:/api}")
    private String contextPath;
    
    @PostMapping("/upload")
    public Map<String, Object> uploadFile(@RequestParam("file") MultipartFile file) {
        Map<String, Object> result = new HashMap<>();
        
        if (file.isEmpty()) {
            result.put("code", 400);
            result.put("message", "文件不能为空");
            return result;
        }
        
        try {
            // 创建上传目录
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            
            // 生成唯一文件名
            String originalFilename = file.getOriginalFilename();
            String extension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String filename = UUID.randomUUID().toString() + extension;
            
            // 保存文件
            Path filePath = Paths.get(uploadPath, filename);
            Files.write(filePath, file.getBytes());
            
            // 返回文件访问URL
            String fileUrl = contextPath + "/uploads/" + filename;
            
            Map<String, Object> dataMap = new HashMap<>();
            dataMap.put("url", fileUrl);
            dataMap.put("filename", filename);
            dataMap.put("originalFilename", originalFilename != null ? originalFilename : "");
            
            result.put("code", 200);
            result.put("message", "上传成功");
            result.put("data", dataMap);
            
            return result;
        } catch (IOException e) {
            result.put("code", 500);
            result.put("message", "文件上传失败: " + e.getMessage());
            return result;
        }
    }
    
    @GetMapping("/static/{filename}")
    public Map<String, Object> getStaticFile(@PathVariable String filename) {
        Map<String, Object> result = new HashMap<>();
        
        // 静态资源URL
        String fileUrl = contextPath + "/static/" + filename;
        
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("url", fileUrl);
        
        result.put("code", 200);
        result.put("message", "获取成功");
        result.put("data", dataMap);
        
        return result;
    }
}

