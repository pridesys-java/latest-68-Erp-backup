/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1069Dao;
import com.pridesyserp.sl.jpa.entity.SlAgingperiod;
import com.pridesyserp.sl.jpa.entity.SlCusttype;
import com.pridesyserp.sl.jpa.entity.SlCusttypeDiscountPol;
import com.pridesyserp.sl.jpa.entity.SlCusttypeinstpol;
import com.pridesyserp.sl.jpa.entity.SlCusttypeprice;
import com.pridesyserp.sl.jpa.repo.SlAgingperiodRepo;
import com.pridesyserp.sl.jpa.repo.SlCusttypeDiscountPolRepo;
import com.pridesyserp.sl.jpa.repo.SlCusttypeRepo;
import com.pridesyserp.sl.jpa.repo.SlCusttypeinstpolRepo;
import com.pridesyserp.sl.jpa.repo.SlCusttypepriceRepo;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class SL1069Service {

    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    SlCusttypeRepo masterRepo;
    @Autowired
    SlCusttypeDiscountPolRepo custtypeDiscountPolRepo;
    @Autowired
    SlCusttypepriceRepo custtypepriceRepo;

    @Autowired
    SlCusttypeinstpolRepo custtypeinstpolRepo;

    @Autowired
    SlAgingperiodRepo agingperiodRepo;

    @Autowired
    KeyDao keyDao;

    @Autowired
    SL1069Dao dao;
    
    @Autowired
    private CommonService commonService;

    @Transactional
    public Map<String, Object> saveSlCusttype(Map<String, Object> request) {
    	
    	Map<String, Object> masterData = modelService.filterByEntity(request, SlCusttype.class);
		if (request.get("DTL_LIST_CUSTTYPEINSTPOL") != null) {
			masterData.put("DTL_LIST_CUSTTYPEINSTPOL", modelService.getDtlList(request, "DTL_LIST_CUSTTYPEINSTPOL", SlCusttypeinstpol.class));
		}
		if (request.get("DTL_LIST_AGINGPERIOD") != null) {
			masterData.put("DTL_LIST_AGINGPERIOD", modelService.getDtlList(request, "DTL_LIST_AGINGPERIOD", SlAgingperiod.class));
		}
		if (request.get("DTL_LIST_CUSTTYPEPRICE") != null) {
			masterData.put("DTL_LIST_CUSTTYPEPRICE", modelService.getDtlList(request, "DTL_LIST_CUSTTYPEPRICE", SlCusttypeprice.class));
		}
		if (request.get("DTL_LIST_CUSTTYPE_DISCOUNT_POL") != null) {
			masterData.put("DTL_LIST_CUSTTYPE_DISCOUNT_POL", modelService.getDtlList(request, "DTL_LIST_CUSTTYPE_DISCOUNT_POL", SlCusttypeDiscountPol.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlCusttype master = objectMapper.convertValue(masterData, SlCusttype.class);

		master.ORIG_SQL_STATE = master.SQL_STATE;
		
		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
	        master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlCusttype.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlCusttype.class, masterData);
		}
    	
        if (master.DTL_LIST_CUSTTYPEINSTPOL != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(custtypeinstpolRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_CUSTTYPEINSTPOL"), SlCusttypeinstpol.class);
			
			request.put("DTL_LIST_CUSTTYPEINSTPOL", dtlList);
        }

        if (master.DTL_LIST_AGINGPERIOD != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(agingperiodRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_AGINGPERIOD"), SlAgingperiod.class);
			
			request.put("DTL_LIST_AGINGPERIOD", dtlList);
        }

        if (master.DTL_LIST_CUSTTYPEPRICE != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(custtypepriceRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_CUSTTYPEPRICE"), SlCusttypeprice.class);
			
			request.put("DTL_LIST_CUSTTYPEPRICE", dtlList);
        }

        if (master.DTL_LIST_CUSTTYPE_DISCOUNT_POL != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(custtypeDiscountPolRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_CUSTTYPE_DISCOUNT_POL"), SlCusttypeDiscountPol.class);
			
			request.put("DTL_LIST_CUSTTYPE_DISCOUNT_POL", dtlList);
        }

        if (master.ORIG_SQL_STATE == Model.SQL_STATE_INSERT) {

            dao.procPostCustype(master);

        }

        if (master.ORIG_SQL_STATE == Model.SQL_STATE_UPDATE) {
            dao.procPostUpdCustype(master);

        }
        return request;
    }

    @Transactional
    public boolean deleteCustype(Long custypeNo) {
        custtypeDiscountPolRepo.delete(custypeNo);
        custtypepriceRepo.delete(custypeNo);
        custtypeinstpolRepo.delete(custypeNo);

        masterRepo.deleteById(custypeNo);
        return true;
        //CUSTTYPE_NO
    }
}
