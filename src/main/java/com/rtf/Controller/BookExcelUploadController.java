package com.rtf.Controller;

import java.io.IOException;
import java.net.HttpURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.rtf.Modal.ResponseMessage;
import com.rtf.Service.BooksExcelUploadService;
import com.rtf.utility.Helper;

@RestController
public class BookExcelUploadController {

    @Autowired
    private BooksExcelUploadService booksExcelUploadService;

    @PostMapping("/uploadExcelFile")
    public ResponseEntity<ResponseMessage> uploadExcelFile(@RequestParam("file") MultipartFile file,@RequestParam("jsonData")String jsonData) throws IOException {
        
        if (Helper.checkExcelfile(file)) {
            booksExcelUploadService.uploadExcelintoDB(file);
            return ResponseEntity.ok(
                new ResponseMessage(HttpURLConnection.HTTP_OK, "SUCCESS", "Excel file saved successfully")
            );
        } else {
            return ResponseEntity.ok(
                new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, "FAILURE", "Invalid Excel file format")
            );
        }
    }
}
