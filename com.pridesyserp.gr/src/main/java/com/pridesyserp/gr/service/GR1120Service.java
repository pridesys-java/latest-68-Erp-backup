package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.jpa.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

import com.pridesyserp.gr.jpa.repo.GrCustomerRepo;
import com.pridesyserp.gr.jpa.repo.GrBuyerseasonRepo;
import com.pridesyserp.gr.jpa.repo.GrNominatedsupplierRepo;
import com.pridesyserp.gr.jpa.repo.GrBuyercolorRepo;
import com.pridesyserp.gr.jpa.repo.GrBuyercountryRepo;
import com.pridesyserp.gr.jpa.repo.GrBuyerdeptRepo;
import com.pridesyserp.gr.jpa.repo.GrBuyersizeRepo;
import com.pridesyserp.gr.jpa.repo.GrBuyersubdeptRepo;
import com.pridesyserp.gr.jpa.repo.GrBuyersubdeptsizeRepo;
import com.pridesyserp.gr.jpa.repo.GrBuyercuttoffRepo;
import com.pridesyserp.gr.jpa.repo.GrColorgroupRepo;
import com.pridesyserp.gr.jpa.entity.GrBuyerdoc;
import com.pridesyserp.gr.jpa.repo.GrBuyerdocRepo;
import com.pridesyserp.gr.jpa.entity.GrBuyerterms;
import com.pridesyserp.gr.jpa.repo.GrBuyertermsRepo;
//#IMPORT_SECTION#

@Service
public class GR1120Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrCustomerRepo grCustomerRepo;

    @Autowired
    GrBuyerseasonRepo grBuyerseasonRepo;

    @Autowired
    GrNominatedsupplierRepo grNominatedsupplierRepo;

    @Autowired
    GrBuyercolorRepo grBuyercolorRepo;

    @Autowired
    GrBuyercountryRepo grBuyercountryRepo;

    @Autowired
    GrBuyerdeptRepo grBuyerdeptRepo;

    @Transactional
    public SlCustomer slCustomerSingle(SlCustomer data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grCustomerRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grCustomerRepo, data);
        }
        if (data.GR_BUYERSEASON != null) {
            for (GrBuyerseason buyerseason : data.GR_BUYERSEASON) {
                if (buyerseason.SQL_STATE == Model.SQL_STATE_UPDATE) {
                    buyerseason = modelService.save(grBuyerseasonRepo, buyerseason);
                }
                if (buyerseason.SQL_STATE == Model.SQL_STATE_INSERT) {
                    modelService.bindAccessInfoWithNoWhenInsert(buyerseason);
                    buyerseason = modelService.save(grBuyerseasonRepo, buyerseason);
                }
                if (buyerseason.SQL_STATE == Model.SQL_STATE_DELETE) {
                    grBuyerseasonRepo.deleteById(buyerseason.BUYERSEASON_NO);
                }
            }
        }
        if (data.GR_NOMINATEDSUPPLIER != null) {
            data.GR_NOMINATEDSUPPLIER = modelService.saveDtls(grNominatedsupplierRepo, data, data.GR_NOMINATEDSUPPLIER);
        }
        if (data.GR_BUYERCOLOR != null) {
            for (GrBuyercolor buyercolor : data.GR_BUYERCOLOR) {
                if (buyercolor.SQL_STATE == Model.SQL_STATE_UPDATE) {
                    buyercolor = modelService.save(grBuyercolorRepo, buyercolor);
                }
                if (buyercolor.SQL_STATE == Model.SQL_STATE_INSERT) {
                    modelService.bindAccessInfoWithNoWhenInsert(buyercolor);
                    buyercolor = modelService.save(grBuyercolorRepo, buyercolor);
                }
                if (buyercolor.SQL_STATE == Model.SQL_STATE_DELETE) {
                    grBuyercolorRepo.deleteById(buyercolor.BUYERCOLOR_NO);
                }
            }
        }
        if (data.GR_BUYERCOUNTRY != null) {
            for (GrBuyercountry buyercountry : data.GR_BUYERCOUNTRY) {
                if (buyercountry.SQL_STATE == Model.SQL_STATE_UPDATE) {
                    buyercountry = modelService.save(grBuyercountryRepo, buyercountry);
                }
                if (buyercountry.SQL_STATE == Model.SQL_STATE_INSERT) {
                    modelService.bindAccessInfoWithNoWhenInsert(buyercountry);
                    buyercountry = modelService.save(grBuyercountryRepo, buyercountry);
                }
                if (buyercountry.SQL_STATE == Model.SQL_STATE_DELETE) {
                    grBuyercountryRepo.deleteById(buyercountry.BUYERCOUNTRY_NO);
                }
            }
        }
        if (data.GR_BUYERDEPT != null) {
            for (GrBuyerdept buyerdept : data.GR_BUYERDEPT) {
                if (buyerdept.SQL_STATE == Model.SQL_STATE_UPDATE) {
                    buyerdept = modelService.save(grBuyerdeptRepo, buyerdept);
                }
                if (buyerdept.SQL_STATE == Model.SQL_STATE_INSERT) {
                    modelService.bindAccessInfoWithNoWhenInsert(buyerdept);
                    buyerdept = modelService.save(grBuyerdeptRepo, buyerdept);
                }
                if (buyerdept.SQL_STATE == Model.SQL_STATE_DELETE) {
                    grBuyerdeptRepo.deleteById(buyerdept.BUYERDEPT_NO);
                }
            }
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grCustomerRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    GrBuyersizeRepo grBuyersizeRepo;

    @Transactional
    public List<GrBuyersize> grBuyersizeList(List<GrBuyersize> data) {
        return modelService.saveDtls(grBuyersizeRepo, data);
    }

    @Autowired
    GrBuyersubdeptRepo grBuyersubdeptRepo;

    @Transactional
    public List<GrBuyersubdept> grBuyersubdeptList(List<GrBuyersubdept> data) {
        return modelService.saveDtls(grBuyersubdeptRepo, data);
    }

    @Autowired
    GrBuyersubdeptsizeRepo grBuyersubdeptsizeRepo;

    @Transactional
    public List<GrBuyersubdeptsize> grBuyersubdeptsizeList(List<GrBuyersubdeptsize> data) {
        return modelService.saveDtls(grBuyersubdeptsizeRepo, data);
    }

    @Autowired
    GrBuyercuttoffRepo grBuyercuttoffRepo;

    @Transactional
    public List<GrBuyercuttoff> grBuyercuttoffList(List<GrBuyercuttoff> data) {
        return modelService.saveDtls(grBuyercuttoffRepo, data);
    }

    @Autowired
    GrColorgroupRepo grColorgroupRepo;

    @Transactional
    public List<GrColorgroup> grColorgroupList(List<GrColorgroup> data) {
        return modelService.saveDtls(grColorgroupRepo, data);
    }

    @Autowired
    GrBuyerdocRepo grBuyerdocRepo;

    @Transactional
    public List<GrBuyerdoc> grBuyerdocList(List<GrBuyerdoc> data) {
        return modelService.saveDtls(grBuyerdocRepo, data);
    }

    @Autowired
    GrBuyertermsRepo grBuyertermsRepo;

    @Transactional
    public List<GrBuyerterms> grBuyertermsList(List<GrBuyerterms> data) {
        return modelService.saveDtls(grBuyertermsRepo, data);
    }

    //#API_SECTION#
}
