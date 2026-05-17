package com.ruoyi.web.controller.village;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.RuntimeUtil;
import com.baomidou.mybatisplus.extension.api.R;
import com.ruoyi.common.core.page.TableDataInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/village/backupAndRestore"})
@RestController
/* loaded from: DataSourceBackupAndRestoreController.class */
public class DataSourceBackupAndRestoreController {
    private static final Logger log = LoggerFactory.getLogger(DataSourceBackupAndRestoreController.class);
    @Value("${backup.path}")
    private String path;
    @Value("${backup.username}")
    private String username;
    @Value("${backup.password}")
    private String password;
    @Value("${backup.dbName}")
    private String dbName;

    @GetMapping({"backup"})
    public R Backup() {
        File file = new File(this.path);
        if (!file.exists()) {
            log.info("创建文件夹 " + file.mkdir());
        }
        RuntimeUtil.execForStr(new String[]{"mysqldump -h127.0.0.1  perfect-village -r " + this.path + DateUtil.newSimpleFormat("yyyy-MM-dd-HH-mm-ss").format((Date) DateUtil.date()) + ".sql"});
        return R.ok("操作成功");
    }

    @GetMapping({"getBackup"})
    public TableDataInfo getBackup(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize) {
        List<String> list = CollUtil.toList(new File(this.path).list());
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }

    @GetMapping({"restore"})
    public R restore(@RequestParam String fileName) {
        Backup();
        StringBuilder sb = new StringBuilder();
        sb.append("mysql");
        sb.append(" -h127.0.0.1");
        sb.append(" -u" + this.username);
        sb.append(" -p" + this.password);
        sb.append(" " + this.dbName + " <");
        sb.append(this.path + fileName);
        Runtime runtime = Runtime.getRuntime();
        log.info("开始还原数据" + DateUtil.now());
        try {
            InputStream is = runtime.exec("cmd /c" + sb.toString()).getInputStream();
            BufferedReader bf = new BufferedReader(new InputStreamReader(is, "utf8"));
            while (true) {
                String line = bf.readLine();
                if (line == null) {
                    break;
                }
                System.out.println(line);
            }
            is.close();
            bf.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        log.info("还原成功！" + DateUtil.now());
        return R.ok(200);
    }
}
