package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InStoreuser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InStoreuserRepo extends JpaRepository<InStoreuser, Long>{@Modifying
    @Query(value = "DELETE FROM IN_STOREUSER  WHERE LOC_NO=:LOC_NO", nativeQuery = true)
    public void delete(@Param("LOC_NO") Long locNo);
}