package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSaPostOffice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrSaPostOfficeRepo extends JpaRepository<HrSaPostOffice, Long> {

    @Modifying
    @Query(value = "DELETE FROM SA_POST_OFFICE  WHERE THANA_NO=:THANA_NO", nativeQuery = true)
    public void deletePostOffice(@Param("THANA_NO") Long thanaNo);

    @Modifying
    @Query(value = "DELETE\n"
            + "FROM SA_POST_OFFICE\n"
            + "WHERE THANA_NO IN  (SELECT THANA_NO FROM SA_THANA WHERE DISTRICT_NO IN (SELECT LOOKUPDTL_NO \n"
            + "                                                                                   FROM SA_LOOKUPDTL \n"
            + "                                                                                   WHERE LOOKUPDTL_NO=:LOOKUPDTL_NO)\n"
            + "            \n"
            + "            )\n"
            + "       ", nativeQuery = true)
    public void deletePostOfficeByDitrict(@Param("LOOKUPDTL_NO") Long districtNo);
}
