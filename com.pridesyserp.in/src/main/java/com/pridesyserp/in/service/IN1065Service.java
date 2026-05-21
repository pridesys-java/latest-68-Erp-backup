
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1065Dao;
import com.pridesyserp.in.jpa.entity.InTrnIsu;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.repo.InTrnIsuRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IN1065Service {

	private final InTrnIsuRepo masterRepo;
	private final InTrndtlRepo dtlRepo;
	private final ModelService modelService;
	private final IN1065Dao dao;
	@PersistenceContext
	EntityManager entityManager;

	@Transactional
	public InTrnIsu saveTrnIsuAndTrnReceive(InTrnIsu data) {
		ObjectMapper objectMapper = new ObjectMapper();

		InTrnIsu master = objectMapper.convertValue(data, InTrnIsu.class);
		InTrnIsu masterRcv = objectMapper.convertValue(data, InTrnIsu.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			/* for Issue */
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRN_ID = dao.generateIn1065TrnId(master);
			master.ISSUED_FLAG = 10L;
			master.SPECIAL_CONVERSION_FLAG = 1L;

			master = modelService.save(masterRepo, master);

			master = getMasterForResponse(master);

			/* for Receive */
			masterRcv.REF_TRN_NO = master.TRN_NO;
			modelService.bindAccessInfoWithNoWhenInsert(master);

			masterRcv.TRNTYPE_NO = 392L;
			masterRcv.RCV_FLAG = 10L;
			masterRcv.TRN_ID = dao.generateIn1065TrnId(masterRcv);
			masterRcv = modelService.save(masterRepo, masterRcv);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(masterRepo, master);
		}

		if (masterRcv.IN_TRNDTL_ISU != null) {
			saveTrnIsuDtlAndTrnReceiveDtl(master, masterRcv);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(masterRcv);
		}

		return master;
	}

	@Transactional
	public InTrnIsu saveTrnIsuDtlAndTrnReceiveDtl(InTrnIsu master, InTrnIsu masterRcv) {

		List<InTrndtl> issueDtlList = new ArrayList<>();

		for (InTrndtl issueSingle : masterRcv.IN_TRNDTL_ISU) {

			if (issueSingle.SQL_STATE == Model.SQL_STATE_INSERT) {

				issueSingle.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(issueSingle);
				issueSingle = modelService.save(dtlRepo, issueSingle);
				entityManager.flush();
				dao.issueDtlPostInsert(master, issueSingle);

			} else if (issueSingle.SQL_STATE == Model.SQL_STATE_UPDATE) {
				issueSingle = modelService.save(dtlRepo, issueSingle);
			}

			if (issueSingle.IN_TRNDTL_RCV != null) {
				issueSingle.IN_TRNDTL_RCV = saveTrnReceiveDtl(issueSingle.IN_TRNDTL_RCV, masterRcv, issueSingle);
			}

			if (issueSingle.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.delete(issueSingle);
			}
			issueDtlList.add(issueSingle);
		}
		master.IN_TRNDTL_ISU = issueDtlList;

		return master;

	}

	@Transactional
	public List<InTrndtl> saveTrnReceiveDtl(List<InTrndtl> dtlList, InTrnIsu masterRcv, InTrndtl issueSingle) {

		List<InTrndtl> receiveDtlList = new ArrayList<>();

		for (InTrndtl receiveSingle : dtlList) {
			receiveSingle.TRN_NO = masterRcv.TRN_NO;
			receiveSingle.REF_TRND_NO = issueSingle.TRND_NO;
			if (receiveSingle.SQL_STATE == Model.SQL_STATE_INSERT) {

				modelService.bindAccessInfoWithNoWhenInsert(receiveSingle);
				receiveSingle = modelService.save(dtlRepo, receiveSingle);
				entityManager.flush();
				dao.rcvDtlPostInsert(receiveSingle);

			} else if (receiveSingle.SQL_STATE == Model.SQL_STATE_UPDATE) {
				receiveSingle = modelService.save(dtlRepo, receiveSingle);
			}
			if (receiveSingle.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.delete(receiveSingle);
			}
			receiveDtlList.add(receiveSingle);
		}

		return receiveDtlList;

	}

	public String deleteInTrn(Long TRN_NO) {
		masterRepo.deleteById(TRN_NO);

		Optional<InTrnIsu> trn = masterRepo.findById(TRN_NO);

		if (trn == null) {
			return "Data deleted";
		}

		return "Data can not deleted. check child if exist!";
	}

	public String deleteInTrnDtl(Long TRNDTL) {
		dtlRepo.deleteById(TRNDTL);

		Optional<InTrndtl> trndtl = dtlRepo.findById(TRNDTL);

		if (trndtl == null) {
			return "Data deleted";
		}

		return "Data can not deleted. check child if exist!";
	}

	public InTrnIsu getMasterForResponse(InTrnIsu master) {
		InTrnIsu masterfromDb = masterRepo.findById(master.TRN_NO)
				.orElseThrow(() -> new RuntimeException("Master not found"));
		masterfromDb.CURR_BU_NAME = master.CURR_BU_NAME;
		masterfromDb.COST_NAME = master.COST_NAME;
		masterfromDb.GROUP = master.GROUP;

		return masterfromDb;
	}

}
