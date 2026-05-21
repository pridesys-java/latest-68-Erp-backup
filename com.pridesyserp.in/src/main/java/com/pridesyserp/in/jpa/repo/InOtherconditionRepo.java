package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InOthercondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InOtherconditionRepo extends JpaRepository<InOthercondition, Long>{@Modifying
    @Query(value = "DELETE FROM IN_OTHERCONDITION  WHERE PURCONTRACT_NO=:PURCONTRACT_NO", nativeQuery = true)
    public void delete(@Param("PURCONTRACT_NO") Long purContactNo);
}