package com.pridesyserp.fs.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.fs.jpa.entity.SlFairshoopCustomertype;
import com.pridesyserp.fs.jpa.repo.FsCustomertypeRepo;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class Fs1005Service {

	@Autowired
	private ModelService modelService;

	@Autowired
	private FsCustomertypeRepo customertypeRepo;

	@Transactional
	public List<Map<String, Object>> saveSlFsCustomerType(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(customertypeRepo, request, SlFairshoopCustomertype.class);
		return response;

	}

}
