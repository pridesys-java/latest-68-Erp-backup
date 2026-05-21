
package com.pridesyserp.kn.service;

import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.kn.jpa.entity.GrAccColorsizeCode;
import com.pridesyserp.kn.jpa.repo.KnAccColorsizeCodeRepo;
//#IMPORT_SECTION#


@Service
public class KN1043Service {

    @Autowired
    ModelService modelService;

    @Autowired
    KnAccColorsizeCodeRepo knAccColorsizeCodeRepo;

    @Transactional
    public List<GrAccColorsizeCode> save(List<GrAccColorsizeCode> data) {
        return modelService.saveDtls(knAccColorsizeCodeRepo, data);
    }

    //#API_SECTION#

} 


