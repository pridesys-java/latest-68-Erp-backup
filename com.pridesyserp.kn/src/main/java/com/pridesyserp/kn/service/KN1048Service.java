package com.pridesyserp.kn.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.kn.jpa.entity.GrAllowBookcompany;
import com.pridesyserp.kn.jpa.entity.GrAtrworkComPriv;
import com.pridesyserp.kn.jpa.entity.GrCutCompanyPriv;
import com.pridesyserp.kn.jpa.entity.GrManagementboardUser;
import com.pridesyserp.kn.jpa.entity.GrMerchanboardUser;
import com.pridesyserp.kn.jpa.entity.GrPlanner;
import com.pridesyserp.kn.jpa.entity.GrUserBuyer;
import com.pridesyserp.kn.jpa.entity.GrUserProdcompany;
import com.pridesyserp.kn.jpa.entity.GrUserTnasubgroup;
import com.pridesyserp.kn.jpa.repo.KnAllowBookcompanyRepo;
import com.pridesyserp.kn.jpa.repo.KnArtFloorPrivRepo;
import com.pridesyserp.kn.jpa.repo.KnAtrworkComPrivRepo;
import com.pridesyserp.kn.jpa.repo.KnCutCompanyPrivRepo;
import com.pridesyserp.kn.jpa.repo.KnFloorPrivRepo;
import com.pridesyserp.kn.jpa.repo.KnManagementboardUserRepo;
import com.pridesyserp.kn.jpa.repo.KnMerchanboardUserRepo;
import com.pridesyserp.kn.jpa.repo.KnPlannerRepo;
import com.pridesyserp.kn.jpa.repo.KnPlannerdtlRepo;
import com.pridesyserp.kn.jpa.repo.KnUserBuyerRepo;
import com.pridesyserp.kn.jpa.repo.KnUserProdcompanyRepo;
import com.pridesyserp.kn.jpa.repo.KnUserProdlineRepo;
import com.pridesyserp.kn.jpa.repo.KnUserTnasubgroupRepo;

@Service
public class KN1048Service {

	@Autowired
	ModelService modelService;

	@Autowired
	KnUserBuyerRepo knUserBuyerRepo;

	@Transactional
	public List<GrUserBuyer> grUserBuyerList(List<GrUserBuyer> data) {
		return modelService.saveDtls(knUserBuyerRepo, data);
	}

	@Autowired
	KnMerchanboardUserRepo knMerchanboardUserRepo;

	@Transactional
	public List<GrMerchanboardUser> grMerchanboardUserList(List<GrMerchanboardUser> data) {
		return modelService.saveDtls(knMerchanboardUserRepo, data);
	}

	@Autowired
	KnManagementboardUserRepo knManagementboardUserRepo;

	@Transactional
	public List<GrManagementboardUser> grManagementboardUserList(List<GrManagementboardUser> data) {
		return modelService.saveDtls(knManagementboardUserRepo, data);
	}

	@Autowired
	KnPlannerRepo knPlannerRepo;

	@Autowired
	KnPlannerdtlRepo knPlannerdtlRepo;

	@Transactional
	public GrPlanner grPlannerDetailSingle(GrPlanner data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(knPlannerRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(knPlannerRepo, data);
		}
		if (data.GR_PLANNERDTL != null) {
			data.GR_PLANNERDTL = modelService.saveDtls(knPlannerdtlRepo, data, data.GR_PLANNERDTL);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			knPlannerRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Autowired
	KnAllowBookcompanyRepo knAllowBookcompanyRepo;

	@Transactional
	public List<GrAllowBookcompany> grAllowBookCompanyList(List<GrAllowBookcompany> data) {
		return modelService.saveDtls(knAllowBookcompanyRepo, data);
	}

	@Autowired
	KnUserProdcompanyRepo knUserProdcompanyRepo;

	@Autowired
	KnUserProdlineRepo knUserProdlineRepo;

	@Transactional
	public GrUserProdcompany grProdCompanySingle(GrUserProdcompany data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(knUserProdcompanyRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(knUserProdcompanyRepo, data);
		}
		if (data.GR_USER_PRODLINE != null) {
			data.GR_USER_PRODLINE = modelService.saveDtls(knUserProdlineRepo, data, data.GR_USER_PRODLINE);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			knUserProdcompanyRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Autowired
	KnUserTnasubgroupRepo knUserTnasubgroupRepo;

	@Transactional
	public List<GrUserTnasubgroup> grUserTnasubgroupList(List<GrUserTnasubgroup> data) {
		return modelService.saveDtls(knUserTnasubgroupRepo, data);
	}

	@Autowired
	KnCutCompanyPrivRepo knCutCompanyPrivRepo;

	@Autowired
	KnFloorPrivRepo knFloorPrivRepo;

	@Transactional
	public GrCutCompanyPriv grCutCompanyPrivSingle(GrCutCompanyPriv data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(knCutCompanyPrivRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(knCutCompanyPrivRepo, data);
		}
		if (data.GR_FLOOR_PRIV != null) {
			data.GR_FLOOR_PRIV = modelService.saveDtls(knFloorPrivRepo, data, data.GR_FLOOR_PRIV);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			knCutCompanyPrivRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Autowired
	KnAtrworkComPrivRepo knAtrworkComPrivRepo;

	@Autowired
	KnArtFloorPrivRepo knArtFloorPrivRepo;

	@Transactional
	public GrAtrworkComPriv grArtworkComPrivSingle(GrAtrworkComPriv data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(knAtrworkComPrivRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(knAtrworkComPrivRepo, data);
		}
		if (data.GR_ART_FLOOR_PRIV != null) {
			data.GR_ART_FLOOR_PRIV = modelService.saveDtls(knArtFloorPrivRepo, data, data.GR_ART_FLOOR_PRIV);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			knAtrworkComPrivRepo.deleteById(data.pickNo());
		}
		return data;
	}
}
