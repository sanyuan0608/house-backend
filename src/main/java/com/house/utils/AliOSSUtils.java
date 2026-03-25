package com.house.utils;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

@Component
public class AliOSSUtils {

    @Value("${aliyun.oss.endpoint}")
    private String endpoint;

    @Value("${aliyun.oss.bucketName}")
    private String bucketName;

    @Value("${aliyun.oss.accessKeyId}")
    private String accessKeyId;

    @Value("${aliyun.oss.accessKeySecret}")
    private String accessKeySecret;

    public String upload(MultipartFile file) throws IOException {

        String originalFilename = file.getOriginalFilename();
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        String fileName = UUID.randomUUID() + suffix;

        OSS ossClient = new OSSClientBuilder().build(
                endpoint,
                accessKeyId,     // 使用上面 @Value 注入的变量
                accessKeySecret
        );

        ossClient.putObject(bucketName, fileName, file.getInputStream());

        ossClient.shutdown();

        // ✅ 标准 OSS 访问地址
        return "https://" + bucketName + "." + endpoint + "/" + fileName;
    }

    public String uploadMultiple(MultipartFile[] files) throws IOException {

        if (files == null || files.length == 0) {
            return "";
        }

        StringBuilder urls = new StringBuilder();

        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                String url = upload(file);
                urls.append(url).append(",");
            }
        }

        // 去掉最后一个逗号
        urls.setLength(urls.length() - 1);

        return urls.toString();
    }
}
