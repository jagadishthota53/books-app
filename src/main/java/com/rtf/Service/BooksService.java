package com.rtf.Service;

import java.util.List;

import com.rtf.Entity.BooksModule;

public interface BooksService {

	BooksModule custmerSaveBooks(BooksModule booksModule);

	BooksModule getByCustmerBookid(Long id);

	List<BooksModule> custmergetAllBooks();
	
}
