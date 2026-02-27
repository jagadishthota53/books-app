package com.rtf.Service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

public interface BooksExcelUploadService {

	public void uploadExcelintoDB(MultipartFile file)throws IOException;
}
