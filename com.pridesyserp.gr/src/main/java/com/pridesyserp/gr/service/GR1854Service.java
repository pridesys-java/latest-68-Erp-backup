package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1854Dao;
import com.pridesyserp.gr.dao.orcl.GR1854DaoOrcl;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.gr.jpa.entity.GrOrdercountrydtl;
import com.pridesyserp.gr.jpa.repo.GrOrdercountrydtlRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderdtl;
import com.pridesyserp.gr.jpa.repo.GrOrderdtlRepo;
import java.util.Map;
//#IMPORT_SECTION#

@Service
public class GR1854Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrOrdercountrydtlRepo grOrdercountrydtlRepo;

    @Transactional
    public List<GrOrdercountrydtl> grOrdercountrydtlList(List<GrOrdercountrydtl> data) {
        return modelService.saveDtls(grOrdercountrydtlRepo, data);
    }

    @Autowired
    GrOrderdtlRepo grOrderdtlRepo;

    @Autowired
    private GR1854DaoOrcl gR1854DaoOrcl;

    @Transactional
    public boolean grOrderdtlSingle(Map<String, Object> data) {

        gR1854DaoOrcl.update(data);

        return true;
    }

    //#API_SECTION#
}
