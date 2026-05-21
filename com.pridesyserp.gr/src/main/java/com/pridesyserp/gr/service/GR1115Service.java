package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrObjectNotes;
import com.pridesyserp.gr.jpa.repo.GrObjectNotesRepo;
//#IMPORT_SECTION#


@Service
public class GR1115Service {

    @Autowired
    ModelService modelService;

        @Autowired
    GrObjectNotesRepo grObjectNotesRepo;

    @Transactional
    public GrObjectNotes grObjectNotesSingle(GrObjectNotes data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grObjectNotesRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grObjectNotesRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grObjectNotesRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
