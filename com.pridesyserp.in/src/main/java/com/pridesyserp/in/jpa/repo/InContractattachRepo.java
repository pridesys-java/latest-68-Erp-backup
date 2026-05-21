package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InContractattach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InContractattachRepo extends JpaRepository<InContractattach, Long>{ @Modifying
    @Query(value = "DELETE FROM IN_CONTRACTATTACH  WHERE PURCONTRACT_NO=:PURCONTRACT_NO", nativeQuery = true)
    public void delete(@Param("PURCONTRACT_NO") Long purContactNo);
}