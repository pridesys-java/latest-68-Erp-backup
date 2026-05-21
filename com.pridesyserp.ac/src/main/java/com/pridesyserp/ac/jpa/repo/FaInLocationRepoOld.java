package com.pridesyserp.ac.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pridesyserp.ac.jpa.entity.FaInLocation;

@Repository
public interface FaInLocationRepoOld extends JpaRepository<FaInLocation, Long>{

    @Modifying
    @Query(value = "DELETE FROM IN_LOCATION  WHERE TRND_NO=:TRND_NO", nativeQuery = true)
    public void delete(@Param("TRND_NO") Long trndNo);

    @Modifying
    @Query(value = " DELETE FROM IN_LOCATION\n" +
            "            WHERE TRND_NO IN ( SELECT A.TRND_NO\n" +
            "            FROM IN_LOCATION A, IN_TRNDTL B\n" +
            "            WHERE A.TRND_NO = B.TRND_NO\n" +
            "             AND B.TRN_NO IN (SELECT TRN_NO FROM IN_TRNDTL WHERE TRN_NO=:TRN_NO))", nativeQuery = true)
    public void deleteByTrnNo(@Param("TRN_NO") Long trndNo);

    @Modifying
    @Query(value = "DELETE FROM IN_LOCATION  WHERE TRND_NO=:TRND_NO", nativeQuery = true)
    public void deleteItemSrl(@Param("TRND_NO") Long trndNo);
}