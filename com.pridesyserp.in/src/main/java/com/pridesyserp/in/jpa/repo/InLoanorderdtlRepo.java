package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InLoanorderdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InLoanorderdtlRepo extends JpaRepository<InLoanorderdtl, Long>{ @Modifying
    @Query(value = "DELETE FROM IN_LOANREQDTL  WHERE LO_NO=:LO_NO", nativeQuery = true)
    public void delete(@Param("LO_NO") Long loNo);
}