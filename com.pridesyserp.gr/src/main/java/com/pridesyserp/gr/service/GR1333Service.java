package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.gr.jpa.entity.GrTnatemplate;
import com.pridesyserp.gr.jpa.repo.GrTnatemplateRepo;
import com.pridesyserp.gr.jpa.repo.GrTnatemplatedtlRepo;
import com.pridesyserp.gr.jpa.entity.GrTnaactivitygroup;
import com.pridesyserp.gr.jpa.repo.GrTnaactivitygroupRepo;
import com.pridesyserp.gr.jpa.repo.GrTnanotifyuserRepo;
import com.pridesyserp.gr.jpa.entity.GrTnausergroup;
import com.pridesyserp.gr.jpa.repo.GrTnausergroupRepo;
import com.pridesyserp.gr.jpa.repo.GrTnausergroupdtlRepo;
import lombok.RequiredArgsConstructor;
import com.pridesyserp.gr.dao.GR1333Dao;
import com.pridesyserp.gr.jpa.entity.GrTnaactivity;
import com.pridesyserp.gr.jpa.repo.GrTnaactivityRepo;
import com.pridesyserp.gr.jpa.entity.GrTnatemplateUser;
import com.pridesyserp.gr.jpa.repo.GrTnatemplateUserRepo;

@Service
@RequiredArgsConstructor
public class GR1333Service {

	private final ModelService modelService;
	private final GrTnatemplateRepo grTnatemplateRepo;
	private final GrTnatemplatedtlRepo grTnatemplatedtlRepo;
	private final GrTnausergroupRepo grTnausergroupRepo;
	private final GrTnausergroupdtlRepo grTnausergroupdtlRepo;
	private final GrTnaactivityRepo grTnaactivityRepo;
	private final GrTnanotifyuserRepo grTnanotifyuserRepo;
	private final GrTnaactivitygroupRepo grTnaactivitygroupRepo;
	private final GrTnatemplateUserRepo grTnatemplateUserRepo;
	private final GR1333Dao dao;

	@Transactional
	public GrTnatemplate grTnatemplate(GrTnatemplate data) {
		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grTnatemplateRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			data = modelService.bindAccessInfoWithNoWhenInsert(data);
			data.TNATEMPLATE_ID = dao.getTnaTemplateId();
			
			dao.gr1333TnaTemplatePreInsert(data);
			
			data = modelService.save(grTnatemplateRepo, data);
		}
		if (data.GR_TNATEMPLATEDTL != null) { 
												
			data.GR_TNATEMPLATEDTL = modelService.saveDtls(grTnatemplatedtlRepo, data, data.GR_TNATEMPLATEDTL);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grTnatemplateRepo.deleteById(data.pickNo());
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
			data.GR_TNAUSERGROUPDTL = modelService.saveDtls(grTnausergroupdtlRepo, data, data.GR_TNAUSERGROUPDTL);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grTnausergroupRepo.deleteById(data.pickNo());
		}
		return data;
	}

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
	public List<GrTnatemplateUser> grTnatemplateUserList(List<GrTnatemplateUser> data) {
		return modelService.saveDtls(grTnatemplateUserRepo, data);
	}

	// #API_SECTION#
}
