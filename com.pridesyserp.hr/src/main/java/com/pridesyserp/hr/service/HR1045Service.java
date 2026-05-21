/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.app.AppConstants;
import com.pridesyserp.hr.dto.HR1045Dto;
import com.pridesyserp.hr.jpa.entity.HrFseleaverule;
import com.pridesyserp.hr.jpa.entity.HrFsfestivalrule;
import com.pridesyserp.hr.jpa.entity.HrFsgratuitydedrule;
import com.pridesyserp.hr.jpa.entity.HrFsgratuityrule;
import com.pridesyserp.hr.jpa.entity.HrFsgratutyruleDuraSlab;
import com.pridesyserp.hr.jpa.entity.HrFsnoticerule;
import com.pridesyserp.hr.jpa.entity.HrFspfrule;
import com.pridesyserp.hr.jpa.entity.HrFssalelement;
import com.pridesyserp.hr.jpa.entity.HrFstype;
import com.pridesyserp.hr.jpa.repo.HrFseleaveruleRepo;
import com.pridesyserp.hr.jpa.repo.HrFsfestivalruleRepo;
import com.pridesyserp.hr.jpa.repo.HrFsgratuitydedruleRepo;
import com.pridesyserp.hr.jpa.repo.HrFsgratuityruleRepo;
import com.pridesyserp.hr.jpa.repo.HrFsgratutyruleDuraSlabRepo;
import com.pridesyserp.hr.jpa.repo.HrFsnoticeruleRepo;
import com.pridesyserp.hr.jpa.repo.HrFspfruleRepo;
import com.pridesyserp.hr.jpa.repo.HrFssalelementRepo;
import com.pridesyserp.hr.jpa.repo.HrFstypeRepo;

import java.sql.SQLException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.UncategorizedDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1045 Final Settlement Rule
 */
@Service
public class HR1045Service {

	@Autowired
	AuthService auth;
	@Autowired
	HrFstypeRepo masterRepo;

	@Autowired
	HrFspfruleRepo HrFspfruleRepo;

	@Autowired
	HrFseleaveruleRepo dtlFseleaveruleRepo;

	@Autowired
	HrFsgratuityruleRepo dtlsgratuityruleRepo;

	@Autowired
	HrFsgratuitydedruleRepo dtlFsgratuitydedruleRepo;

	@Autowired
	HrFssalelementRepo hrFssalelementRepo;

	@Autowired
	HrFsnoticeruleRepo hrFsnoticeruleRepo;

	@Autowired
	HrFsfestivalruleRepo hrFsfestivalruleRepo;

	@Autowired
	HrFsgratutyruleDuraSlabRepo hrFsgratutyruleDuraSlabRepo;

	@Autowired
	ModelService modelService;

	@Transactional
	public HrFstype saveFsType(HrFstype master) {

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			master = modelService.save(masterRepo, master);
		}

		if (master.GRATUITY_RULE_LIST != null) {
			for (HrFsgratuityrule fgData : master.GRATUITY_RULE_LIST) {
				if (fgData.SQL_STATE == Model.SQL_STATE_INSERT) {
					modelService.bindAccessInfoWithNoWhenInsert(fgData);
					modelService.save(dtlsgratuityruleRepo, fgData);
				} else if (fgData.SQL_STATE == Model.SQL_STATE_UPDATE) {
					modelService.save(dtlsgratuityruleRepo, fgData);
				}
				if (fgData.HR_FSGRATUITYRULE_DURA_SLAB != null) {
					fgData.HR_FSGRATUITYRULE_DURA_SLAB = modelService.saveDtls(hrFsgratutyruleDuraSlabRepo, fgData,
							fgData.HR_FSGRATUITYRULE_DURA_SLAB);
				}
			}
		}

		if (master.LEAVERULE_LIST != null) {
			master.LEAVERULE_LIST = modelService.saveDtls(dtlFseleaveruleRepo, master, master.LEAVERULE_LIST);
		}

		if (master.HR_FSPFRULE != null) {
			master.HR_FSPFRULE = modelService.saveDtls(HrFspfruleRepo, master, master.HR_FSPFRULE);
		}

		if (master.HR_FSSALELEMENT != null) {
			master.HR_FSSALELEMENT = modelService.saveDtls(hrFssalelementRepo, master, master.HR_FSSALELEMENT);
		}

		if (master.HR_FSNOTICERULE != null) {
			master.HR_FSNOTICERULE = modelService.saveDtls(hrFsnoticeruleRepo, master, master.HR_FSNOTICERULE);
		}

		if (master.HR_FSFESTIVALRULE != null) {
			master.HR_FSFESTIVALRULE = modelService.saveDtls(hrFsfestivalruleRepo, master, master.HR_FSFESTIVALRULE);
		}

		return master;
	}

	@Transactional
	public boolean delete(HrFstype master) {

		try {
			if (master.GRATUITY_RULE_LIST != null) {
				for (HrFsgratuityrule data : master.GRATUITY_RULE_LIST) {
					if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
						hrFsgratutyruleDuraSlabRepo.delete(data.FS_NO, data.JOBTITLE_NO);
						dtlsgratuityruleRepo.delete(data.FS_NO, data.JOBTITLE_NO);
					}
				}
			}

			if (master.LEAVERULE_LIST != null) {
				for (HrFseleaverule data : master.LEAVERULE_LIST) {
					if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
						dtlFseleaveruleRepo.delete(data.FS_NO, data.JOBTITLE_NO);
					}
				}
			}

			if (master.HR_FSPFRULE != null) {
				for (HrFspfrule data : master.HR_FSPFRULE) {
					if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
						HrFspfruleRepo.delete(data.FS_NO, data.JOBTITLE_NO);
					}
				}
			}

			if (master.HR_FSSALELEMENT != null) {
				for (HrFssalelement data : master.HR_FSSALELEMENT) {
					if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
						hrFssalelementRepo.delete(data.FS_NO, data.JOBTITLE_NO);
					}
				}
			}

			if (master.HR_FSNOTICERULE != null) {
				for (HrFsnoticerule data : master.HR_FSNOTICERULE) {
					if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
						hrFsnoticeruleRepo.delete(data.FS_NO, data.JOBTITLE_NO);
					}
				}
			}

			if (master.HR_FSFESTIVALRULE != null) {
				for (HrFsfestivalrule data : master.HR_FSFESTIVALRULE) {
					if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
						hrFsfestivalruleRepo.delete(data.FS_NO, data.JOBTITLE_NO);
					}
				}
			}

			if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
				masterRepo.delete(master);
			}

		} catch (Exception e) {
			return false;
		}
		return true;
	}

	@Transactional
	public List<HrFspfrule> saveJobTitlePV(List<HrFspfrule> master) {

		return modelService.saveDtls(HrFspfruleRepo, master);
	}

	@Transactional
	public List<HrFseleaverule> saveJobTitleLeave(List<HrFseleaverule> master) {

		return modelService.saveDtls(dtlFseleaveruleRepo, master);
	}

	@Transactional
	public HR1045Dto saveItems(HR1045Dto data) {

		if (data.LEAVERULE_LIST != null) {
			data.LEAVERULE_LIST = modelService.saveDtls(dtlFseleaveruleRepo, data.LEAVERULE_LIST);
		}
		if (data.GRATUITY_RULE_LIST != null) {
			if (data.GRATUITY_RULE_LIST != null) {
				for (HrFsgratuityrule fgData : data.GRATUITY_RULE_LIST) {
					if (fgData.SQL_STATE == Model.SQL_STATE_INSERT) {
						modelService.bindAccessInfoWithNoWhenInsert(fgData);
						modelService.save(dtlsgratuityruleRepo, fgData);
					} else if (fgData.SQL_STATE == Model.SQL_STATE_UPDATE) {
						modelService.save(dtlsgratuityruleRepo, fgData);
					}
					if (fgData.HR_FSGRATUITYRULE_DURA_SLAB != null) {
						fgData.HR_FSGRATUITYRULE_DURA_SLAB = modelService.saveDtls(hrFsgratutyruleDuraSlabRepo, fgData,
								fgData.HR_FSGRATUITYRULE_DURA_SLAB);
					}
				}
			}
		}

		if (data.HR_FSPFRULE != null) {
			data.HR_FSPFRULE = modelService.saveDtls(HrFspfruleRepo, data.HR_FSPFRULE);
		}
		if (data.HR_FSSALELEMENT != null) {
			data.HR_FSSALELEMENT = modelService.saveDtls(hrFssalelementRepo, data.HR_FSSALELEMENT);
		}
		if (data.HR_FSNOTICERULE != null) {
			data.HR_FSNOTICERULE = modelService.saveDtls(hrFsnoticeruleRepo, data.HR_FSNOTICERULE);
		}
		if (data.HR_FSFESTIVALRULE != null) {
			data.HR_FSFESTIVALRULE = modelService.saveDtls(hrFsfestivalruleRepo, data.HR_FSFESTIVALRULE);
		}

		return data;
	}

	public AppResponse saveHrFsgratutyruleDuraSlab(List<HrFsgratutyruleDuraSlab> listData) throws SQLException {
		try {
			listData = modelService.saveDtls(hrFsgratutyruleDuraSlabRepo, listData);
			return AppResponse.build(HttpStatus.OK).message(AppConstants.SUCCESS).body(listData);
		} catch (UncategorizedDataAccessException e) {
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).message(AppConstants.FAIL + ": " + e.getMessage()).body("");
		} catch (Exception e) {
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).message(AppConstants.FAIL + ": " + e.getMessage()).body("");
		}
	}
}
