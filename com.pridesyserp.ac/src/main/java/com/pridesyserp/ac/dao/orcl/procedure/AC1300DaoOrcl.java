package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1300Dao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Meher Dewan
 */
@Repository
public class AC1300DaoOrcl implements AC1300Dao {

    SpRepo spRepo;
    AuthService authService;
    
    @Autowired
    public AC1300DaoOrcl(SpRepo spRepo, AuthService authService) {
		super();
		this.spRepo = spRepo;
		this.authService = authService;
	}

	@Override
	public Map saveApproval(Map<String, Object> jsonRequest) {
		
		jsonRequest.put("G_COMPANY_NO", authService.getCompanyNo());
		jsonRequest.put("G_USER_NO", authService.getUserNo());
		
        Map result = spRepo.callProcedure(null, "PG_AC1300_APPROVAL_SAVE", jsonRequest);
        return result;
	}

	


}
