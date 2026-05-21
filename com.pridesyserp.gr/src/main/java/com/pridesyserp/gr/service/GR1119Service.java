package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.gr.jpa.entity.GrUserBuyer;
import com.pridesyserp.gr.jpa.repo.GrUserBuyerRepo;
import com.pridesyserp.gr.jpa.entity.GrMerchanboardUser;
import com.pridesyserp.gr.jpa.repo.GrMerchanboardUserRepo;
import com.pridesyserp.gr.jpa.entity.GrManagementboardUser;
import com.pridesyserp.gr.jpa.repo.GrManagementboardUserRepo;
import com.pridesyserp.gr.jpa.entity.GrPlanner;
import com.pridesyserp.gr.jpa.repo.GrPlannerRepo;
import com.pridesyserp.gr.jpa.repo.GrPlannerdtlRepo;
import com.pridesyserp.gr.jpa.entity.GrAllowBookcompany;
import com.pridesyserp.gr.jpa.repo.GrAllowBookcompanyRepo;
import com.pridesyserp.gr.jpa.entity.GrUserProdcompany;
import com.pridesyserp.gr.jpa.repo.GrUserProdcompanyRepo;
import com.pridesyserp.gr.jpa.repo.GrUserProdlineRepo;
import com.pridesyserp.gr.jpa.entity.GrUserTnasubgroup;
import com.pridesyserp.gr.jpa.repo.GrUserTnasubgroupRepo;
import com.pridesyserp.gr.jpa.entity.GrCutCompanyPriv;
import com.pridesyserp.gr.jpa.repo.GrCutCompanyPrivRepo;
import com.pridesyserp.gr.jpa.repo.GrFloorPrivRepo;
import com.pridesyserp.gr.jpa.entity.GrAtrworkComPriv;
import com.pridesyserp.gr.jpa.repo.GrAtrworkComPrivRepo;
import com.pridesyserp.gr.jpa.repo.GrArtFloorPrivRepo;
//#IMPORT_SECTION#







@Service
public class GR1119Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrUserBuyerRepo grUserBuyerRepo;

    @Transactional
    public List<GrUserBuyer> grUserBuyerList(List<GrUserBuyer> data) {
        return modelService.saveDtls(grUserBuyerRepo, data);
    }

    @Autowired
    GrMerchanboardUserRepo grMerchanboardUserRepo;

    @Transactional
    public List<GrMerchanboardUser> grMerchanboardUserList(List<GrMerchanboardUser> data) {
        return modelService.saveDtls(grMerchanboardUserRepo, data);
    }

    @Autowired
    GrManagementboardUserRepo grManagementboardUserRepo;

    @Transactional
    public List<GrManagementboardUser> grManagementboardUserList(List<GrManagementboardUser> data) {
        return modelService.saveDtls(grManagementboardUserRepo, data);
    }

    @Autowired
    GrPlannerRepo grPlannerRepo;

    @Autowired
    GrPlannerdtlRepo grPlannerdtlRepo;

    @Transactional
    public GrPlanner grPlannerDetailSingle(GrPlanner data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grPlannerRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grPlannerRepo, data);
        }
        if(data.GR_PLANNERDTL != null){
            data.GR_PLANNERDTL = modelService.saveDtls(grPlannerdtlRepo, data, data.GR_PLANNERDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grPlannerRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    GrAllowBookcompanyRepo grAllowBookcompanyRepo;

    @Transactional
    public List<GrAllowBookcompany> grAllowBookCompanyList(List<GrAllowBookcompany> data) {
        return modelService.saveDtls(grAllowBookcompanyRepo, data);
    }

    @Autowired
    GrUserProdcompanyRepo grUserProdcompanyRepo;

    @Autowired
    GrUserProdlineRepo grUserProdlineRepo;

    @Transactional
    public GrUserProdcompany grProdCompanySingle(GrUserProdcompany data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grUserProdcompanyRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grUserProdcompanyRepo, data);
        }
        if(data.GR_USER_PRODLINE != null){
            data.GR_USER_PRODLINE = modelService.saveDtls(grUserProdlineRepo, data, data.GR_USER_PRODLINE);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grUserProdcompanyRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    GrUserTnasubgroupRepo grUserTnasubgroupRepo;

    @Transactional
    public List<GrUserTnasubgroup> grUserTnasubgroupList(List<GrUserTnasubgroup> data) {
        return modelService.saveDtls(grUserTnasubgroupRepo, data);
    }

    @Autowired
    GrCutCompanyPrivRepo grCutCompanyPrivRepo;

    @Autowired
    GrFloorPrivRepo grFloorPrivRepo;

    @Transactional
    public GrCutCompanyPriv grCutCompanyPrivSingle(GrCutCompanyPriv data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grCutCompanyPrivRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grCutCompanyPrivRepo, data);
        }
        if(data.GR_FLOOR_PRIV != null){
            data.GR_FLOOR_PRIV = modelService.saveDtls(grFloorPrivRepo, data, data.GR_FLOOR_PRIV);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grCutCompanyPrivRepo.deleteById(data.pickNo());
        }
        return data;
    }

        @Autowired
    GrAtrworkComPrivRepo grAtrworkComPrivRepo;

    @Autowired
    GrArtFloorPrivRepo grArtFloorPrivRepo;

    @Transactional
    public GrAtrworkComPriv grArtworkComPrivSingle(GrAtrworkComPriv data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grAtrworkComPrivRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grAtrworkComPrivRepo, data);
        }
        if(data.GR_ART_FLOOR_PRIV != null){
            data.GR_ART_FLOOR_PRIV = modelService.saveDtls(grArtFloorPrivRepo, data, data.GR_ART_FLOOR_PRIV);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grAtrworkComPrivRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

}
