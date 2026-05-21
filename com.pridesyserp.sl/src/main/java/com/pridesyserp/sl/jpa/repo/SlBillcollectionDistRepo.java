package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlBillcollectionDist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SlBillcollectionDistRepo extends JpaRepository<SlBillcollectionDist, Long>{
     @Modifying
     @Query(value = "DELETE FROM SL_BILLCOLLECTION_DIST  WHERE COLL_NO=:COLL_NO",nativeQuery = true)
     public void delete(@Param("COLL_NO") Long collNo);
}