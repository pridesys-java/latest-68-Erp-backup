package com.pridesyserp.in.service;

import java.util.List;
import java.util.Map;

import org.apache.commons.collections4.map.HashedMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.orcl.IN1283DaoOrcl;
import com.pridesyserp.in.dto.IN1283SplitDto;
import com.pridesyserp.in.jpa.repo.InGengatepassRepo;
import com.pridesyserp.in.jpa.repo.InGengatepassdtlRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IN1283Service {

	private final IN1283DaoOrcl dao;

	@Transactional
	public Map<String, Object> saveSplit(List<IN1283SplitDto> data) {
		StringBuilder vRefSuppofferDtlNo = new StringBuilder();
		StringBuilder vItemNo = new StringBuilder();
		StringBuilder vOfferQty = new StringBuilder();
		Long vMaxQty;

		Map<String, Object> param = new HashedMap<>();

		for (IN1283SplitDto splitData : data) {
			if (splitData.REF_SUPPOFFERDTL_NO == null) {
				throw new IllegalArgumentException("Supplier offer detail No is null");
			} else {
				vRefSuppofferDtlNo.append(",");
				vRefSuppofferDtlNo.append(splitData.REF_SUPPOFFERDTL_NO);
			}

			if (splitData.ITEM_NO == null) {
				throw new IllegalArgumentException("Item is empty");
			} else {
				vItemNo.append(",");
				vItemNo.append(splitData.ITEM_NO);
			}

			vMaxQty = (long) (splitData.MAX_OFFER_QTY != null ? splitData.MAX_OFFER_QTY : 0);
			if (splitData.OFFER_QTY == null || splitData.OFFER_QTY > vMaxQty) {
				throw new IllegalArgumentException("Qty is empty or qty is greter than Maximum Qty");
			} else {
				vOfferQty.append(",");
				vOfferQty.append(splitData.OFFER_QTY);
			}
		}

		param.put("P_COMPANY_NO", data.get(0).COMPANY_NO);
		param.put("P_BU_NO", data.get(0).BU_NO);
		param.put("P_REF_SUPPOFFER_NO", data.get(0).REF_SUPPOFFER_NO);
		param.put("V_REF_REF_SUPPOFFERDTL_NO", vRefSuppofferDtlNo.toString());
		param.put("V_ITEM_NO", vItemNo.toString());
		param.put("V_OFFER_QTY", vOfferQty.toString());

		return dao.saveSplit(param);
	}

}
