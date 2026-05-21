package com.pridesyserp.ac.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ac.dao.AC1295Dao;
import com.pridesyserp.ac.jpa.entity.AcEftschedule;
import com.pridesyserp.ac.jpa.repo.AcEftscheduleRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author pridesys
 */

@Service
@RequiredArgsConstructor
public class AC1295ServiceImpl implements AC1295Service {

	private final AcEftscheduleRepo dtlRepo;
	private final AC1295Dao ac1295Dao;
	private final ModelService modelService;
	private final CommonService commonService;

	@Transactional
	public List<Map<String, Object>> saveEftschedule(List<Map<String, Object>> dtlList) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, AcEftschedule.class);
			AcEftschedule dtl = objectMapper.convertValue(dtlData, AcEftschedule.class);

			Long eftReqDtlNo = 0L;
			if ((eftReqDtlNo != dtl.EFTREQDTL_NO) && (dtl.SQL_STATE != Model.SQL_STATE_DELETE)) {
				Long comulativeScheduleAmt = 0L;

				for (Map<String, Object> dList : dtlList) {
					Map<String, Object> dData = modelService.filterByEntity(dList, AcEftschedule.class);
					AcEftschedule d = objectMapper.convertValue(dData, AcEftschedule.class);
					if ((d.EFTREQDTL_NO == dtl.EFTREQDTL_NO) && (d.SQL_STATE != Model.SQL_STATE_DELETE)) {
						comulativeScheduleAmt = comulativeScheduleAmt + d.SCHEDULE_AMT;
					}
				}

				if (dtl.TOTAL_AMT < comulativeScheduleAmt) {
					throw new IllegalArgumentException("Comulative SCHEDULE_AMT = " + comulativeScheduleAmt
							+ " should not be greater than TOTAL_AMT = " + dtl.TOTAL_AMT + " of EFTREQDTL_NO = "
							+ dtl.EFTREQDTL_NO);
				}

				eftReqDtlNo = dtl.EFTREQDTL_NO;
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				String idFromDB = ac1295Dao.generateEftScheduleId(dtl.EFTSCHEDULE_DATE);
				dtl.EFTSCHEDULE_ID = idFromDB;
				dtl = dtlRepo.save(dtl);

				data.put(commonService.getPkName(AcEftschedule.class), dtl.pickNo());
				data.put("EFTSCHEDULE_ID", dtl.EFTSCHEDULE_ID);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), AcEftschedule.class, dtlData);
				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}

}
