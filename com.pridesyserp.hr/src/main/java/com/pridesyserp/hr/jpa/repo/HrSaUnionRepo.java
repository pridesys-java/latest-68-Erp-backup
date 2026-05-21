package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSaUnion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrSaUnionRepo extends JpaRepository<HrSaUnion, Long>{@Modifying
     @Query(value = "DELETE FROM SA_UNION  WHERE THANA_NO=:THANA_NO",nativeQuery = true)
     public void deleteUnion(@Param("THANA_NO") Long thanaNo);
     
     
     @Modifying
     @Query(value = "DELETE\n" +
"FROM SA_UNION \n" +
"WHERE THANA_NO IN  (SELECT THANA_NO FROM SA_THANA WHERE DISTRICT_NO IN (SELECT LOOKUPDTL_NO \n" +
"                                                                                   FROM SA_LOOKUPDTL \n" +
"                                                                                   WHERE LOOKUPDTL_NO=:LOOKUPDTL_NO)\n" +
"            \n" +
"            )",nativeQuery = true)
     public void deleteUnionByDistrict(@Param("LOOKUPDTL_NO") Long districtNo);
}