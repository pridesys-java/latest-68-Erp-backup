package com.pridesyserp.gr.service;

import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.gr.jpa.entity.GrQtnfab;
import com.pridesyserp.gr.jpa.repo.GrQtnfabRepo;
import java.util.List;

@Service
public class GR1221Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrQtnfabRepo grQtnfabRepo;

    @Transactional
    public List<GrQtnfab> grQtnfabList(List<GrQtnfab> data) {
        return modelService.saveDtls(grQtnfabRepo, data);
    }

    //#API_SECTION#

}
