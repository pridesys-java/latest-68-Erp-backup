
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1265Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrnIsu;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InTrnIsuRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IN1265Service {

	private final InTrnIsuRepo masterRepo;
	private final InTrndtlRepo dtlRepo;
	private final ModelService modelService;
	private final IN1265Dao dao;
	private final InItemsrlRepo dtlItemsrlRepo;
	private final InLocationRepo dtlLocationRepo;
	@PersistenceContext
	EntityManager entityManager;
	private final NamedParameterJdbcTemplate db;

	@Transactional
	public InTrnIsu saveTrnIsuAndTrnReceive(InTrnIsu data) {
		ObjectMapper objectMapper = new ObjectMapper();

		InTrnIsu masterRcv = objectMapper.convertValue(data, InTrnIsu.class);
		InTrnIsu masterIsu = objectMapper.convertValue(data, InTrnIsu.class);
		Long trnIsuPk = 0L;

		Long sqlState = masterRcv.SQL_STATE;

		if (sqlState == Model.SQL_STATE_INSERT) {
			/* for Receive */
			modelService.bindAccessInfoWithNoWhenInsert(masterRcv);

			masterRcv.TRN_ID = dao.generateIn1265TrnId(masterRcv);
			masterRcv.RCV_FLAG = 10L;
			masterIsu.ISSUED_FLAG = null;
			masterRcv.SPECIAL_CONVERSION_FLAG = 1L;
			masterRcv = modelService.save(masterRepo, masterRcv);

			/* for Issue */
			masterIsu.REF_TRN_NO = masterRcv.TRN_NO;
			masterIsu.TRNTYPE_NO = 393L;
			masterIsu.TRN_NO = masterRepo.getInTrnPK();
			masterIsu.TRN_ID = dao.generateIn1265TrnId(masterIsu);
			masterIsu.RCV_FLAG = null;
			masterIsu.ISSUED_FLAG = 10L;
			masterIsu.SPECIAL_CONVERSION_FLAG = 1L;

			masterIsu = modelService.save(masterRepo, masterIsu);

		} else if (masterRcv.SQL_STATE == Model.SQL_STATE_UPDATE) {
			masterRcv = modelService.save(masterRepo, masterRcv);
			InTrnIsu getMasterIsu = masterRepo.getInTrnByRefTrnNo(masterRcv.TRN_NO);
			modelService.save(masterRepo, getMasterIsu);
		}

		if (data.IN_TRNDTL_RCV != null) {
			masterIsu.IN_TRNDTL_RCV = saveTrnIsuAndRcv(data.IN_TRNDTL_RCV, masterRcv);
		}

		if (sqlState == Model.SQL_STATE_DELETE) {
			InTrnIsu getMasterIsu = masterRepo.getInTrnByRefTrnNo(masterRcv.TRN_NO);

			masterRepo.deleteById(getMasterIsu.TRN_NO);
			masterRepo.deleteById(masterRcv.TRN_NO);
		}

		if (sqlState == Model.SQL_STATE_INSERT) {
			masterIsu.TRN_NO = masterIsu.REF_TRN_NO;
			masterIsu.REF_TRN_NO = null;
		}

		return masterIsu;
	}

	@Transactional
	public List<InTrndtl> saveTrnIsuAndRcv(List<InTrndtl> rcvTrnDtlList, InTrnIsu masterRcv) {
		List<InTrndtl> receiveDtlList = new ArrayList<>();
		InTrndtl getTrndIssue = new InTrndtl();

		for (InTrndtl dtlRcv : rcvTrnDtlList) {
			Long dtlSqlState = 0L;
			dtlSqlState = dtlRcv.SQL_STATE;
			if (dtlRcv.SQL_STATE == Model.SQL_STATE_INSERT) {
				/* for rcv */
				dtlRcv.TRN_NO = masterRcv.REF_TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlRcv);
				dtlRcv = modelService.save(dtlRepo, dtlRcv);

			} else if (dtlRcv.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dtlRcv = modelService.save(dtlRepo, dtlRcv);
			}
			/* for isu */
			if (dtlRcv.IN_TRNDTL_ISU != null) {
				dtlRcv.IN_TRNDTL_ISU = saveTrnIsuDtlOnly(dtlRcv.IN_TRNDTL_ISU, masterRcv, dtlRcv, dtlSqlState);
			}

			if (dtlRcv.DTL_LIST_LOCATION != null) {
				dtlRcv.DTL_LIST_LOCATION = saveLocationRcvDtl(dtlRcv.DTL_LIST_LOCATION, dtlRcv);
			}
			if (dtlRcv.DTL_LIST_ITEM_SRL != null) {
				dtlRcv.DTL_LIST_ITEM_SRL = saveItemsrlRcvDtl(dtlRcv.DTL_LIST_ITEM_SRL, dtlRcv);
			}

			receiveDtlList.add(dtlRcv);

			if (dtlRcv.SQL_STATE == Model.SQL_STATE_DELETE) {
				List<InTrndtl> trndIssueList = dtlRepo.getInTrnDtlListByRefTrnDtlNo(dtlRcv.TRND_NO);

				trndIssueList.forEach(trnDtlList -> {
					dtlLocationRepo.deleteLocationChilds(trnDtlList.TRND_NO);
					dtlItemsrlRepo.deleteItemSrlChilds(trnDtlList.TRND_NO);
					dtlRepo.deleteById(trnDtlList.TRND_NO);

				});

				dtlLocationRepo.deleteLocationChilds(dtlRcv.TRND_NO);
				dtlItemsrlRepo.deleteItemSrlChilds(dtlRcv.TRND_NO);
				dtlRepo.deleteById(dtlRcv.TRND_NO);
			}

		}

		return receiveDtlList;

	}

	@Transactional
	public List<InTrndtl> saveTrnIsuDtlOnly(List<InTrndtl> isuTrnDtlList, InTrnIsu masterRcv, InTrndtl dtlRcv,
			Long dtlSqlState) {
		List<InTrndtl> trndtlIsuList = new ArrayList<>();
		InTrndtl getTrndIssue = new InTrndtl();

		if (dtlSqlState != Model.SQL_STATE_INSERT) {
			InTrnIsu getMasterIsu = masterRepo.getInTrnByRefTrnNo(masterRcv.TRN_NO);
			masterRcv.TRN_NO = getMasterIsu.TRN_NO;
		}

		for (InTrndtl dtlIsu : isuTrnDtlList) {
			if (dtlIsu.SQL_STATE == Model.SQL_STATE_INSERT) {
				/* for isu */
				dtlIsu.TRN_NO = masterRcv.TRN_NO;
				dtlIsu.REF_TRND_NO = dtlRcv.TRND_NO;
				dtlIsu = modelService.bindAccessInfoWithNoWhenInsert(dtlIsu);

				dtlIsu = modelService.save(dtlRepo, dtlIsu);

			} else if (dtlIsu.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dtlIsu = modelService.save(dtlRepo, dtlIsu);
			}

			if (dtlIsu.DTL_LIST_LOCATION != null) {
				dtlIsu.DTL_LIST_LOCATION = saveLocationIsuDtl(dtlIsu.DTL_LIST_LOCATION, dtlIsu);
			}
			if (dtlIsu.DTL_LIST_ITEM_SRL != null) {
				dtlIsu.DTL_LIST_ITEM_SRL = saveItemsrlIsuDtl(dtlIsu.DTL_LIST_ITEM_SRL, dtlIsu);
			}

			trndtlIsuList.add(dtlIsu);

			if (dtlIsu.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlLocationRepo.deleteLocationChilds(dtlIsu.TRND_NO);
				dtlItemsrlRepo.deleteItemSrlChilds(dtlIsu.TRND_NO);

				dtlRepo.deleteById(dtlIsu.TRND_NO);

			}

		}

		return trndtlIsuList;

	}

	@Transactional
	public List<InLocation> saveLocationRcvDtl(List<InLocation> locationList, InTrndtl dtlRcv) {
		List<InLocation> locationDtlList = new ArrayList<>();

		for (InLocation locationRcv : locationList) {
			InLocation locationIsu = locationRcv;

			if (locationRcv.SQL_STATE == Model.SQL_STATE_INSERT) {
				/* for rcv */
				locationRcv.TRND_NO = dtlRcv.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(locationRcv);
				locationRcv = modelService.save(dtlLocationRepo, locationRcv);

				locationDtlList.add(locationRcv);

			} else if (locationRcv.SQL_STATE == Model.SQL_STATE_UPDATE) {
				locationRcv = modelService.save(dtlLocationRepo, locationRcv);
				locationDtlList.add(locationRcv);
			}

			if (locationRcv.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlLocationRepo.deleteById(locationRcv.LOCLATIONDTL_NO);
			}

		}

		return locationDtlList;

	}

	@Transactional
	public List<InLocation> saveLocationIsuDtl(List<InLocation> locationList, InTrndtl dtlIsu) {
		List<InLocation> locationDtlList = new ArrayList<>();

		for (InLocation locationRcv : locationList) {
			InLocation locationIsu = locationRcv;

			if (locationRcv.SQL_STATE == Model.SQL_STATE_INSERT) {
				/* for isu */
				locationIsu.TRND_NO = dtlIsu.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(locationIsu);

				locationIsu = modelService.save(dtlRepo, locationIsu);

				locationDtlList.add(locationRcv);

			} else if (locationRcv.SQL_STATE == Model.SQL_STATE_UPDATE) {
				modelService.save(dtlLocationRepo, locationIsu);
				locationDtlList.add(locationRcv);
			}

			if (locationRcv.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlLocationRepo.deleteById(locationRcv.LOCLATIONDTL_NO);
			}

		}

		return locationDtlList;

	}

	@Transactional
	public List<InItemsrl> saveItemsrlRcvDtl(List<InItemsrl> rcvItemsrlDtlList, InTrndtl dtlRcv) {
		List<InItemsrl> itemsrlDtlList = new ArrayList<>();

		for (InItemsrl itemsrlRcv : rcvItemsrlDtlList) {
			InItemsrl itemsrlIsu = itemsrlRcv;

			if (itemsrlRcv.SQL_STATE == Model.SQL_STATE_INSERT) {
				/* for rcv */
				itemsrlRcv.TRND_NO = dtlRcv.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(itemsrlRcv);
				itemsrlRcv = modelService.save(dtlItemsrlRepo, itemsrlRcv);

				itemsrlDtlList.add(itemsrlRcv);

			} else if (itemsrlRcv.SQL_STATE == Model.SQL_STATE_UPDATE) {
				itemsrlRcv = modelService.save(dtlItemsrlRepo, itemsrlRcv);
				itemsrlDtlList.add(itemsrlRcv);
			}

			if (itemsrlRcv.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlItemsrlRepo.deleteById(itemsrlRcv.ITEMSRL_NO);
			}

		}

		return itemsrlDtlList;

	}

	@Transactional
	public List<InItemsrl> saveItemsrlIsuDtl(List<InItemsrl> rcvItemsrlDtlList, InTrndtl dtlIsu) {
		List<InItemsrl> itemsrlDtlList = new ArrayList<>();

		for (InItemsrl itemsrlRcv : rcvItemsrlDtlList) {
			InItemsrl itemsrlIsu = itemsrlRcv;

			if (itemsrlRcv.SQL_STATE == Model.SQL_STATE_INSERT) {

				/* for isu */
				itemsrlIsu.TRND_NO = dtlIsu.TRND_NO;
				modelService.bindAccessInfoWithNoWhenInsert(itemsrlIsu);

				itemsrlIsu = modelService.save(dtlItemsrlRepo, itemsrlIsu);

				itemsrlDtlList.add(itemsrlRcv);

			} else if (itemsrlRcv.SQL_STATE == Model.SQL_STATE_UPDATE) {
				modelService.save(dtlItemsrlRepo, itemsrlIsu);
				itemsrlDtlList.add(itemsrlRcv);
			}

			if (itemsrlRcv.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlItemsrlRepo.deleteById(itemsrlRcv.ITEMSRL_NO);
			}

		}

		return itemsrlDtlList;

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

//	public InTrnIsu getMasterForResponse(InTrnIsu master) {
//		InTrnIsu masterfromDb = masterRepo.findById(master.TRN_NO)
//				.orElseThrow(() -> new RuntimeException("Master not found"));
//		masterfromDb.CURR_BU_NAME = master.CURR_BU_NAME;
//		masterfromDb.COST_NAME = master.COST_NAME;
//		masterfromDb.GROUP = master.GROUP;
//
//		return masterfromDb;
//	}

}
