package com.sanctusdei.utils;

import com.aliyun.sdk.service.oss2.OSSClient;
import com.aliyun.sdk.service.oss2.credentials.EnvironmentVariableCredentialsProvider;
import com.aliyun.sdk.service.oss2.models.PutObjectRequest;
import com.aliyun.sdk.service.oss2.transport.BinaryData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
public class AliyunOSSOperator {

    // 方式一: 通过 @Value 注解一个属性一个属性的注入
    /*@Value("${aliyun.oss.endpoint}")
    private String endpoint;

    @Value("${aliyun.oss.bucket-name}")
    private String bucketName;

    @Value("${aliyun.oss.region}")
    private String region;*/

    @Autowired
    private AliyunOSSProperties aliyunOSSProperties;

    public String upload(byte[] content, String originalFilename) throws Exception {

        String endpoint = aliyunOSSProperties.getEndpoint();

        String bucketName = aliyunOSSProperties.getBucketName();

        String region = aliyunOSSProperties.getRegion();

        String accessKeyId = System.getenv("OSS_ACCESS_KEY_ID");
        String accessKeySecret = System.getenv("OSS_ACCESS_KEY_SECRET");

        System.out.println("OS: " + System.getProperty("os.name"));

        System.out.println("AccessKey ID: " +
                (accessKeyId != null && !accessKeyId.isBlank()));

        System.out.println("AccessKey Secret: " +
                (accessKeySecret != null && !accessKeySecret.isBlank()));

        // 1. 获取环境变量中的访问凭证
        var credentialsProvider = new EnvironmentVariableCredentialsProvider();

        // 2. 生成文件存储路径
        String dir = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyy/MM"));

        // 3. 获取文件后缀
        int index = originalFilename.lastIndexOf(".");
        String suffix = index >= 0 ? originalFilename.substring(index) : "";

        // 4. 生成唯一文件名
        String objectName = dir + "/" + UUID.randomUUID() + suffix;

        // 5. 创建 OSS V2 客户端
        try (OSSClient ossClient = OSSClient.newBuilder()
                .region(region)
                .endpoint(endpoint)
                .credentialsProvider(credentialsProvider)
                .build()) {

            // 6. 构建文件上传请求
            PutObjectRequest request = PutObjectRequest.newBuilder()
                    .bucket(bucketName)
                    .key(objectName)
                    .body(BinaryData.fromBytes(content))
                    .build();

            // 7. 上传文件
            ossClient.putObject(request);

        }

        // 8. 返回文件访问地址
        return "https://" + bucketName
                + ".oss-" + region + ".aliyuncs.com/"
                + objectName;
    }
}