package com.pridesyserp.ac.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ac.jpa.entity.AcVoucher;
import com.pridesyserp.ac.jpa.entity.AcVoucherdtl;
import com.pridesyserp.ac.jpa.repo.AcVoucherRepo;
import com.pridesyserp.ac.jpa.repo.AcVoucherdtlRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class AC1126ServiceImpl implements AC1126Service {

	private final ModelService modelService;
	private final AcVoucherRepo masterRepo;
	private final AcVoucherdtlRepo dtlRepo;
	private final CommonService commonService;

	@Override
	@Transactional
	public Map<String, Object> saveVoucher(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, AcVoucher.class);
		ObjectMapper objectMapper = new ObjectMapper();
		AcVoucher master = objectMapper.convertValue(masterData, AcVoucher.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(AcVoucher.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), AcVoucher.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), AcVoucherdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Override
	public boolean deleteVoucher(Long id) {
		masterRepo.deleteById(id);
		return true;
	}

	@Override
	public boolean deleteVoucherDtl(Long dtlId) {
		dtlRepo.deleteById(dtlId);
		return true;
	}

}
