package com.zzh.controller;


import com.zzh.pojo.Result;
import com.zzh.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {



    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;


    /*@PostMapping("/upload")
    public Result upload(String name, String age, MultipartFile file) throws IOException {
        log.info("上传文件: {}, {}, {}", name, age, file);
        //获取原始文件名
        String originalFilename = file.getOriginalFilename();
        //获取文件后缀
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString() + extension;

        //保存文件
        file.transferTo(new File("D:/GGBB/" + newFileName));

        return Result.success();
    }*/


    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("上传文件: {}", file.getOriginalFilename());
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传完成: {}", url);
        //返回结果
        return Result.success(url);
    }


}
