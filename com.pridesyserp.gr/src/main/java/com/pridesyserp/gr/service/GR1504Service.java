package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrMachine;
import com.pridesyserp.gr.jpa.repo.GrMachineRepo;
//#IMPORT_SECTION#


@Service
public class GR1504Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrMachineRepo grMachineRepo;

    @Transactional
    public GrMachine grMachine(GrMachine data) {
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grMachineRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grMachineRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grMachineRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
