package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService; 
import com.pridesyserp.gr.dao.GR1336Dao;
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrOrderfab;
import com.pridesyserp.gr.jpa.repo.GrOrderfabRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderfabcolorRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderfabpoRepo;
//#IMPORT_SECTION#


@Service
public class GR1336Service {

    @Autowired
    ModelService modelService;
    
    @Autowired
    AuthService auth;

    @Autowired
    GrOrderfabRepo grOrderfabRepo;

    @Autowired
    GrOrderfabcolorRepo grOrderfabcolorRepo;

    @Autowired
    GrOrderfabpoRepo grOrderfabpoRepo;
    
    @Autowired
    GR1336Dao dao;

    @Transactional
    public GrOrderfab grOrderfabSingle(GrOrderfab data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            
             dao.updateGrOrderfab(data);

        }
//        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
//            modelService.bindAccessInfoWithNoWhenInsert(data);
//            data = modelService.save(grOrderfabRepo, data);
//        }
        if(data.GR_ORDERFABCOLOR != null){
            data.GR_ORDERFABCOLOR = modelService.saveDtls(grOrderfabcolorRepo, data, data.GR_ORDERFABCOLOR);
        }
        if(data.GR_ORDERFABPO != null){
            data.GR_ORDERFABPO = modelService.saveDtls(grOrderfabpoRepo, data, data.GR_ORDERFABPO);
        }
//        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
//            grOrderfabRepo.deleteById(data.pickNo());
//        }
        return data;
    }

    //#API_SECTION#

} 
