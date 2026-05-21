package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.PF1021Dao;
import com.pridesyserp.hr.jpa.entity.PfOpeningDtl;
import com.pridesyserp.hr.jpa.entity.PfOpeningMst;
import com.pridesyserp.hr.jpa.repo.PfOpeningDtlRepo;
import com.pridesyserp.hr.jpa.repo.PfOpeningRepo;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class PF1021Service {

    @Autowired
    ModelService modelService;
    
    @Autowired
    PF1021Dao dao;

    @Autowired
    PfOpeningRepo pfOpeningMstRepo;

    @Autowired
    PfOpeningDtlRepo pfOpeningDtlRepo;

    @Transactional
    public PfOpeningMst pfOpeningMstSingle(PfOpeningMst data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(pfOpeningMstRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            if(data.PERIOD_NO != null )
            {     modelService.bindAccessInfoWithNoWhenInsert(data);
                  data = modelService.save(pfOpeningMstRepo, data);
            }
        }    
        if (data.PfOpeningDtl != null && data.PfOpeningDtl.size()>0) {
            data.PfOpeningDtl = modelService.saveDtls(pfOpeningDtlRepo, data, data.PfOpeningDtl);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            pfOpeningMstRepo.deleteById(data.pickNo());
        }
        return data;
    }
    
    @Transactional
    public boolean delete(PfOpeningMst data) {
        dao.deleteByData(data);
        return true;
    }
    
    @Transactional
    public List<PfOpeningDtl> delete2(List<PfOpeningDtl> data) {

           try{
                data.forEach(
                        e ->{
                         dao.deleteByDtlData(e);
                        } );
           } catch(Exception e) {
               
           }
           
        return data;

    }
    

    public Map<String,Object> processData(PfOpeningMst data) {
        return dao.processData(data);
    }

    public Map<String,Object> processCheck(PfOpeningMst data) {
        return dao.processCheck(data);
    }
    
    
    

}
