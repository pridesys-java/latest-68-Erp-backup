package com.pridesyserp.ac.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.ac.jpa.entity.AcInUom;
import com.pridesyserp.ac.jpa.repo.AcUomRepo;
import com.pridesyserp.ac.jpa.entity.InPack;
import com.pridesyserp.ac.jpa.repo.AcPackRepo;
import com.pridesyserp.ac.jpa.repo.AcPackdescRepo;
//#IMPORT_SECTION#

@Service
public class FA1308Service {

    @Autowired
    ModelService modelService;

    @Autowired
    AcUomRepo acUomRepo;

    @Transactional
    public List<AcInUom> saveInUomList(List<AcInUom> data) {
        return modelService.saveDtls(acUomRepo, data);
    }

    @Autowired
    AcPackRepo acPackRepo;

    @Autowired
    AcPackdescRepo acPackdescRepo;

    @Transactional
    public InPack saveInPackSingle(InPack data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(acPackRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(acPackRepo, data);
        }
        if (data.IN_PACKDESC != null) {
            data.IN_PACKDESC = modelService.saveDtls(acPackdescRepo, data, data.IN_PACKDESC);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            acPackRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
