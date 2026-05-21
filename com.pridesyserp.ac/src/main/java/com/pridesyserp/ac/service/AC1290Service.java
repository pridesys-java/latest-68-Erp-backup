/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1290Dao;
import com.pridesyserp.ac.model.Appprivilege;
import com.pridesyserp.ac.model.Appset;
import com.pridesyserp.ac.model.AppsetDtl;
import com.pridesyserp.ac.model.Appuser;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class AC1290Service {

    @Autowired
    AuthService auth;

    @Autowired
    private AC1290Dao dao;

    @Transactional
    public Appset saveAppset(Appset data) {

        data.SS_CREATOR = auth.getUserNo();
        data.SS_OG_NO = auth.getCompanyNo();
        data.COMPANY_NO = auth.getCompanyNo();
        data.SS_MODIFIER = auth.getUserNo();

        if (data.SQL_STATE != KEY.SQL_DELETE) {
            data = dao.saveAppset(data);
        }

        if (data.DTL_LIST != null) {
            data.DTL_LIST = this.saveAppsetDtl(data.DTL_LIST, data.APPSET_NO);
        }

        return data;
    }

    public List<AppsetDtl> saveAppsetDtl(List<AppsetDtl> dataList, Long appsetNo) {
        List<AppsetDtl> resultdata = new ArrayList<>();
        for (AppsetDtl data : dataList) {
            data.APPSET_NO = appsetNo;
            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.COMPANY_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
            AppsetDtl datasave = dao.saveAppsetDtl(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }

    @Transactional
    public AppsetDtl saveAppsetDtl(AppsetDtl data) {

        data.SS_CREATOR = auth.getUserNo();
        data.SS_OG_NO = auth.getCompanyNo();
        data.COMPANY_NO = auth.getCompanyNo();
        data.SS_MODIFIER = auth.getUserNo();

        if (data.SQL_STATE != KEY.SQL_DELETE) {
            data = dao.saveAppsetDtl(data);
        }

        if (data.DTL_LIST_PRIVILAGE != null) {
            data.DTL_LIST_PRIVILAGE = this.saveAppprivilege(data.DTL_LIST_PRIVILAGE, data.APPSETDTL_NO);
        }

        if (data.DTL_LIST_USER != null) {
            data.DTL_LIST_USER = this.saveAppuser(data.DTL_LIST_USER, data.APPSETDTL_NO);
        }

        return data;
    }

    public List<Appprivilege> saveAppprivilege(List<Appprivilege> dataList, Long moneyPayNo) {

        List<Appprivilege> resultdata = new ArrayList<>();
        for (Appprivilege data : dataList) {
            data.APPSETDTL_NO = moneyPayNo;
            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.COMPANY_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
            Appprivilege datasave = dao.saveAppprivilege(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }

    @Transactional
    public List<Appuser> saveAppuserList(List<Appuser> dataList) {
        List<Appuser> resultdata = new ArrayList<>();
        for (Appuser data : dataList) {

            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.COMPANY_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
            Appuser datasave = dao.saveAppuser(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }

    public List<Appuser> saveAppuser(List<Appuser> dataList, Long moneyPayNo) {
        List<Appuser> resultdata = new ArrayList<>();
        for (Appuser data : dataList) {
            data.APPSETDTL_NO = moneyPayNo;
            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.COMPANY_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
            Appuser datasave = dao.saveAppuser(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }

//    @Transactional
//    public String deleteMoneyReq(Long moneyReqNo) {
//        dao.moneyPayDelete(moneyReqNo);
//
//        return null;
//    }
//    
    @Transactional
    public Map procCopyUser(Long openLov, Long copyuserNo, Long userNo) {
        Map result = dao.procCopyUser(openLov, copyuserNo, userNo);
        return result;

    }

    @Transactional
    public Map procCreateNewBu(Long appSetNo, String buName, Long buNo) {
        Map result = dao.procCreateNewBu(appSetNo, buName, buNo);
        return result;

    }

    @Transactional
    public String appsetDelete(Long appsetNo) {
        dao.appsetDelete(appsetNo);
//APPSET_NO
        return null;
    }

    @Transactional
    public String appsetDeleteDtl(Long appsetDtlNo) {
        dao.appsetDeleteDtl(appsetDtlNo);
//APPSETDTL_NO
        return null;
    }
}
