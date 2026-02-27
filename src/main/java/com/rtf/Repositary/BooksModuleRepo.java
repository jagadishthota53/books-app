package com.rtf.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rtf.Entity.BooksModule;

public interface BooksModuleRepo extends JpaRepository<BooksModule, Long> {

}
