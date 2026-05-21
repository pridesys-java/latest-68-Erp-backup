/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1204Dao;
import com.pridesyserp.hr.jpa.entity.HrBillAllowDedDtl;
import com.pridesyserp.hr.jpa.entity.HrBillAllowDedMst;
import com.pridesyserp.hr.jpa.entity.HrBillAllowDedXlUpload;
import com.pridesyserp.hr.jpa.repo.HrBillAllowDedDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrBillAllowDedMstRepo;
import com.pridesyserp.hr.jpa.repo.HrBillAllowDedXlUploadRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Asif Ahmed on April 21, 2022
 */
@Service
public class HR1204Service {

    @Autowired
    AuthService auth;

    @Autowired
    ModelService modelService;

    @Autowired
    HrBillAllowDedMstRepo hrBillAllowDedMstRepo;

    @Autowired
    HrBillAllowDedDtlRepo hrBillAllowDedDtlRepo;

    @Autowired
    HrBillAllowDedXlUploadRepo hrBillAllowDedXlUploadRepo;

    @Autowired
    HR1204Dao dao;

    @Autowired
    KeyDao keyDao;

    @Transactional
    public HrBillAllowDedMst save(HrBillAllowDedMst data) {
        
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrBillAllowDedMstRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrBillAllowDedMstRepo, data);
        }
        if (data.HrBillAllowDedDtl != null) {
            data.HrBillAllowDedDtl = modelService.saveDtls(hrBillAllowDedDtlRepo, data, data.HrBillAllowDedDtl);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrBillAllowDedMstRepo.deleteById(data.pickNo());
        }

//        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
//            modelService.bindAccessInfoWithNoWhenInsert(master);
////            master.ELEMENT_POL_MST_ID = master.pickNo().toString();
////            master.PENSION_ID = dao.getPrlAppNo(master);
////            master.TRAN_ID = keyDao.getId("HR_BILL_ALLOW_DED_MST", "TRAN_ID", master.pickNo(), null, null, null);
//            master = modelService.save(hrBillAllowDedMstRepo, master);
//        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
//            master = modelService.save(hrBillAllowDedMstRepo, master);
//        }
//
//        if (master.DTL_LIST != null) {
//            for (HrBillAllowDedDtl billDedDetails : master.DTL_LIST) {
//
//                if (billDedDetails.SQL_STATE == Model.SQL_STATE_INSERT) {
//                    modelService.bindAccessInfoWithNoWhenInsert(billDedDetails);
//                    billDedDetails.BILL_ALLOW_DED_MST_NO = master.pickNo();
//
////                    billDedDetails.ELEMENT_POL_DTL_ID = dtl.pickNo().toString();
////                    dtl.ELEMENT_POL_DTL_ID = keyDao.getId("HR_ELEMENT_POL_DTL", "ELEMENT_POL_DTL_ID", dtl.ELEMENT_POL_DTL_NO, null, null, null);
//                    billDedDetails = modelService.save(hrBillAllowDedDtlRepo, billDedDetails);
//                } else if (billDedDetails.SQL_STATE == Model.SQL_STATE_UPDATE) {
//                    billDedDetails = modelService.save(hrBillAllowDedDtlRepo, billDedDetails);
//                }
//            }
//        }

        return data;
    }

    @Transactional
    public List<HrBillAllowDedXlUpload> uploadExcellData(List<HrBillAllowDedXlUpload> data) {
        if (!data.isEmpty()) {
            data = modelService.saveDtls(hrBillAllowDedXlUploadRepo, null, data);
        }
        return data;
    }

//    @Transactional
//    public boolean deleteAllowedBill(String type, Long id) {
//
//        if (type.equals("MASTER_DELETE")) {
//            List<HrBillAllowDedDtl> detailList = hrBillAllowDedDtlRepo.findAllBillDetailsByMstNo(id);
//            if (!detailList.isEmpty()) {
//                hrBillAllowDedDtlRepo.deleteByBillAllowMstNo(id);
//            }
//
//            hrBillAllowDedMstRepo.deleteById(id);
//        } else if (type.equals("DETAILS_DELETE")) {
//            hrBillAllowDedDtlRepo.deleteById(id);
//        }
//        return true;
//    }

    @Transactional
    public boolean delete(HrBillAllowDedMst data) {
        dao.deleteByData(data);
        return true;
    }
    
    @Transactional
    public boolean delete2(HrBillAllowDedDtl data) {
        dao.deleteByDtlData(data);
        return true;
    }
    
}

