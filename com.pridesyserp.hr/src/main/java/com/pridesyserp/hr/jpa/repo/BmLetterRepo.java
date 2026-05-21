package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.BmLetter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface BmLetterRepo extends JpaRepository<BmLetter, Long>{

@Modifying
    @Query(value = "DELETE FROM BM_LETTER  WHERE LETTER_NO=:LETTER_NO", nativeQuery = true)
    public void delete(@Param("LETTER_NO") Long letterNo);
}