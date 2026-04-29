package com.jiajiao.utils;

import com.jiajiao.config.AppConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
@Slf4j
public class FileUploadUtil {
    
    @Autowired
    private AppConfig appConfig;
    /**
     * 生成安全的文件名
     */
    public String generateSafeFilename(String originalFilename) {
        // 1. 获取文件扩展名
        String extension = "";
        if (originalFilename.contains(".")) {
            extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        
        // 2. 验证扩展名是否允许
        if (!isAllowedExtension(extension)) {
            throw new IllegalArgumentException("不支持的文件类型: " + extension);
        }
        
        // 3. 生成唯一文件名（UUID + 时间戳 + 扩展名）
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String uuid = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        
        return String.format("%s_%s%s", timestamp, uuid, extension);
    }
    
    /**
     * 验证文件扩展名
     */
    private boolean isAllowedExtension(String extension) {
        if (extension == null || extension.isEmpty()) {
            return false;
        }
        
        // 去掉点号，转为小写
        String ext = extension.toLowerCase().replace(".", "");
        
        return appConfig.getAllowedTypes().contains(ext);
    }
    
    /**
     * 保存文件
     */
    public String saveFile(MultipartFile file,String path) throws IOException {
        // 1. 生成安全文件名
        String safeFilename = generateSafeFilename(file.getOriginalFilename());
        
        // 2. 创建存储目录
        String uploadDir = appConfig.getUploadPath()+path ;
        File directory = new File(uploadDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }
        
        // 3. 保存文件
        String filePath = uploadDir + safeFilename;
        File dest = new File(filePath);
        
        // 防止路径遍历攻击
        String canonicalPath = dest.getCanonicalPath();
        if (!canonicalPath.startsWith(new File(uploadDir).getCanonicalPath())) {
            throw new SecurityException("非法文件路径");
        }
        
        file.transferTo(dest);
        
        // 4. 返回相对路径（便于前端访问）
        return "jiajiao/"+path + safeFilename;
    }
    
    /**
     * 删除文件
     */
    public boolean deleteFile(String filePath) {
        try {
            String fullPath = appConfig.getAvatarPath();
            if (!fullPath.endsWith("/") && !fullPath.endsWith("\\")) {
                fullPath += "/";
            }
            if (filePath.startsWith("jiajiao/avatars/")) {
                filePath = filePath.substring("jiajiao/avatars/".length());
                fullPath += filePath;
            }
            System.out.println("删除路径为"+fullPath);
            File file = new File(fullPath);
            return file.delete();
        } catch (Exception e) {
            log.error("删除文件失败: {}", filePath, e);
            return false;
        }
    }

    public boolean deleteImage(String filePath) {
        try {
            String fullPath = appConfig.getImagePath();
            if (!fullPath.endsWith("/") && !fullPath.endsWith("\\")) {
                fullPath += "/";
            }
            if (filePath.startsWith("api/jiajiao/images/")) {
                filePath = filePath.substring("api/jiajiao/images/".length());
                fullPath += filePath;
            }
            System.out.println("删除路径为"+fullPath);
            File file = new File(fullPath);
            return file.delete();
        } catch (Exception e) {
            log.error("删除文件失败: {}", filePath, e);
            return false;
        }
    }

    /**
     * 生成缩略图
     */
    public String generateThumbnail(String originalPath, MultipartFile file) {
        try {
            // 使用Thumbnailator库生成缩略图
            String thumbDir = "thumb/";
            String thumbPath = saveFile(file, thumbDir);


            // Thumbnails.of(...).size(100, 100).toFile(...);

            return "/uploads/avatars/" + thumbDir + new File(thumbPath).getName();
        } catch (Exception e) {
            log.warn("生成缩略图失败", e);
            return originalPath; // 返回原图路径
        }
    }
}