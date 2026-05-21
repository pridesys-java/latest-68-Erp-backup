package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.pridesyserp.gr.jpa.repo.GrTnanotifyuserRepo;
import com.pridesyserp.gr.jpa.entity.GrTnaactivity;
import com.pridesyserp.gr.jpa.repo.GrTnaactivityRepo;
import com.pridesyserp.gr.jpa.entity.GrTnaactivitygroup;
import com.pridesyserp.gr.jpa.repo.GrTnaactivitygroupRepo;
import com.pridesyserp.gr.jpa.entity.GrTnaactivitysubgroup;
import com.pridesyserp.gr.jpa.repo.GrTnaactivitysubgroupRepo;
import com.pridesyserp.gr.jpa.entity.GrTnaMailsetup;
import com.pridesyserp.gr.jpa.repo.GrTnaMailsetupRepo;
import com.pridesyserp.gr.jpa.entity.GrTnausergroupdtl;
import com.pridesyserp.gr.jpa.repo.GrTnausergroupdtlRepo;
import com.pridesyserp.gr.jpa.entity.GrTnausergroup;
import com.pridesyserp.gr.jpa.entity.GrUserBuyer;
import com.pridesyserp.gr.jpa.entity.GrUserBuyerDept;
import com.pridesyserp.gr.jpa.repo.GrTnausergroupRepo;
import com.pridesyserp.gr.jpa.repo.GrUserBuyerDeptRepo;
import com.pridesyserp.gr.jpa.repo.GrUserBuyerRepo;
//#IMPORT_SECTION#

@Service
public class GR1353Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrTnausergroupRepo grTnausergroupRepo;

	@Autowired
	GrTnausergroupdtlRepo grTnausergroupdtlRepo;

	@Autowired
	GrTnaactivitysubgroupRepo grTnaactivitysubgroupRepo;

	@Autowired
	GrTnaMailsetupRepo grTnaMailsetupRepo;

	@Autowired
	GrTnaactivitygroupRepo grTnaactivitygroupRepo;

	@Autowired
	GrTnanotifyuserRepo grTnanotifyuserRepo;

	@Autowired
	GrTnaactivityRepo grTnaactivityRepo;

	@Autowired
	GrUserBuyerRepo grUserBuyerRepo;

	@Autowired
	GrUserBuyerDeptRepo grUserBuyerDeptRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public GrTnaactivity grTnaactivitySingle(GrTnaactivity data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grTnaactivityRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grTnaactivityRepo, data);
		}
		if (data.GR_TNANOTIFYUSER != null) {
			data.GR_TNANOTIFYUSER = modelService.saveDtls(grTnanotifyuserRepo, data, data.GR_TNANOTIFYUSER);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grTnaactivityRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public GrTnaactivitygroup grTnaactivitygroupSingle(GrTnaactivitygroup data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grTnaactivitygroupRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grTnaactivitygroupRepo, data);
		}
		if (data.GR_TNANOTIFYUSER != null) {
			data.GR_TNANOTIFYUSER = modelService.saveDtls(grTnanotifyuserRepo, data, data.GR_TNANOTIFYUSER);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grTnaactivitygroupRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<GrTnaactivitysubgroup> grTnaactivitysubgroupList(List<GrTnaactivitysubgroup> data) {
		return modelService.saveDtls(grTnaactivitysubgroupRepo, data);
	}

	@Transactional
	public GrTnaMailsetup grTnaMailsetupSingle(GrTnaMailsetup data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grTnaMailsetupRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grTnaMailsetupRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grTnaMailsetupRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public GrTnausergroup grTnausergroupSingle(GrTnausergroup data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grTnausergroupRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);

			data.TNAUSERGROUP_ID = data.TNAUSERGROUP_NO.toString();

			data = modelService.save(grTnausergroupRepo, data);
		}
		if (data.GR_TNAUSERGROUPDTL != null) {
//            data.GR_TNAUSERGROUPDTL = modelService.saveDtls(grTnausergroupdtlRepo, data, data.GR_TNAUSERGROUPDTL);

			for (GrTnausergroupdtl gtd : data.GR_TNAUSERGROUPDTL) {

				if (gtd.SQL_STATE == Model.SQL_STATE_INSERT) {
					modelService.bindAccessInfoWithNoWhenInsert(gtd);
					gtd.TNAUSERGROUP_NO = data.TNAUSERGROUP_NO;
					gtd = modelService.save(grTnausergroupdtlRepo, gtd);
				}
				if (gtd.SQL_STATE == Model.SQL_STATE_UPDATE) {
					gtd = modelService.save(grTnausergroupdtlRepo, gtd);
				}
				if (gtd.SQL_STATE == Model.SQL_STATE_DELETE) {
					grTnausergroupdtlRepo.deleteById(gtd.pickNo());
				}

				if (gtd.GR_USER_BUYER != null) {
					for (GrUserBuyer gub : gtd.GR_USER_BUYER) {

						if (gub.SQL_STATE == Model.SQL_STATE_INSERT) {
							modelService.bindAccessInfoWithNoWhenInsert(gub);
							gub.USER_NO = gtd.TNAUSERGROUPDTL_NO;
							gub = modelService.save(grUserBuyerRepo, gub);
						}
						if (gub.SQL_STATE == Model.SQL_STATE_UPDATE) {
							gub = modelService.save(grUserBuyerRepo, gub);
						}
						if (gub.SQL_STATE == Model.SQL_STATE_DELETE) {
							grUserBuyerRepo.deleteById(gub.pickNo());
						}

						if (gub.GR_USER_BUYER_DEPT != null) {
							for (GrUserBuyerDept gubd : gub.GR_USER_BUYER_DEPT) {
								if (gubd.SQL_STATE == Model.SQL_STATE_INSERT) {
									modelService.bindAccessInfoWithNoWhenInsert(gubd);
									gubd.USER_BUYER_NO = gub.USER_BUYER_NO;
									gubd = modelService.save(grUserBuyerDeptRepo, gubd);
								}
								if (gubd.SQL_STATE == Model.SQL_STATE_UPDATE) {
									gubd = modelService.save(grUserBuyerDeptRepo, gubd);
								}
								if (gubd.SQL_STATE == Model.SQL_STATE_DELETE) {
									grUserBuyerDeptRepo.deleteById(gubd.pickNo());
								}

							}

						}

					}

				}

			}

		}

		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grTnausergroupRepo.deleteById(data.pickNo());
		}
		return data;
	}

	public List<Map<String, Object>> saveGrTnaMailsetupList(List<Map<String, Object>> data) {
		List<Map<String, Object>> response = modelService.saveDtl(grTnaMailsetupRepo, data, GrTnaMailsetup.class);
		return response;
	}

	@Transactional
	public Map<String, Object> saveGrTnaUserGroup(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, GrTnausergroup.class);
		ObjectMapper objectMapper = new ObjectMapper();
		GrTnausergroup master = objectMapper.convertValue(masterData, GrTnausergroup.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TNAUSERGROUP_ID = master.TNAUSERGROUP_NO.toString();

			master = modelService.save(grTnausergroupRepo, master);

			request.put(commonService.getPkName(GrTnausergroup.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrTnausergroup.class, masterData);
		}

		if (request.get("GR_TNAUSERGROUPDTL") != null) {
			List<Map<String, Object>> dtlList = saveTnaUserGroupDtl(master,
					(List<Map<String, Object>>) request.get("GR_TNAUSERGROUPDTL"), GrTnausergroupdtl.class);

			request.put("GR_TNAUSERGROUPDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			grTnausergroupRepo.deleteById(master.pickNo());
		}

		return request;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveTnaUserGroupDtl(GrTnausergroup master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrTnausergroupdtl dtl = objectMapper.convertValue(dtlData, GrTnausergroupdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.TNAUSERGROUP_NO = master.pickNo();
				dtl = modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(grTnausergroupdtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("TNAUSERGROUP_NO", dtl.TNAUSERGROUP_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

				responseList.add(data);
			}
			if (data.get("GR_USER_BUYER") != null) {
				List<Map<String, Object>> gDtlList = saveGrUserBuyerDtl(dtl,
						(List<Map<String, Object>>) data.get("GR_USER_BUYER"), GrUserBuyer.class);

				data.put("GR_USER_BUYER", gDtlList);
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grTnausergroupdtlRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveGrUserBuyerDtl(GrTnausergroupdtl master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			GrUserBuyer dtl = objectMapper.convertValue(dtlData, GrUserBuyer.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.TNAUSERGROUPDTL_NO = master.pickNo();
				dtl = modelService.bindAccessInfoWithNoWhenInsert(dtl);

				dtl = modelService.save(grUserBuyerRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("TNAUSERGROUPDTL_NO", dtl.TNAUSERGROUPDTL_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

				responseList.add(data);
			}
			if (data.get("GR_USER_BUYER_DEPT") != null) {
				List<Map<String, Object>> ggDtlList = modelService.saveDtl(grUserBuyerDeptRepo, dtl,
						(List<Map<String, Object>>) data.get("GR_USER_BUYER_DEPT"), GrUserBuyerDept.class);

				data.put("GR_USER_BUYER_DEPT", ggDtlList);
			}

			if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				grUserBuyerRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}
}
