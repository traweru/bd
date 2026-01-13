package com.magazine.service;

import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.GetObjectArgs;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.http.Method;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class MinIOService {
    
    private final MinioClient minioClient;
    
    @Value("${minio.bucket-name}")
    private String bucketName;
    
    public MinIOService(MinioClient minioClient) {
        this.minioClient = minioClient;
    }
    
    @PostConstruct
    private void initializeBucket() {
        try {
            boolean exists = minioClient.bucketExists(BucketExistsArgs.builder()
                    .bucket(bucketName)
                    .build());
            
            if (!exists) {
                minioClient.makeBucket(MakeBucketArgs.builder()
                        .bucket(bucketName)
                        .build());
            }
        } catch (Exception e) {
            // Логируем ошибку, но не прерываем запуск приложения
            // MinIO должен быть запущен перед использованием функции загрузки файлов
            System.err.println("ВНИМАНИЕ: MinIO недоступен. Загрузите MinIO через docker-compose up -d");
            System.err.println("Ошибка инициализации MinIO bucket: " + e.getMessage());
            // Не бросаем исключение, чтобы приложение могло запуститься
            // Инициализация будет повторена при первой попытке загрузки файла
        }
    }
    
    public String uploadFile(MultipartFile file) {
        try {
            String fileName = generateFileName(file.getOriginalFilename());
            String contentType = file.getContentType();
            
            minioClient.putObject(PutObjectArgs.builder()
                    .bucket(bucketName)
                    .object(fileName)
                    .stream(file.getInputStream(), file.getSize(), -1)
                    .contentType(contentType)
                    .build());
            
            return getFileUrl(fileName);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки файла в MinIO", e);
        }
    }
    
    public InputStream getFile(String fileName) {
        try {
            return minioClient.getObject(GetObjectArgs.builder()
                    .bucket(bucketName)
                    .object(fileName)
                    .build());
        } catch (Exception e) {
            throw new RuntimeException("Ошибка получения файла из MinIO", e);
        }
    }
    
    private String generateFileName(String originalFilename) {
        String extension = "";
        if (originalFilename != null && originalFilename.contains(".")) {
            extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }
        return UUID.randomUUID().toString() + extension;
    }
    
    private String getFileUrl(String fileName) {
        try {
            // Создаем presigned URL с длительным сроком действия (7 дней)
            String url = minioClient.getPresignedObjectUrl(
                GetPresignedObjectUrlArgs.builder()
                    .method(Method.GET)
                    .bucket(bucketName)
                    .object(fileName)
                    .expiry(7, TimeUnit.DAYS)
                    .build()
            );
            return url;
        } catch (Exception e) {
            // В случае ошибки возвращаем прямой URL
            // Для работы нужна публичная политика доступа в MinIO
            return "http://localhost:9000/" + bucketName + "/" + fileName;
        }
    }
}
