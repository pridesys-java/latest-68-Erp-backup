package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPackdesc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InPackdescRepo extends JpaRepository<InPackdesc, Long>{@Modifying
    @Query(value = "DELETE FROM IN_PACKDESC  WHERE PACK_NO=:PACK_NO", nativeQuery = true)
    public void delete(@Param("PACK_NO") Long packNo);
}