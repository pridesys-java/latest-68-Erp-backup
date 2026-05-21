package com.pridesyserp.gr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryterms;
import com.pridesyserp.gr.jpa.repo.GrSupinquirytermsRepo;
import com.pridesyserp.gr.jpa.entity.GrSupinqtermstemplate;
import com.pridesyserp.gr.jpa.entity.GrSupinqtermstemplatedtl;
import com.pridesyserp.gr.jpa.repo.GrSupinqtermstemplateRepo;
import com.pridesyserp.gr.jpa.repo.GrSupinqtermstemplatedtlRepo;


@Service
public class GR1383Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrSupinquirytermsRepo grSupinquirytermsRepo;

	@Autowired
	GrSupinqtermstemplateRepo grSupinqtermstemplateRepo;

	@Autowired
	GrSupinqtermstemplatedtlRepo grSupinqtermstemplatedtlRepo;

	@Autowired
	private CommonService commonService;

	@Transactional
	public List<GrSupinquiryterms> grSupinquiryTermsList(List<GrSupinquiryterms> data) {
		return modelService.saveDtls(grSupinquirytermsRepo, data);
	}

	@Transactional
	public GrSupinqtermstemplate grSupinquirytemplateMasterDetailsSingle(GrSupinqtermstemplate data) {

		if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
			data = modelService.save(grSupinqtermstemplateRepo, data);
		}
		if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(data);
			data = modelService.save(grSupinqtermstemplateRepo, data);
		}
		if (data.GR_SUPINQTERMSTEMPLATEDTL != null) {
			data.GR_SUPINQTERMSTEMPLATEDTL = modelService.saveDtls(grSupinqtermstemplatedtlRepo, data,
					data.GR_SUPINQTERMSTEMPLATEDTL);
		}
		if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
			grSupinqtermstemplateRepo.deleteById(data.pickNo());
		}
		return data;
	}

	@Transactional
	public List<Map<String, Object>> saveGrSupinquiryTemplateList(List<Map<String, Object>> dataList) {

		for (Map<String, Object> data : dataList) {
			ObjectMapper objectMapper = new ObjectMapper();
			Map<String, Object> dtlData = modelService.filterByEntity(data, GrSupinqtermstemplate.class);
			GrSupinqtermstemplate master = objectMapper.convertValue(dtlData, GrSupinqtermstemplate.class);

			if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(master);
				master = modelService.save(grSupinqtermstemplateRepo, master);
			} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), GrSupinqtermstemplate.class,
						dtlData);
			}

			if (data.get("GR_SUPINQTERMSTEMPLATEDTL") != null) {
				List<Map<String, Object>> list = modelService.saveDtl(grSupinqtermstemplatedtlRepo, master,
						(List<Map<String, Object>>) data.get("GR_SUPINQTERMSTEMPLATEDTL"),
						GrSupinqtermstemplatedtl.class);

				data.put("GR_SUPINQTERMSTEMPLATEDTL", list);

			}

			if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
				grSupinqtermstemplateRepo.deleteById(master.pickNo());
			}
		}
		return dataList;
	}

}
