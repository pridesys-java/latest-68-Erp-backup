package com.pridesyserp.ac.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ac.jpa.entity.AcBankloanPay;
import com.pridesyserp.ac.jpa.entity.AcBankloanPaydtl;
import com.pridesyserp.ac.jpa.repo.AcBankloanPayRepo;
import com.pridesyserp.ac.jpa.repo.AcBankloanPaydtlRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import lombok.RequiredArgsConstructor;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class AC1063ServiceImpl implements AC1063Service {

	private final AuthService authService;
	private final ModelService modelService;
	private final AcBankloanPayRepo masterRepo;
	private final AcBankloanPaydtlRepo dtlRepo;
	private final CommonService commonService;

	@Override
	@Transactional
	public Map<String, Object> saveAcBankloanPay(Map<String, Object> request) {
		Map<String, Object> masterData = modelService.filterByEntity(request, AcBankloanPay.class);
		ObjectMapper objectMapper = new ObjectMapper();
		AcBankloanPay master = objectMapper.convertValue(masterData, AcBankloanPay.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			if (master.BANKLOAN_PAY_NO != null) {
				DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyMM");
				String dtfDate = LocalDate.now().format(dtf);

				master.BANKLOAN_PAY_ID = "PY" + dtfDate + master.BANKLOAN_PAY_NO;
			}

			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(AcBankloanPay.class), master.pickNo());
			request.put("BANKLOAN_PAY_ID", master.BANKLOAN_PAY_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			java.util.Date now = new java.util.Date();
			SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
			String formattedDate = formatter.format(now);

			master.SS_MODIFIER = authService.getUserNo();
			master.SS_MODIFIED_ON = formattedDate.toString();
			masterData.put("SS_MODIFIER", master.SS_MODIFIER);
			masterData.put("SS_MODIFIED_ON", master.SS_MODIFIED_ON);

			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), AcBankloanPay.class, masterData);

			request.put("SS_MODIFIER", master.SS_MODIFIER);
			request.put("SS_MODIFIED_ON", master.SS_MODIFIED_ON);
		}

		if (request.get("acBankloanPaydtl") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("acBankloanPaydtl"), AcBankloanPaydtl.class);

			request.put("acBankloanPaydtl", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

}
