/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1012Dao;
import com.pridesyserp.ac.model.Nature;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class AC1012ServiceImpl implements AC1012Service {

    private AuthService authService;
    private AC1012Dao dao;

    @Autowired
    public AC1012ServiceImpl(AuthService authService, AC1012Dao dao) {
        this.dao = dao;
        this.authService = authService;
    }

    @Override
    @Transactional
    public List<Nature> saveNatures(List<Nature> natures) {
        List<Nature> resultNature = new ArrayList<>();
        for (Nature nType : natures) {
            nType.SS_CREATOR = authService.getUserNo();
            nType.SS_OG_NO = authService.getCompanyNo();
            nType.COMPANY_NO = authService.getCompanyNo();
            nType.SS_MODIFIER = authService.getUserNo();
            // dao.saveVoucherTypes(vType);

            Nature ntypes = dao.saveNature(nType);

            if (ntypes.SQL_STATE != KEY.SQL_DELETE) {
                resultNature.add(ntypes);
            }

        }
        return resultNature;
    }
}
