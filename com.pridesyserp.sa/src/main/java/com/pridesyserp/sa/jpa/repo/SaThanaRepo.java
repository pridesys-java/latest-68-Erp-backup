package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaThana;
import java.sql.Date;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SaThanaRepo extends JpaRepository<SaThana, Long>{@Modifying
    @Query(value = "DELETE FROM SA_VILLAGE\n"
            + "WHERE UNION_NO IN ( SELECT A.UNION_NO\n"
            + " FROM SA_VILLAGE A, SA_UNION B\n"
            + "WHERE A.UNION_NO = B.UNION_NO\n"
            + " AND B.THANA_NO IN (SELECT THANA_NO FROM SA_THANA WHERE THANA_NO=:THANA_NO))", nativeQuery = true)
    public void deleteVillage(@Param("THANA_NO") Long thanaNo);

    
    @Modifying
     @Query(value = "DELETE FROM SA_THANA  WHERE THANA_NO=:THANA_NO",nativeQuery = true)
     public void deleteThana(@Param("THANA_NO") Long thanaNo);
     
     @Query(value = "DELETE FROM\n" +
" SA_VILLAGE \n" +
"WHERE UNION_NO IN ( SELECT B.UNION_NO\n" +
"             FROM SA_UNION B\n" +
"            WHERE B.THANA_NO IN (SELECT THANA_NO FROM SA_THANA WHERE DISTRICT_NO IN (SELECT LOOKUPDTL_NO \n" +
"                                                                                   FROM SA_LOOKUPDTL \n" +
"                                                                                   WHERE LOOKUPDTL_NO=:LOOKUPDTL_NO)))", nativeQuery = true)
    public void deleteVillageForDistrict(@Param("LOOKUPDTL_NO") Long districtNo);
     
      
    @Modifying
     @Query(value = "DDELETE FROM SA_THANA  WHERE DISTRICT_NO=:DISTRICT_NO",nativeQuery = true)
     public void deleteThanaByDistrict(@Param("DISTRICT_NO") Long districtNo);
}
