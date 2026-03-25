package com.house.controller;

import com.house.pojo.Result;
import com.house.utils.AliOSSUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
public class UploadController {

    @Autowired
    private AliOSSUtils aliOSSUtils;

    /**
     * 上传图片
     */
    @PostMapping("/upload")
    public Result uploadImages(@RequestParam("files") MultipartFile[] files) throws IOException {

        // 调用批量上传方法
        String imageUrls = aliOSSUtils.uploadMultiple(files);

        System.out.println(imageUrls);
        return Result.success(imageUrls);
    }
}
