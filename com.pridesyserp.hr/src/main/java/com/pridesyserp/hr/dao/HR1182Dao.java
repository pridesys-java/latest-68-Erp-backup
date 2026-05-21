package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrLoanadvreq;
import java.util.Map;

/**
 *
 * @author rajuan
 */
public interface HR1182Dao extends BaseDao {

    public String sendOtp(Map<String, Object> data);

    public String verifyOTP(Map<String, Object> data);

    public String subUnsubLoanReq(Map<String, Object> data);

}
