package com.ruoyi.web.controller.village;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.extension.api.R;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.util.MinioUtil;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import io.minio.errors.*;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RequestMapping({"/village/file"})
@RestController
@CrossOrigin
/* loaded from: MinioController.class */
public class MinioController {
    @Autowired
    private MinioUtil minioUtil;
    @Value("${minio.bucketName}")
    private String bucketName;
    @Value("${minio.endpoint}")
    private String endpoint;

    @PostMapping({"puts"})
    public R putFile(MultipartFile[] files) throws Exception {
        if (null == files || files.length == 0) {
            return R.failed("文件解析异常,请重试");
        }
        return upload(files);
    }

    @PostMapping({"put"})
    public R putFile(MultipartFile file) throws Exception {
        if (null == file || file.getSize() == 0) {
            return R.failed("文件解析异常,请重试");
        }
        String format = DateUtil.newSimpleFormat("yyyy-MM-dd-").format((Date) DateUtil.date());
        InputStream inputStream = file.getInputStream();
        String fileName = format + UUID.randomUUID();
        try {
            try {
                this.minioUtil.createBucket(this.bucketName);
                this.minioUtil.putFile(this.bucketName, fileName, inputStream, Long.valueOf(file.getSize()), file.getContentType());
                inputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
                inputStream.close();
            }
            return R.ok(fileName);
        } catch (Throwable th) {
            inputStream.close();
            throw th;
        }
    }

    private R upload(MultipartFile[] files) throws IOException {
        List<String> fileNames = new ArrayList<>();
        for (MultipartFile file : files) {
            if (null == file || 0 == file.getSize()) {
                return R.failed("文件解析异常,请重新选择文件上传");
            }
            String format = DateUtil.newSimpleFormat("yyyy-MM-dd-").format((Date) DateUtil.date());
            InputStream inputStream = file.getInputStream();
            String fileName = format + UUID.randomUUID();
            try {
                try {
                    this.minioUtil.createBucket(this.bucketName);
                    this.minioUtil.putFile(this.bucketName, fileName, inputStream, Long.valueOf(file.getSize()), file.getContentType());
                    inputStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                    inputStream.close();
                }
                fileNames.add(fileName);
            } catch (Throwable th) {
                inputStream.close();
                throw th;
            }
        }
        return R.ok(fileNames);
    }

    @PostMapping({"download"})
    public void downloadFile(HttpServletResponse response, String fileName) throws IOException {
        try {
            InputStream object = this.minioUtil.getObject(this.bucketName, fileName);
            IOUtils.copy(object, response.getOutputStream());
            object.close();
        } catch (Exception e) {
            throw new RuntimeException("文件已移动或已删除");
        }
    }

    @PostMapping({"remove"})
    public R removeFile(String fileName) {
        try {
            this.minioUtil.removeFile(this.bucketName, fileName);
            SetFilePathCommon.removeRedisKey(fileName);
            return R.ok("操作成功");
        } catch (Exception e) {
            return R.failed("文件删除失败:文件已移动或已删除");
        }
    }

    @PostMapping({"look"})
    public R lookFile(String fileName) throws Exception {
        return R.ok(this.minioUtil.getObjectUrl(this.bucketName, fileName));
    }
}
