package com.pridesyserp.ac.service;

import com.pridesyserp.ac.jpa.entity.AcLccosthead;
import com.pridesyserp.ac.jpa.repo.AcLccostheadRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
public class AC1303ServiceImpl implements AC1303Service {

	@Autowired
	ModelService modelService;

	@Autowired
	AcLccostheadRepo acLccostheadRepo;

	@Override
	public List<AcLccosthead> saveAcLccostHead(List<AcLccosthead> acLccostheadList) {
		acLccostheadList = modelService.saveDtls(acLccostheadRepo, acLccostheadList);
		return acLccostheadList;
	}

}
