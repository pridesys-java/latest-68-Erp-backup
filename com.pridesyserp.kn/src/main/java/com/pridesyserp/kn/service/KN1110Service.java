package com.pridesyserp.kn.service;

//import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.kn.jpa.entity.KnSmptype;
import com.pridesyserp.kn.jpa.repo.KnSmptypeRepo;
//#IMPORT_SECTION#

@Service
public class KN1110Service {

	@Autowired
	ModelService modelService;

	@Autowired
	KnSmptypeRepo knSmptypeRepo;

	@Transactional
	public List<KnSmptype> knSmptypeList(List<KnSmptype> data) {
		return modelService.saveDtls(knSmptypeRepo, data);
	}

	// #API_SECTION#

}
