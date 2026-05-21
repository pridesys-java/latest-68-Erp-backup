package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrndtl;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface InLocationRepo extends JpaRepository<InLocation, Long> {

	@Modifying
	@Query(value = "DELETE FROM IN_LOCATION  WHERE TRND_NO=:TRND_NO", nativeQuery = true)
	public void delete(@Param("TRND_NO") Long trndNo);

	@Modifying
	@Query(value = " DELETE FROM IN_LOCATION\n" + "            WHERE TRND_NO IN ( SELECT A.TRND_NO\n"
			+ "            FROM IN_LOCATION A, IN_TRNDTL B\n" + "            WHERE A.TRND_NO = B.TRND_NO\n"
			+ "             AND B.TRN_NO IN (SELECT TRN_NO FROM IN_TRNDTL WHERE TRN_NO=:TRN_NO))", nativeQuery = true)
	public void deleteByTrnNo(@Param("TRN_NO") Long trndNo);

	@Modifying
	@Query(value = "DELETE FROM IN_LOCATION  WHERE TRND_NO=:TRND_NO", nativeQuery = true)
	public void deleteItemSrl(@Param("TRND_NO") Long trndNo);

	@Query(value = "SELECT LOCLATIONDTL_NO FROM ( SELECT LOCLATIONDTL_NO FROM IN_LOCATION WHERE TRND_NO = :TRND_NO ) WHERE ROWNUM = 1", nativeQuery = true)
	public Long getLocNoByRefTrnNo(@Param("TRND_NO") Long trndNo);

	@Modifying
	@Query(value = "DELETE FROM IN_LOCATION  WHERE TRND_NO=:TRND_NO AND TRNTYPE_FLAG='R' AND ITEM_NO=:ITEM_NO AND LOCATION_NO=:LOCATION_NO", nativeQuery = true)
	public void deleteLocationByTrndNo(@Param("TRND_NO") Long trndNo, @Param("ITEM_NO") Long itemNo,
			@Param("LOCATION_NO") Long locationNo);

	@Modifying
	@Query(value = "DELETE FROM IN_LOCATION	WHERE TRND_NO  = :TRND_NO", nativeQuery = true)
	public void deleteLocationChilds(@Param("TRND_NO") Long trndNo);

	@Modifying
	@Query(value = "DELETE FROM IN_LOCATION WHERE TRND_NO IN (SELECT TRND_NO FROM IN_TRNDTL WHERE TRN_NO = :TRN_NO)", nativeQuery = true)
	public void deleteLocationByTrnNo(@Param("TRN_NO") Long trnNO);

	@Query(value = "SELECT * FROM IN_LOCATION WHERE REF_LOCLATIONDTL_NO = :LOCLATIONDTL_NO", nativeQuery = true)
	InLocation getInLocationNoByRefLocationNo(@Param("LOCLATIONDTL_NO") Long locationNo);
	
	@Query(value = "SELECT LOCLATIONDTL_NO FROM IN_LOCATION WHERE REF_LOCLATIONDTL_NO = :LOCLATIONDTL_NO", nativeQuery = true)
	Long getLocationPkByRefLocationNo(@Param("LOCLATIONDTL_NO") Long itemsrlNo);

}
