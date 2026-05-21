/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1011Dao;
import com.pridesyserp.hr.jpa.entity.HrSpeallded;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * HR_1011 Special Allowance And Dedication
 */
@Repository
public class HR1011DaoOrcl implements HR1011Dao {

	private final NamedParameterJdbcTemplate db;
	@Autowired
	SpRepo spRepo;
	@Autowired
	AuthService auth;

	@Autowired
	public HR1011DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override

	 public HrSpeallded getCopyOne(HrSpeallded splAdd) {      

        Map<String, Object> pram_01 = new HashMap();
      pram_01.put("P_EMP_LIST_NO", splAdd.EMP_LIST_NO);
         // pram_01.put("P_CURRENT_BASIC", splAdd.CURRENT_BASIC);
      //   pram_01.put("P_CURRENT_GROSS", splAdd.CURRENT_GROSS);
      //   pram_01.put("P_EMP_NAME_ID", splAdd.EMP_NAME_ID);

      pram_01.put("P_APPROVED_BY", splAdd.APPROVED_BY);
      pram_01.put("P_APPROVED_BY_NAME", splAdd.APPROVED_BY_NAME);
      pram_01.put("P_SPALLDED_PER", splAdd.SPALLDED_PER);
      pram_01.put("P_PERON", splAdd.PERON);
      pram_01.put("P_PER_ON", splAdd.PER_ON);
      pram_01.put("P_MAX_AMT", splAdd.MAX_AMT);
      pram_01.put("P_AMT", splAdd.AMT);
      pram_01.put("P_GROUP_FLAG", splAdd.GROUP_FLAG);
      pram_01.put("P_EFFECTIVE_DATE", splAdd.EFFECTIVE_DATE);

      pram_01.put("P_DAY", splAdd.DAY);
      pram_01.put("P_HOUR", splAdd.HOUR);
      pram_01.put("P_DAYON", splAdd.DAYON);
      pram_01.put("P_ELEMENT_LIST", splAdd.ELEMENT_LIST);
      pram_01.put("P_EARNING_TYPE", splAdd.EARNING_TYPE);      
      pram_01.put("P_ALLDED_DATE", splAdd.ALLDED_DATE);
      pram_01.put("P_JOBRULE_APPLY", splAdd.JOBRULE_APPLY);
      
      pram_01.put("P_REMARKS", splAdd.REMARKS);
      pram_01.put("P_ROUND_DIV", splAdd.ROUND_DIV);
      pram_01.put("P_ROUND_D", splAdd.ROUND_D);
      pram_01.put("P_ROUND_U", splAdd.ROUND_U);
      
      pram_01.put("P_OUT_REF", null);

      splAdd.result = spRepo.callProcedure(null, "PG_HR1011_COPY_ONE", pram_01);
         // splAdd.RESULT_LIST = ParserUtils.getList((Map) splAdd.result, "result");
      //splAdd.RESULT_LIST = ParserUtils.getList(splAdd.result, "P_OUT_REF");
      splAdd.RESULT_LIST = ParserUtils.getList(splAdd.result, "P_OUT_REF"); 
        

      return splAdd;
  }

//     @Override
//    public void processCopy2(HrSpeallded splAdd) {
//
//        Map<String, Object> pram_01 = new HashMap();
//        pram_01.put("P_EMP_NO", splAdd.EMP_NO);
//        pram_01.put("P_CURRENT_BASIC", splAdd.CURRENT_BASIC);
//        pram_01.put("P_CURRENT_GROSS", splAdd.CURRENT_GROSS);
//        pram_01.put("P_EMP_NAME_ID", splAdd.EMP_NAME_ID);
//
//        pram_01.put("P_APPROVED_BY", splAdd.APPROVED_BY);
//        pram_01.put("P_APPROVED_BY_NAME", splAdd.APPROVED_BY_NAME);
//        pram_01.put("P_SPALLDED_PER", splAdd.SPALLDED_PER);
//        pram_01.put("P_PERON", splAdd.PERON);
//
//        pram_01.put("P_MAX_AMT", splAdd.MAX_AMT);
//        pram_01.put("P_AMT", splAdd.AMT);
//        pram_01.put("P_GROUP_FLAG", splAdd.GROUP_FLAG);
//        pram_01.put("P_EFFECTIVE_DATE", splAdd.EFFECTIVE_DATE);
//
//        pram_01.put("P_DAY", splAdd.DAY);
//        pram_01.put("P_DAYON", splAdd.DAYON);
//        pram_01.put("P_ELEMENT_LIST", splAdd.ELEMENT_LIST);
//        pram_01.put("P_ALLDED_DATE", splAdd.ALLDED_DATE);
//
//        pram_01.put("P_JOBRULE_APPLY", splAdd.JOBRULE_APPLY);
//        pram_01.put("P_OUT_REF", null);
//        splAdd.result = spRepo.callProcedure(null, "PG_HR1011_COPY_ONE", pram_01);
//
//        
//    }

	@Override
	public Map procGEtExcelSheetData(HrSpeallded data) {
		Map<String, Object> param = new HashMap();
		Map result = new HashMap();
//        param.put("P_SYSREFCURSOR", null);
		param.put("P_FILE_NAME", data.FILE_NAME);
		param.put("P_SHEET_NAME", data.SHEET_NAME);
		param.put("P_SPALLDED_NO", data.SPALLDED_NO);
		param.put("P_SESSION_NO", data.SESSION_NO);
		try {
			result = spRepo.callProcedure(null, "PG_HR1011_PB_IMPORT", param);
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
		}

//        List retData =  spRepo.callProcedureForList(null, "PG_HR1011_PB_IMPORT", param);
//        Map result = new HashMap<>(); //spRepo.loadDataListFromProcedure(null, "PG_HR1011_PB_IMPORT", param);
//        result.put("P_SYSREFCURSOR", retData);
		return result;

	}

}
