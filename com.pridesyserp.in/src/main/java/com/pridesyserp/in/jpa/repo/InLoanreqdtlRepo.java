package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InLoanreqdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InLoanreqdtlRepo extends JpaRepository<InLoanreqdtl, Long> {

    @Modifying
    @Query(value = "DELETE FROM IN_LOANREQDTL  WHERE REQ_NO=:REQ_NO", nativeQuery = true)
    public void delete(@Param("REQ_NO") Long reqNo);
}
