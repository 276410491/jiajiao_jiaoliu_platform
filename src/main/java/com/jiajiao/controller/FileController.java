package com.jiajiao.controller;

import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.mapper.UserMapper;
import com.jiajiao.utils.FileUploadUtil;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.io.IOException;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;

@Validated
@RestController
@RequestMapping("/file")
public class FileController {

    @Autowired
    private FileUploadUtil fileUploadUtil;

    @Autowired
    private UserMapper userMapper;

    @RequestMapping("/uploadAvatar")
    public ResultVO<?> uploadAvatar(@RequestParam("file") MultipartFile file){
        if (file.isEmpty()){
            return ResultVO.error("文件不能为空");
        }
        try {
            String filePath = fileUploadUtil.saveFile(file, "avatars/");
            Map<String, String> data=new HashMap<>();
            data.put("avatarUrl",filePath);
            return ResultVO.success("上传成功", data);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @RequestMapping("/deleteAvatar")
    public ResultVO<String> deleteAvatar(@RequestAttribute Long userId, @RequestParam("imagePath") @NotBlank(message = "imagePath不能为空") String imagePath){
        if (userId==null){
            return ResultVO.error("登录失效");
        }
        if (imagePath.isEmpty()){
            return ResultVO.error("请选择删除图片");
        }
        boolean success=fileUploadUtil.deleteFile(imagePath);
        if (success) {
            userMapper.deleteAvatarByUserId(userId);
            return ResultVO.success("头像删除成功");
        } else {
            return ResultVO.error("头像删除失败");
        }
    }

    @RequestMapping("/uploadImage")
    public ResultVO<?> uploadImage(@RequestParam("file") MultipartFile file){
        if (file.isEmpty()){
            return ResultVO.error("文件不能为空");
        }
        try {
            String filePath = fileUploadUtil.saveFile(file, "images/");
            Map<String, String> data=new HashMap<>();
            data.put("imageUrl","api/"+filePath);
            return ResultVO.successImage( data);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @RequestMapping("/deleteImage")
    public ResultVO<String> deleteImage(@RequestAttribute Long userId, @RequestParam("imagePath") @NotBlank(message = "imagePath不能为空") String imagePath){
        if (userId==null){
            return ResultVO.errorImage("登录失效");
        }
        if (imagePath.isEmpty()){
            return ResultVO.errorImage("请选择删除图片");
        }
        boolean success=fileUploadUtil.deleteImage(imagePath);
        if (success) {
            // 如果封面则需要在数据库中删除
            return ResultVO.successImage("图片删除成功");
        } else {
            return ResultVO.errorImage("图片删除失败");
        }
    }
}
