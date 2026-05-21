package com.pridesyserp.gr.service;

import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import com.pridesyserp.gr.jpa.entity.GrAccColorsizeCode;
import com.pridesyserp.gr.jpa.entity.GrAccCountrywiseCode;
import com.pridesyserp.gr.jpa.entity.GrOrderacc;
import com.pridesyserp.gr.jpa.entity.GrOrderacccolor;
import com.pridesyserp.gr.jpa.entity.GrOrderaccpo;
import com.pridesyserp.gr.jpa.repo.GrAccColorsizeCodeRepo;
import com.pridesyserp.gr.jpa.repo.GrAccCountrywiseCodeRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderaccRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderacccolorRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderaccpoRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderaccsizedtl;
import com.pridesyserp.gr.jpa.repo.GrOrderaccsizedtlRepo;

@Service
public class GR1308Service {

	@Autowired
	ModelService modelService;

	@Autowired
	GrOrderaccRepo grOrderaccRepo;

	@Autowired
	GrOrderaccsizedtlRepo grOrderaccsizedtlRepo;

	@Autowired
	GrAccColorsizeCodeRepo grAccColorsizeCodeRepo;

	@Autowired
	GrOrderacccolorRepo grOrderacccolorRepo;

	@Autowired
	GrOrderaccpoRepo grOrderaccpoRepo;

	@Autowired
	GrAccCountrywiseCodeRepo grAccCountrywiseCodeRepo;

	@Transactional
	public List<GrOrderacc> grOrderaccList(List<GrOrderacc> data) {
		return modelService.saveDtls(grOrderaccRepo, data);
	}

	@Transactional
	public List<GrOrderaccsizedtl> grOrderaccSizedtlList(List<GrOrderaccsizedtl> data) {
		return modelService.saveDtls(grOrderaccsizedtlRepo, data);
	}

	@Transactional
	public List<GrAccColorsizeCode> grAccColorsizeCodeList(List<GrAccColorsizeCode> data) {
		return modelService.saveDtls(grAccColorsizeCodeRepo, data);
	}

	@Transactional
	public List<GrOrderacccolor> grOrderacccolorList(List<GrOrderacccolor> data) {
		return modelService.saveDtls(grOrderacccolorRepo, data);
	}

	@Transactional
	public List<GrOrderaccpo> grOrderaccpoList(List<GrOrderaccpo> data) {
		return modelService.saveDtls(grOrderaccpoRepo, data);
	}

	@Transactional
	public List<Map<String, Object>> saveGrAccCountryWiseCode(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(grAccCountrywiseCodeRepo, request,
				GrAccCountrywiseCode.class);
		return response;
	}
}
