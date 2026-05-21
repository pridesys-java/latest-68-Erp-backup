/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.dao;

import com.pridesyserp.in.dto.IN1024AssetDto;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1024Dao extends BaseDao {

	Map procDataDelete(InTrndtl dtlTrn);

	Map procDataDeleteLocation(InLocation data);

	Map procInsertAsset(IN1024AssetDto asset);

	Map procUpdateAsset(IN1024AssetDto asset);

	Map procDeleteAsset(IN1024AssetDto asset);

	void procfabSrl3DataDelete(InItemsrl master);

	void procFabSrl3DataDelete(InItemsrl master);

	void procFabSrl2DataDelete(InItemsrl master);

	void procfabSrl2DataDelete(InItemsrl master);

	void procLocSrl1DataDelete(InLocation master);

	void procLocSrl0DataDelete(InLocation master);

	Map in1024TrnPreInsert(InTrn master, Map<String, Object> request);

	void in1024TrnPreUpdate(InTrn master, Map<String, Object> request);

	Map in1024TrnDtlPreUpdate(InTrn master, Map<String, Object> data);

	void in1024TrnDtlPreDelete(InTrn master, Map<String, Object> data);

	void in1024comItemsrlPreUpdate(InTrn master, Map<String, Object> trnDtlData, Map<String, Object> data);

	void in1024comItemsrlPreDelete(InTrn master, Map<String, Object> trnDtlData, Map<String, Object> data);

}
