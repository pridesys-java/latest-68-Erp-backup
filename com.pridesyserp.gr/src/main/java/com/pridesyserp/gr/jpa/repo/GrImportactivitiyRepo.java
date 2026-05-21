package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrImportactivitiy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface GrImportactivitiyRepo extends JpaRepository<GrImportactivitiy, Long>{


    @Modifying
    @Query(value = "DELETE FROM GR_IMPORTACTIVITIY  WHERE IMPORT_NO=:IMPORT_NO", nativeQuery = true)
    public void delete(@Param("IMPORT_NO") Long importNo);
}
