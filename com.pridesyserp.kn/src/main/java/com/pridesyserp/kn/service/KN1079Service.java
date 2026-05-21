package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.kn.jpa.entity.KnTnatemplate;
import com.pridesyserp.kn.jpa.repo.KnTnatemplateRepo;
import com.pridesyserp.kn.jpa.repo.KnTnatemplatedtlRepo;
import com.pridesyserp.kn.jpa.entity.KnTnaactivitygroup;
import com.pridesyserp.kn.jpa.repo.KnTnaactivitygroupRepo;
import com.pridesyserp.kn.jpa.repo.KnTnanotifyuserRepo;
import com.pridesyserp.kn.jpa.entity.KnTnausergroup;
import com.pridesyserp.kn.jpa.repo.KnTnausergroupRepo;
import com.pridesyserp.kn.jpa.repo.KnTnausergroupdtlRepo;
import com.pridesyserp.kn.jpa.entity.KnTnaactivity;
import com.pridesyserp.kn.jpa.repo.KnTnaactivityRepo;
//import com.pridesyserp.kn.jpa.repo.KnTnaactivitygroupRepo;
import com.pridesyserp.kn.jpa.entity.KnTnatemplateUser;
import com.pridesyserp.kn.jpa.repo.KnTnatemplateUserRepo;
//#IMPORT_SECTION#

@Service
public class KN1079Service {

    @Autowired
    ModelService modelService;

    @Autowired
    KnTnatemplateRepo knTnatemplateRepo;

    @Autowired
    KnTnatemplatedtlRepo knTnatemplatedtlRepo;

    @Autowired
    KnTnausergroupRepo knTnausergroupRepo;

    @Autowired
    KnTnausergroupdtlRepo knTnausergroupdtlRepo;

    @Autowired
    KnTnaactivityRepo knTnaactivityRepo;

    @Autowired
    KnTnanotifyuserRepo knTnanotifyuserRepo;

    @Autowired
    KnTnaactivitygroupRepo knTnaactivitygroupRepo;

    @Autowired
    KnTnatemplateUserRepo knTnatemplateUserRepo;

    @Transactional
    public KnTnatemplate grTnatemplate(KnTnatemplate data) {
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knTnatemplateRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knTnatemplateRepo, data);
        }
        if (data.GR_TNATEMPLATEDTL != null) {  // if error, add @Transient public List<ChildModel> DTL_LIST; in master model
            data.GR_TNATEMPLATEDTL = modelService.saveDtls(knTnatemplatedtlRepo, data, data.GR_TNATEMPLATEDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knTnatemplateRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Transactional
    public KnTnausergroup grTnausergroupSingle(KnTnausergroup data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knTnausergroupRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knTnausergroupRepo, data);
        }
        if (data.GR_TNAUSERGROUPDTL != null) {
            data.GR_TNAUSERGROUPDTL = modelService.saveDtls(knTnausergroupdtlRepo, data, data.GR_TNAUSERGROUPDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knTnausergroupRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Transactional
    public KnTnaactivity grTnaactivitySingle(KnTnaactivity data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knTnaactivityRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knTnaactivityRepo, data);
        }
        if (data.GR_TNANOTIFYUSER != null) {
            data.GR_TNANOTIFYUSER = modelService.saveDtls(knTnanotifyuserRepo, data, data.GR_TNANOTIFYUSER);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knTnaactivityRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Transactional
    public KnTnaactivitygroup grTnaactivitygroupSingle(KnTnaactivitygroup data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knTnaactivitygroupRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knTnaactivitygroupRepo, data);
        }
        if (data.GR_TNANOTIFYUSER != null) {
            data.GR_TNANOTIFYUSER = modelService.saveDtls(knTnanotifyuserRepo, data, data.GR_TNANOTIFYUSER);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knTnaactivitygroupRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Transactional
    public List<KnTnatemplateUser> grTnatemplateUserList(List<KnTnatemplateUser> data) {
        return modelService.saveDtls(knTnatemplateUserRepo, data);
    }

    //#API_SECTION#
}
