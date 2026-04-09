package com.example.controller;
/*
 *处理文件上传下载
 * */

import cn.hutool.core.io.FileUtil;
import com.example.common.Result;
import com.example.exception.CustomerException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/files")
public class fileController {

    @PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws Exception {
        // 上传位置
        String filePath = System.getProperty("user.dir") + "/files/";//项目绝对路径
        if(!FileUtil.isDirectory(filePath)){
            FileUtil.mkdir(filePath);
        }
        byte[] bytes = file.getBytes();
        String fileName = System.currentTimeMillis()+"_"+ file.getOriginalFilename();//名称+随机数防止重复
        //String encodeFilename = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
        //写入文件
        FileUtil.writeBytes(bytes, filePath + fileName);
        String url = "http://localhost:9999/files/download/"+fileName;
        return Result.success(url);
    }




    @GetMapping("/download/{fileName}")
    public void download(@PathVariable String fileName, HttpServletResponse response) throws Exception{
        //找到文件位置
        String filePath = System.getProperty("user.dir") + "/files/";//项目绝对路径
        String realPath = filePath + fileName;
        boolean exist = FileUtil.exist(realPath);
        if(!exist){
            throw new CustomerException("文件不存在");
        }
        //读取文件字节流
        byte[] bytes = FileUtil.readBytes(realPath);
        //response.addHeader();
        ServletOutputStream os = response.getOutputStream();
        os.write(bytes);
        os.flush();
        os.close();
        //return fileName;
    }

}
