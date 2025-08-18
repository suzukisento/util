//package com.common.util;
//
//import io.minio.*;
//import lombok.Data;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//import org.springframework.web.multipart.MultipartFile;
//
//import javax.annotation.PostConstruct;
//import java.io.InputStream;
//import java.com.common.util.UUID;
//
//@Slf4j
//@Component
//public class MinioUtil {
//    @Value("${minio.endpoint}")
//    private String endpoint;
//
//    @Value("${minio.accessKey}")
//    private String accessKey;
//
//    @Value("${minio.secretKey}")
//    private String secretKey;
//
//    @Value("${minio.bucket}")
//    private String bucketName;
//
//    private MinioClient minioClient;
////    建立连接
//    @PostConstruct
//    public void init() {
//        minioClient = MinioClient.builder()
//                .endpoint(endpoint)
//                .credentials(accessKey, secretKey)
//                .build();
//        createBucketIfNotExists();
//    }
//    // 创建桶（bucket）如果不存在
//    private void createBucketIfNotExists() {
//        try {
//            // 检查指定的存储桶是否存在
//            // 参数: bucketName - 要检查的存储桶名称
//            // 返回值: 如果存储桶存在返回true，否则返回false
//            boolean found = minioClient.bucketExists(
//                    BucketExistsArgs.builder()
//                            .bucket(bucketName)
//                            .build()
//            );
//
//            // 如果未找到存储桶，则创建新的MinIO存储桶
//            if (!found) {
//                minioClient.makeBucket(
//                        MakeBucketArgs.builder()
//                                .bucket(bucketName)
//                                .build());
//                log.info("MinIO bucket {} created.", bucketName);
//            }
//
//        } catch (Exception e) {
//            throw new RuntimeException("创建 MinIO bucket 失败", e);
//        }
//    }
//    //        文件上传
//    public String uploadFile(MultipartFile file){
//        try {
//            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
//            InputStream inputStream = file.getInputStream();
//
////          上传文件到MinIO服务器
////          通过构建PutObjectArgs参数对象，指定存储桶名称、文件名、输入流、文件大小和内容类型等信息
//            minioClient.putObject(
//                    PutObjectArgs.builder()
//                            .bucket(bucketName)           // 设置存储桶名称
//                            .object(fileName)             // 设置文件名称
//                            .stream(inputStream,file.getSize(),-1)  // 设置文件输入流，-1表示使用默认缓冲区大小
//                            .contentType(file.getContentType())     // 设置文件的内容类型
//                            .build()
//            );
//
//              return endpoint + "/" + bucketName + "/" + fileName;
//        }catch (Exception e){
//            throw new RuntimeException("上传文件失败",e);
//
//        }
//    }
//    public void deleteFile(String objectName){
//        try{
//            minioClient.removeObject(
//                    RemoveObjectArgs.builder()
//                            .bucket(bucketName)
//                            .object(objectName)
//                            .build()
//            );
//        }catch (Exception e){
//            throw new RuntimeException("删除文件失败",e);
//        }
//
//    }
//}
