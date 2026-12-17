package com.sanctusdei.controller;

import com.sanctusdei.pojo.Result;
import com.sanctusdei.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Slf4j
@RestController
public class UploadController {

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {

        log.info("文件上传: {}", file.getOriginalFilename());
        // 将文件交给OSS来存储管理
        String originalFilename = file.getOriginalFilename();
        assert originalFilename != null;
        String url = aliyunOSSOperator.upload(file.getBytes(), originalFilename);
        log.info("文件上传OSS, url: {} ", url);

        return Result.success(url);

    }

}
