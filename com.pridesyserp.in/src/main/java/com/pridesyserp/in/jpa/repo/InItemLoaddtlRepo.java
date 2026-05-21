package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItemLoaddtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InItemLoaddtlRepo extends JpaRepository<InItemLoaddtl, Long>{@Modifying
    @Query(value = "DELETE FROM IN_ITEM_LOADDTL  WHERE LOAD_NO=:LOAD_NO", nativeQuery = true)
    public void delete(@Param("LOAD_NO") Long loadNo);
}