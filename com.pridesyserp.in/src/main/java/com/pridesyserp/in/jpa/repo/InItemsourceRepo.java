package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItemsource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InItemsourceRepo extends JpaRepository<InItemsource, Long> {

    @Modifying
    @Query(value = "DELETE FROM IN_ITEMSOURCE  WHERE ITEM_NO=:ITEM_NO", nativeQuery = true)
    public void delete(@Param("ITEM_NO") Long itemNo);
}
