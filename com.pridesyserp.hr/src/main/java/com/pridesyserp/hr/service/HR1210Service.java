package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1210Dao;
import com.pridesyserp.hr.jpa.entity.HrEmpTaxreturn;
import com.pridesyserp.hr.jpa.entity.HrEmpTaxreturnExternal;
import com.pridesyserp.hr.jpa.repo.HrEmpTaxreturnExternalRepo;
import com.pridesyserp.hr.jpa.repo.HrEmpTaxreturnRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author rajuan
 */
@Service
public class HR1210Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrEmpTaxreturnRepo internalRepo;

    @Autowired
    HrEmpTaxreturnExternalRepo externalRepo;

    @Autowired
    HR1210Dao dao;

    @Transactional
    public List<HrEmpTaxreturn> saveTaxReturnList(List<HrEmpTaxreturn> dataList) {
        return modelService.saveDtls(internalRepo, dataList);
    }

    @Transactional
    public void updatePostInsert(List<HrEmpTaxreturn> dataList) {

        for (HrEmpTaxreturn hrEmpTaxreturn : dataList) {
            dao.procPostInsert(hrEmpTaxreturn);
        }
    }

    @Transactional
    public List<HrEmpTaxreturnExternal> saveTaxReturnExternalList(List<HrEmpTaxreturnExternal> dataList) {

        return modelService.saveDtls(externalRepo, dataList);
    }

}
