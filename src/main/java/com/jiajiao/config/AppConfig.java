package com.jiajiao.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Value("${file.upload.path}")
    private String uploadPath;

    @Value("${file.upload.avatar-path}")
    private String avatarPath;

    @Value("${file.upload.allowed-types}")
    private String allowedTypes;

    @Value("${file.upload.image-path}")
    private String imagePath;

    @Value("${admin.account:}")
    private String adminAccount;

    @Value("${admin.password:}")
    private String adminPassword;


    public String getUploadPath() {
        return uploadPath;
    }

    public String getAdminAccount() {
        return adminAccount;
    }

    public String getAdminPassword() {
        return adminPassword;
    }

    public String getAvatarPath() {
        return avatarPath;
    }

    public String getAllowedTypes() {
        return allowedTypes;
    }

    public String getImagePath() {
        return imagePath;
    }
}
