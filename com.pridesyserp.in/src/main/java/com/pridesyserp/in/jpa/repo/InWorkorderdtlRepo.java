package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InWorkorderdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InWorkorderdtlRepo extends JpaRepository<InWorkorderdtl, Long>{ @Modifying
    @Query(value = "DELETE FROM IN_WORKORDERDTL  WHERE WO_NO=:WO_NO", nativeQuery = true)
    public void delete(@Param("WO_NO") Long woNo);
}
