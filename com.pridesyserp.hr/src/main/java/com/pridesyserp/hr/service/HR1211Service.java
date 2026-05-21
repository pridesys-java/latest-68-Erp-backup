package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.HrPensionElement;
import com.pridesyserp.hr.jpa.repo.HrPensionElementRepo;
//#IMPORT_SECTION#

@Service
public class HR1211Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrPensionElementRepo hrPensionElementRepo;

    @Transactional
    public List<HrPensionElement> hrPensionElement(List<HrPensionElement> data) {
        return modelService.saveDtls(hrPensionElementRepo, data);
    }

    //#API_SECTION#
}
