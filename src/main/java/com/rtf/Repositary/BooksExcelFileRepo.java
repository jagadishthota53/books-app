package com.rtf.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rtf.Entity.BooksExcelFile;

public interface BooksExcelFileRepo extends JpaRepository<BooksExcelFile, Long> {

}
