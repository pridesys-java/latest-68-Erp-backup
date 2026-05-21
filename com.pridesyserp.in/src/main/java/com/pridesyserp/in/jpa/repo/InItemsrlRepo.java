package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InItemsrlRepo extends JpaRepository<InItemsrl, Long> {

	@Modifying
	@Query(value = "DELETE FROM IN_ITEMSRL  WHERE TRND_NO=:TRND_NO", nativeQuery = true)
	public void delete(@Param("TRND_NO") Long trndNo);

	@Modifying
	@Query(value = " DELETE FROM IN_ITEMSRL\n" + "            WHERE TRND_NO IN ( SELECT A.TRND_NO\n"
			+ "            FROM IN_ITEMSRL A, IN_TRNDTL B\n" + "            WHERE A.TRND_NO = B.TRND_NO\n"
			+ "             AND B.TRN_NO IN (SELECT TRN_NO FROM IN_TRNDTL WHERE TRN_NO=:TRN_NO))", nativeQuery = true)
	public void deleteByTrnNo(@Param("TRN_NO") Long trndNo);

	@Modifying
	@Query(value = "UPDATE IN_ITEMSRL_RANGE_STOCK\n" + "   SET QTY = :ISU_QTY,\n" + "       ISU_START_NO = NULL,\n"
			+ "       ISU_END_NO = NULL,\n" + "       ISU_QTY = NULL,\n" + "       ISU_ITEMSRL_NO = NULL\n"
			+ " WHERE ISU_ITEMSRL_NO = :ITEMSRL_NO", nativeQuery = true)
	public void updateItemSrlRangeStock(@Param("ISU_QTY") Double isuQty, @Param("ITEMSRL_NO") Long itemSrlNo);

	@Modifying
	@Query(value = "DELETE FROM IN_ITEMSRL \n"
			+ "WHERE TRND_NO  = :TRNDTL_NO AND ITEM_NO = :ITEM_NO", nativeQuery = true)
	public void deleteByTrnDtlNo(@Param("TRNDTL_NO") Long trnDtlNo, @Param("ITEM_NO") Long itemNo);

	@Modifying
	@Query(value = "DELETE FROM IN_ITEMSRL \n" + "WHERE  TRND_NO = :TRND_NO AND ITEM_NO = :ITEM_NO", nativeQuery = true)
	public void deleteByTrndNoItemNo(@Param("TRND_NO") Long trndNo, @Param("ITEM_NO") Long itemNo);

	@Modifying
	@Query(value = "DELETE FROM IN_ITEMSRL \n" + "WHERE TRND_NO = :TRNDTL_NO \n" + "AND 	ITEM_NO = :ITEM_NO\n"
			+ "AND 	TRNTYPE_FLAG = 'R'\n" + "AND 	BATCH_NO = :BATCH_NO\n" + "AND 	SERIAL_NO = :SERIAL_NO\n"
			+ "AND 	CURR_BU = :TRN_BU", nativeQuery = true)
	public void deleteByTrnNoItemNoTrnType(@Param("TRNDTL_NO") Long trndNo, @Param("ITEM_NO") Long itemNo,
			@Param("BATCH_NO") String batchNo, @Param("SERIAL_NO") String serialNo, @Param("TRN_BU") Long trnBu);

	@Modifying
	@Query(value = "DELETE FROM IN_ITEMSRL \n" + "WHERE TRND_NO = :TRNDTL_NO \n" + "AND 	ITEM_NO = :ITEM_NO\n"
			+ "AND 	TRNTYPE_FLAG = 'I'\n" + "AND 	BATCH_NO = :BATCH_NO\n" + "AND 	SERIAL_NO = :SERIAL_NO\n"
			+ "AND 	CURR_BU = :TRN_BU", nativeQuery = true)
	public void deleteByTrnNoItemNoTrnTypeTrnBu(@Param("TRNDTL_NO") Long trndNo, @Param("ITEM_NO") Long itemNo,
			@Param("BATCH_NO") String batchNo, @Param("SERIAL_NO") String serialNo, @Param("TRN_BU") Long trnBu);

	@Modifying
	@Query(value = "UPDATE IN_ITEMSRL_RANGE_STOCK\n" + "   SET START_NO = :ISU_START_NO,\n"
			+ "       END_NO = :ISU_END_NO,\n" + "       QTY = :ISU_QTY,\n" + "       ISU_START_NO = NULL,\n"
			+ "       ISU_END_NO = NULL,\n" + "       ISU_QTY = NULL,\n" + "       ISU_ITEMSRL_NO = NULL\n"
			+ " WHERE ISU_ITEMSRL_NO = :ITEMSRL_NO", nativeQuery = true)
	public void updateItemSrlRangeStockIn1011(@Param("ISU_START_NO") Long isuStartNo,
			@Param("ISU_END_NO") Long isuEndNo, @Param("ISU_QTY") Double isuQty, @Param("ITEMSRL_NO") Long itemSrlNo);

	@Query(value = "SELECT ITEMSRL_NO FROM ( SELECT ITEMSRL_NO FROM IN_ITEMSRL WHERE TRND_NO = :TRND_NO ) WHERE ROWNUM = 1", nativeQuery = true)
	public Long getSrlNoByRefTrndNo(@Param("TRND_NO") Long trndNo);

	@Modifying
	@Query(value = "DELETE FROM IN_ITEMSRL  WHERE TRND_NO=:TRND_NO AND TRNTYPE_FLAG='R' AND ITEM_NO=:ITEM_NO", nativeQuery = true)
	public void deleteItemSrl(@Param("TRND_NO") Long trndNo, @Param("ITEM_NO") Long itemNo);

	@Modifying
	@Query(value = "DELETE FROM IN_ITEMSRL	WHERE TRND_NO  = :TRND_NO", nativeQuery = true)
	public void deleteItemSrlChilds(@Param("TRND_NO") Long trndNo);

	@Modifying
	@Query(value = "DELETE FROM IN_ITEMSRL WHERE TRND_NO IN (SELECT TRND_NO FROM IN_TRNDTL WHERE TRN_NO = :TRN_NO)", nativeQuery = true)
	public void deleteItemSrlByTrnNo(@Param("TRN_NO") Long trnNO);
	
	@Query(value = "SELECT * FROM IN_ITEMSRL WHERE REF_ITEMSRL_NO = :ITEMSRL_NO", nativeQuery = true)
	InItemsrl getInItemsrlNoByRefItemsrlNo(@Param("ITEMSRL_NO") Long itemsrlNo);

	@Query(value = "SELECT ITEMSRL_NO FROM IN_ITEMSRL WHERE REF_ITEMSRL_NO = :ITEMSRL_NO", nativeQuery = true)
	Long getItemsrlPkByRefItemsrlNo(@Param("ITEMSRL_NO") Long itemsrlNo);
}
