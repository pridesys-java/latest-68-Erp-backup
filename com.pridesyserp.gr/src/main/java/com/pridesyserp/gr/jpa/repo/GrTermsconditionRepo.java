package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrTermscondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface GrTermsconditionRepo extends JpaRepository<GrTermscondition, Long>{@Modifying
    @Query(value = "DELETE FROM GR_TERMSCONDITION  WHERE BBLC_NO=:BBLC_NO", nativeQuery = true)
    public void delete(@Param("BBLC_NO") Long bblcNo);
}