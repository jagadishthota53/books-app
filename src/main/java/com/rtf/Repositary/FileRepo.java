package com.rtf.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rtf.Entity.FilesEntity;

public interface FileRepo extends JpaRepository<FilesEntity,Long> {

}
