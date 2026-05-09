package com.experiment.demo.controller;

import com.experiment.demo.service.FileProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {

    @Autowired
    private FileProcessor fileProcessor;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile newFile){
        String uploadDir = "C:\\Users\\Smit.Patel\\Desktop\\Smit Codes\\PROJECT_BAPU\\SPRING\\Files\\";
        File dir = new File(uploadDir);

        if(!dir.exists()){
            dir.mkdirs();
        }
        String filePath=uploadDir+System.currentTimeMillis()+"_"+newFile.getOriginalFilename();
        File file=new File(filePath);
        try{

            newFile.transferTo(file);

            fileProcessor.importCsv(filePath);

            return ResponseEntity.ok("File Uploaded Successfully... OMGGG!!!");
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("File upload failed");
        }catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("File upload failed");
        }finally {
            if (file.exists()) {
                boolean deleted = file.delete();
                if (!deleted) {
                    System.out.println("Failed to delete file: " + filePath);
                }
            }
        }

    }
}
