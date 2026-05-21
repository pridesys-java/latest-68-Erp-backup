package com.pridesyserp.sa.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.dao.SA1046Dao;
import com.pridesyserp.sa.jpa.entity.SaAppset;
import com.pridesyserp.sa.jpa.entity.SaAppsetdtl;
import com.pridesyserp.sa.jpa.repo.SaAppPrivilegeRepo;
import com.pridesyserp.sa.jpa.repo.SaAppsetRepo;
import com.pridesyserp.sa.jpa.repo.SaAppsetdtlRepo;
import com.pridesyserp.sa.jpa.repo.SaAppuserRepo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author rajuan
 */
@Service
public class SA1046Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	SaAppsetRepo masterRepo;

	@Autowired
	SaAppsetdtlRepo dtlRepo;

	@Autowired
	SaAppPrivilegeRepo saAppPrivilegeRepo;

	@Autowired
	SaAppuserRepo saAppuserRepo;

	@Autowired
	SA1046Dao dao;

	@Transactional
	public SaAppset saveMaster(SaAppset master) {

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);
		}
		if (master.DTL_LIST != null) {
			List<SaAppsetdtl> list = new ArrayList<SaAppsetdtl>();
			for (SaAppsetdtl dtl : master.DTL_LIST) {
				dtl.APPSET_NO = master.APPSET_NO;
				SaAppsetdtl SaAppsetdtl = saveChild(dtl);
				list.add(SaAppsetdtl);
			}
			master.DTL_LIST = list;
		}
		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(masterRepo, master);
		}
		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return master;
	}

	@Transactional
	public SaAppsetdtl saveChild(SaAppsetdtl data) {

		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			data = modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(dtlRepo, data);
		} else if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(dtlRepo, data);
		}
		if (data.SaAppPrivilege != null) {
			data.SaAppPrivilege = modelService.saveDtls(saAppPrivilegeRepo, data, data.SaAppPrivilege);
		}
		if (data.SaAppuser != null) {
			data.SaAppuser = modelService.saveDtls(saAppuserRepo, data, data.SaAppuser);
		}

		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			dtlRepo.deleteById(data.pickNo());
		}
		return data;

	}

	@Transactional
	public boolean deleteMaster(Long appsetNo) {
		dtlRepo.delete(appsetNo);
		masterRepo.deleteById(appsetNo);
		return true;
		// APPSET_NO
	}

	@Transactional
	public boolean deleteChild(Long appsetdtlNo) {
		saAppPrivilegeRepo.delete(appsetdtlNo);
		saAppuserRepo.delete(appsetdtlNo);
		dtlRepo.deleteById(appsetdtlNo);
		return true;
		// APPSET_NO
	}

	@Transactional
	public Map procCreateBu(SaAppset master) {

		Map result = dao.procCreateBu(master);
		return result;

	}
}
