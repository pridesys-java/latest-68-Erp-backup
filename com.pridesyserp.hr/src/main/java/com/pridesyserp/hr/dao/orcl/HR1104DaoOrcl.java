/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1104Dao;
import com.pridesyserp.hr.jpa.entity.HrProcessHead;
import com.pridesyserp.hr.jpa.repo.HrSchedulepolRepo;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * Salary Provision & Payment(HR_1104)
 */
@Repository
public class HR1104DaoOrcl  implements HR1104Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
       @Autowired
    HrSchedulepolRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    public HR1104DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    //need
       @Override
    public Map processeffectedEmp(HrProcessHead master) {

        Map<String, Object> param = new HashMap();
        param.put("P_ST_DATE", master.ST_DATE);
        param.put("P_END_DATE", master.END_DATE);
        param.put("P_HR_TYPE_NO", master.HR_TYPE_NO);
        param.put("P_JOBTYPE_NO", master.JOBTYPE_NO);
        param.put("P_BU_NO", master.BU_NO);
        param.put("P_BANKDTL_NO", master.BANKDTL_NO);
        param.put("P_COMPANY_NO", master.COMPANY_NO);

        Map result = spRepo.callProcedure(null, "PG_HR1104_EFFECTED_EMP", param);
        return result;

    }
    //need
     @Override
    public Map saveProvPostVoucher(HrProcessHead master) {

        Map<String, Object> param = new HashMap();
        param.put("P_PROCESS_NO", master.PROCESS_NO);
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_POST_FLAG", master.POST_FLAG);
        param.put("P_V_NO", master.V_NO);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_HR1104_PROV_POST_VOUCHER", param);
        return result;

    }
    
     //nees 
     @Override
    public Map savePayPostVoucher(HrProcessHead master) {

        Map<String, Object> param = new HashMap();
        param.put("P_PROCESS_NO", master.PROCESS_NO);
        param.put("P_VOUCHER_TYPE", master.VOUCHER_TYPE);
        param.put("P_PAY_POST_DATE", master.PAY_POST_DATE);
        param.put("P_PAY_POST_FLAG", master.PAY_POST_FLAG);
        param.put("P_V_NO", master.V_NO);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_HR1104_PAY_POST_VOUCHER", param);
        return result;

    }


//    @Transactional
//    public List<HrProcessHead> processeffectedEmp(List<HrProcessHead> masterList) {
//
//        for (HrProcessHead master : masterList) {
//
//            Map<String, Object> param = new HashMap();
//            param.put("P_ST_DATE", master.ST_DATE);
//            param.put("P_END_DATE", master.END_DATE);
//            param.put("P_HR_TYPE_NO", master.HR_TYPE_NO);
//            param.put("P_JOBTYPE_NO", master.JOBTYPE_NO);
//            param.put("P_BU_NO", master.BU_NO);
//            param.put("P_BANKDTL_NO", master.BANKDTL_NO);
//            param.put("P_COMPANY_NO", master.COMPANY_NO);
//
//            Map result = spRepo.callProcedure(null, "PG_HR1104_EFFECTED_EMP", param);
//            master.PAYABLE_AMT = ParserUtils.getDouble(result, "P_PAYABLE_AMT");
//            master.NET_GROSS_SALARY = ParserUtils.getDouble(result, "P_NET_GROSS_SALARY");
//
//            master.EFFECTED_EMP = ParserUtils.getLong(result, "P_EFFECTED_EMP");
//            master.TOTAL_PAYABLE_EMP = ParserUtils.getLong(result, "P_TOTAL_PAYABLE_EMP");
//
//            master.PAY_VTYPE_NO = ParserUtils.getLong(result, "P_PAY_VTYPE_NO");
//            master.VOUCHER_TYPE = ParserUtils.getString(result, "P_VOUCHER_TYPE");
//
//        }
//
//        return masterList;
//    }
    

}