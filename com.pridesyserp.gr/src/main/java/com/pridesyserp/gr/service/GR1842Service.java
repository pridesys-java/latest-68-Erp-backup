/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1842Dao;
import com.pridesyserp.gr.jpa.entity.GrPi;
import com.pridesyserp.gr.jpa.repo.GrBilldependencyRepo;
import com.pridesyserp.gr.jpa.repo.GrPiRepo;
import com.pridesyserp.gr.jpa.repo.GrPibookingRepo;
import com.pridesyserp.gr.jpa.repo.GrPidtlRepo;
import com.pridesyserp.gr.jpa.repo.GrPipaymentchargeRepo;
import com.pridesyserp.gr.jpa.repo.GrPisuggbudgetRepo;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.gr.jpa.entity.GrPidtl;
import java.util.List;

/**
 *
 * @author LENOVO
 */
@Service
public class GR1842Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;

    @Autowired
    GrPiRepo masterRepo;

    @Autowired
    GrPidtlRepo dtlRepo;

    @Autowired
    GrPibookingRepo pibookingRepo;

    @Autowired
    GrPisuggbudgetRepo pisuggbudgetRepo;

    @Autowired
    GrPipaymentchargeRepo pipaymentchargeRepo;

    @Autowired
    GrBilldependencyRepo billdependencyRepo;

    @Autowired
    GR1842Dao dao;

    @Autowired
    GrPiRepo grPiRepo;

    @Autowired
    GrBilldependencyRepo grBilldependencyRepo;

    @Autowired
    GrPibookingRepo grPibookingRepo;

    @Autowired
    GrPisuggbudgetRepo grPisuggbudgetRepo;

    @Autowired
    GrPidtlRepo grPidtlRepo;

    @Autowired
    GrPipaymentchargeRepo grPipaymentchargeRepo;

    @Transactional
    public GrPi save(GrPi master) {

        modelService.bindAccessInfoWithNoWhenInsert(master);
        master.MERCHAN_USER_NO = auth.getUserNo();
        master = modelService.save(masterRepo, master);
        if (master.DTL_LIST != null) {

            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }

        if (master.DTL_LIST_PIBOOKING != null) {

            master.DTL_LIST_PIBOOKING = modelService.saveDtls(pibookingRepo, master, master.DTL_LIST_PIBOOKING);
        }

        if (master.DTL_LIST_PISUGGBUDGET != null) {

            master.DTL_LIST_PISUGGBUDGET = modelService.saveDtls(pisuggbudgetRepo, master, master.DTL_LIST_PISUGGBUDGET);
        }

        if (master.DTL_LIST_PIPAYMENTCHARGE != null) {

            master.DTL_LIST_PIPAYMENTCHARGE = modelService.saveDtls(pipaymentchargeRepo, master, master.DTL_LIST_PIPAYMENTCHARGE);
        }

        if (master.DTL_LIST_BILLDEPENDENCY != null) {

            master.DTL_LIST_BILLDEPENDENCY = modelService.saveDtls(billdependencyRepo, master, master.DTL_LIST_BILLDEPENDENCY);
        }

        return master;
    }

    @Transactional
    public boolean delete(Long piNo) {
        dtlRepo.delete(piNo);
        pibookingRepo.delete(piNo);
        pisuggbudgetRepo.delete(piNo);
        pipaymentchargeRepo.delete(piNo);
        billdependencyRepo.delete(piNo);
        masterRepo.deleteById(piNo);
        return true;
        //PI_NO
    }

    @Transactional
    public Map saveAproveStatusSave(GrPi master) {

        Map result = dao.saveAproveStatusSave(master);
        return result;

    }

    @Transactional
    public Map savePostVoucher(GrPi master) {

        Map result = dao.savePostVoucher(master);
        return result;

    }

    @Transactional
    public Map prcSetContext(GrPi master) {

        Map result = dao.prcSetContext(master);
        return result;

    }

    @Transactional
    public GrPi grPiSingle(GrPi data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grPiRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grPiRepo, data);
        }
//        if (data.GR_PIDTL != null) {
//            data.GR_PIDTL = modelService.saveDtls(grPidtlRepo, data, data.GR_PIDTL);
//        }
        if (data.GR_BILLDEPENDENCY != null) {
            data.GR_BILLDEPENDENCY = modelService.saveDtls(grBilldependencyRepo, data, data.GR_BILLDEPENDENCY);
        }
        if (data.GR_PIBOOKING != null) {
            data.GR_PIBOOKING = modelService.saveDtls(grPibookingRepo, data, data.GR_PIBOOKING);
        }
        if (data.GR_PISUGGBUDGET != null) {
            data.GR_PISUGGBUDGET = modelService.saveDtls(grPisuggbudgetRepo, data, data.GR_PISUGGBUDGET);
        }
        if (data.GR_PIPAYMENTCHARGE != null) {
            data.GR_PIPAYMENTCHARGE = modelService.saveDtls(grPipaymentchargeRepo, data, data.GR_PIPAYMENTCHARGE);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grPiRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Transactional
    public List<GrPidtl> grPidtlList(List<GrPidtl> data) {
        return modelService.saveDtls(grPidtlRepo, data);
    }

    //#API_SECTION#
}
