/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.dto.IN1027AssetDto;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.Date;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1027Dao extends BaseDao {

	void procCreatewoByPreq(InTrn master);

	Map procDataDelete(InTrndtl dtlTrn);

	Map processItemSrlRangeChk(InTrn master);

	void procfabSrl3DataDelete(InItemsrl master);

	void procfabSrl2DataDelete(InItemsrl master);

	void procLocSrl0DataDelete(InLocation master);

	void procLocSrl1DataDelete(InLocation master);

	Map procLocDataDelete(InLocation master);

	void procFabSrl3DataDelete(InItemsrl master);

	void procFabSrl2DataDelete(InItemsrl master);

	Map processDefaultLocQtySave(Map<String, Object> data);

	Map procInsertAsset(IN1027AssetDto asset);

	Map procUpdateAsset(IN1027AssetDto asset);

	Map procDeleteAsset(IN1027AssetDto asset);

	String customAttributeData();

	Date getTrnDate(long trnNo);

	Map<String, Object> getTrnIdAndTrnType(InTrn master);

	void locRcvQtyUpdate(Long trndNo, Double locQty);

	void srlRcvQtyUpdate(Long trndNo, Double batchQty);

}
