package com.rtf.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rtf.Entity.Custmer;
@Repository
public interface CustmerRepo extends JpaRepository<Custmer,Long> {

}
