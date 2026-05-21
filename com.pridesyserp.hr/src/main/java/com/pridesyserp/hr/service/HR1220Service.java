package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrIncomeTaxChallan;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.HrPensionBank;
import com.pridesyserp.hr.jpa.repo.HrIncomeTaxChallanRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionBankRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionBankBranchRepo;
//#IMPORT_SECTION#

@Service
public class HR1220Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrIncomeTaxChallanRepo hrIncomeTaxChallanRepo;

    @Transactional
    public List<HrIncomeTaxChallan> hrIncomeTax(List<HrIncomeTaxChallan> dataList) {

        for (HrIncomeTaxChallan master : dataList) {
            if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
                master = modelService.save(hrIncomeTaxChallanRepo, master);
            }
            if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
                modelService.bindAccessInfoWithNoWhenInsert(master);
                master = modelService.save(hrIncomeTaxChallanRepo, master);
            }
            if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
                hrIncomeTaxChallanRepo.deleteById(master.INCOME_TAX_CHALLAN_NO);
            }
        }

        return dataList;
    }

    //#API_SECTION#
}
