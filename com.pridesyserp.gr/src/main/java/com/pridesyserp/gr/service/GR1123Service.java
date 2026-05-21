package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.dao.GR1123Dao;
import com.pridesyserp.gr.jpa.entity.GrBuyerstyle;
import com.pridesyserp.gr.jpa.repo.GrBuyerstyleRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GR1123Service {

	private final ModelService modelService;
	private final GrBuyerstyleRepo grBuyerstyleRepo;
	private final CommonService commonService;
	private final GR1123Dao dao;

	@Transactional
	public GrBuyerstyle grBuyerstyle(GrBuyerstyle data) {
		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grBuyerstyleRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grBuyerstyleRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grBuyerstyleRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<Map<String, Object>> saveGrBuyerstyleList(List<Map<String, Object>> dtlList) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, GrBuyerstyle.class);
			GrBuyerstyle dtl = objectMapper.convertValue(dtlData, GrBuyerstyle.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);

				if (dtl.BUYERSTYLE_ID == null) {
					Map result = dao.gr1123BuyerstylePreInsert(dtl);

					dtl.BUYERSTYLE_ID = result.get("P_OUT_BUYERSTYLE_ID") != null
							? String.valueOf(result.get("P_OUT_BUYERSTYLE_ID"))
							: null;
				}

				dtl = modelService.save(grBuyerstyleRepo, dtl);

				data.put(commonService.getPkName(GrBuyerstyle.class), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), GrBuyerstyle.class, dtlData);
			}
			responseList.add(data);

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grBuyerstyleRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}

}
