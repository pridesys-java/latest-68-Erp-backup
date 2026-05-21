package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.gr.jpa.entity.GrHsCode;
import com.pridesyserp.gr.jpa.repo.GrHsCodeRepo;
import com.pridesyserp.gr.jpa.entity.GrHsCode;
import com.pridesyserp.gr.jpa.repo.GrHsCodeRepo;
import com.pridesyserp.gr.jpa.entity.GrHsCode;
import com.pridesyserp.gr.jpa.repo.GrHsCodeRepo;
import com.pridesyserp.gr.jpa.entity.GrHsCode;
import com.pridesyserp.gr.jpa.repo.GrHsCodeRepo;
//#IMPORT_SECTION#

@Service
public class GR1129Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrHsCodeRepo grHsCodeRepo;

    @Transactional
    public List<GrHsCode> gr_hs_code(List<GrHsCode> data) {
        return modelService.saveDtls(grHsCodeRepo, data);
    }

    @Transactional
    public List<GrHsCode> grHsCodeList(List<GrHsCode> data) {
        return modelService.saveDtls(grHsCodeRepo, data);
    }

    @Transactional
    public GrHsCode grHsCodeSingle(GrHsCode data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grHsCodeRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grHsCodeRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grHsCodeRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
