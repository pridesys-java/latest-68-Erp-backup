package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1182Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class HR1182DaoOrcl implements HR1182Dao {

    @Autowired
    SpRepo spRepo;

    @Override
    public String sendOtp(Map<String, Object> data) {

        Map result = spRepo.callProcedure(null, "PS_HR1182_SEND_OTP", data);
        return ParserUtils.getString(result, "P_MESSAGE");
    }

    @Override
    public String verifyOTP(Map<String, Object> data) {

        Map result = spRepo.callProcedure(null, "PS_HR1182_VERIFY_OTP", data);
        return ParserUtils.getString(result, "P_MESSAGE");
    }

    @Override
    public String subUnsubLoanReq(Map<String, Object> data) {

        Map result = spRepo.callProcedure(null, "PS_HR1182_SUB_UNSUB_LOANREQ", data);
        return ParserUtils.getString(result, "P_MESSAGE");

    }

}
