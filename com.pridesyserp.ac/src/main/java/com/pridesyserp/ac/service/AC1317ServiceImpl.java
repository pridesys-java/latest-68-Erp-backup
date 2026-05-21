package com.pridesyserp.ac.service;


import com.pridesyserp.ac.jpa.entity.AcChartpriv;
import com.pridesyserp.ac.jpa.repo.AcChartprivRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author pridesys
 * @param <N>
 */

@Service
public class AC1317ServiceImpl<N> implements AC1317Service {

    private AuthService authService;
    private AcChartprivRepo repo;
    private ModelService modelService;

    @Autowired
    public AC1317ServiceImpl(AuthService authService, AcChartprivRepo repo, ModelService modelService) {
		super();
		this.authService = authService;
		this.repo = repo;
		this.modelService = modelService;
	}

    @Override
    @Transactional
    public List<AcChartpriv> saveSetup(List<AcChartpriv> data) {
    	modelService.saveDtls(repo, data);
        return data;
    }

}
