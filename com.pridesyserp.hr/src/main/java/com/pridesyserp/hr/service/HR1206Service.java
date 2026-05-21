package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrDisciplinaryCase;
import com.pridesyserp.hr.jpa.entity.HrDisciplinaryResult;
import com.pridesyserp.hr.jpa.repo.HrDisciplinaryCaseRepo;
import com.pridesyserp.hr.jpa.repo.HrDisciplinaryResultRepo;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author rajuan
 */
@Service
public class HR1206Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrDisciplinaryCaseRepo masterRepo;

    @Autowired
    HrDisciplinaryResultRepo dtlRepo;

    @Transactional
    public List<HrDisciplinaryCase> saveDisciplinaryCase(List<HrDisciplinaryCase> dataList) {

        for (HrDisciplinaryCase master : dataList) {

            if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

                modelService.bindAccessInfoWithNoWhenInsert(master);
                master = modelService.save(masterRepo, master);
            }
            if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
                master = modelService.save(masterRepo, master);
            }
            if (master.SQL_STATE == Model.SQL_STATE_DELETE) {

                masterRepo.deleteById(master.DISCIPLINARY_CASE_NO);
            }

            if (master.DTL_LIST != null && master.SQL_STATE != Model.SQL_STATE_DELETE) {

                List<HrDisciplinaryResult> dtlList = new ArrayList<>();

                for (HrDisciplinaryResult dtl : master.DTL_LIST) {
                    dtl.DISCIPLINARY_CASE_NO = master.DISCIPLINARY_CASE_NO;
                    dtlList.add(dtl);
                }
                master.DTL_LIST = modelService.saveDtls(dtlRepo, master, dtlList);
            }
        }

        return dataList;
    }
}
