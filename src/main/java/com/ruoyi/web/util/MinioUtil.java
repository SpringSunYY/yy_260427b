//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.util;

import com.ruoyi.web.pojo.MinioProperties;
import io.minio.BucketExistsArgs;
import io.minio.DownloadObjectArgs;
import io.minio.GetObjectArgs;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.ListObjectsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveBucketArgs;
import io.minio.RemoveObjectArgs;
import io.minio.Result;
import io.minio.StatObjectArgs;
import io.minio.StatObjectResponse;
import io.minio.errors.*;
import io.minio.http.Method;
import io.minio.messages.Item;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class MinioUtil {
    @Autowired
    @Qualifier("minioClient")
    private MinioClient client;
    @Autowired
    private MinioProperties minioProp;
//    private MinioClient httpsClient;
//
//    public MinioUtil() {
//    }

    public void createBucket(String bucketName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        try {
            boolean found = this.client.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if (!found) {
                this.client.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
            }

        } catch (Throwable ex) {
            throw ex;
        }
    }

    public void removeBucket(String bucketName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        try {
            this.client.removeBucket(RemoveBucketArgs.builder().bucket(bucketName).build());
        } catch (Throwable ex) {
            throw ex;
        }
    }

    public StatObjectResponse getObjectInfo(String bucketName, String objectName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        try {
            return this.client.statObject(StatObjectArgs.builder().bucket(bucketName).object(objectName).build());
        } catch (Throwable ex) {
            throw ex;
        }
    }

    public void putFile(String bucketName, String objectName, InputStream stream, Long fileSize, String type) throws Exception {
        this.client.putObject(PutObjectArgs.builder().bucket(bucketName).object(objectName).stream(stream, fileSize, -1L).contentType(type).build());
    }

    public Boolean folderExists(String bucketName, String prefix) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        try {
            for(Result<Item> result : this.client.listObjects(ListObjectsArgs.builder().bucket(bucketName).prefix(prefix).recursive(false).build())) {
                Item item = result.get();
                if (item.isDir()) {
                    return true;
                }
            }

            return false;
        } catch (Throwable ex) {
            throw ex;
        }
    }

    public void createFolder(String bucketName, String path) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        try {
            this.client.putObject(PutObjectArgs.builder().bucket(bucketName).object(path).stream(new ByteArrayInputStream(new byte[0]), 0L, -1L).build());
        } catch (Throwable ex) {
            throw ex;
        }
    }

    public String getObjectUrl(String bucketName, String objectName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        try {
            return this.client.getPresignedObjectUrl(GetPresignedObjectUrlArgs.builder().method(Method.GET).bucket(bucketName).object(objectName).build());
        } catch (Throwable ex) {
            throw ex;
        }
    }

    public void downloadFile(String bucketName, String fileName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        try {
            this.client.downloadObject(DownloadObjectArgs.builder().bucket(bucketName).object(fileName).filename(fileName).build());
        } catch (Throwable ex) {
            throw ex;
        }
    }

    public void removeFile(String bucketName, String fileName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        try {
            this.client.removeObject(RemoveObjectArgs.builder().bucket(bucketName).object(fileName).build());
        } catch (Throwable ex) {
            throw ex;
        }
    }

    public InputStream getObject(String bucketName, String objectName) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        try {
            boolean flag = this.client.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if (flag) {
                StatObjectResponse statObject = this.client.statObject(StatObjectArgs.builder().bucket(bucketName).object(objectName).build());
                if (statObject != null && statObject.size() > 0L) {
                    return this.client.getObject(GetObjectArgs.builder().bucket(bucketName).object(objectName).build());
                }
            }

            return null;
        } catch (Throwable ex) {
            throw ex;
        }
    }
}
