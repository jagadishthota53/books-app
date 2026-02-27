package com.rtf.ServiceImpl;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.rtf.Entity.BooksExcelFile;
import com.rtf.Repositary.BooksExcelFileRepo;
import com.rtf.Service.BooksExcelUploadService;
import com.rtf.utility.Helper;

@Service
public class BooksExcelUploadServiceImpl implements BooksExcelUploadService {

	@Autowired
	BooksExcelFileRepo booksExcelFileRepo;

	@Override
	public void uploadExcelintoDB(MultipartFile file) throws IOException {
		List<BooksExcelFile> excelFilesSaveDatabase = Helper.excelFilesInsertDatabase(file.getInputStream());
		booksExcelFileRepo.saveAll(excelFilesSaveDatabase);
	}

}
