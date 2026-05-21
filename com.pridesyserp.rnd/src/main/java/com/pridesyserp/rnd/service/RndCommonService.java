package com.pridesyserp.rnd.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.CheckUtils;
import com.pridesyserp.rnd.jpa.dao.JubaTestItemDtlRepo;
import com.pridesyserp.rnd.jpa.dao.JubaTestItemRepo;
import com.pridesyserp.rnd.jpa.model.JubaTestItem;
import com.pridesyserp.rnd.jpa.model.JubaTestItemDtl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service(value = "rndCommonService")
public class RndCommonService {

    @Autowired
    JubaTestItemRepo masterRepo;
    
    @Autowired
    JubaTestItemDtlRepo dtlRepo;
    
    @Autowired
    KeyDao keyDao;
    
    @Autowired
    AuthService auth;
    
    @Autowired
    ModelService modelService; 
    
    @Autowired SpRepo spRepo;
    

    

    @Transactional
    public JubaTestItem saveItems(JubaTestItem master) {
   
        modelService.bindAccessInfoWithNoWhenInsert(master);
        modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        
        Map<String,Object> pram = new HashMap();
        pram.put("NAME", "Jubayer");
        spRepo.callProcedure("packageName","procedureName", pram);

        return  master;
    }    
    
    @Transactional
    public boolean deleteItem(JubaTestItem master) {
           dtlRepo.deleteaa(master.pickNo());
           masterRepo.deleteById(master.pickNo());
           return true;
    }
    
    @Transactional
    public JubaTestItem saveItems1(JubaTestItem master) {
   
        modelService.bindAccessInfoWithNoWhenInsert(master);
        modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        
        Map<String,Object> pram = new HashMap();
        pram.put("NAME", "Jubayer");
        spRepo.callProcedure("packageName","procedureName", pram);

        return  master;
    }    
}
