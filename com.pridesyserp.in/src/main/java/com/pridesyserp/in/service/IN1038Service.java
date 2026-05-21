/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1038Dao;
import com.pridesyserp.in.jpa.entity.InPurdocacceptance;
import com.pridesyserp.in.jpa.repo.InPurdocacceptanceRepo;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1038Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    InPurdocacceptanceRepo masterRepo;

    @Autowired
    IN1038Dao dao;

    @Transactional
    public List<InPurdocacceptance> saveDocumentAcceptance(List<InPurdocacceptance> masterList) {

        for (InPurdocacceptance master : masterList) {

            Long ACCNO1 = master.ACC_NO;
            Long ACCEPTANCE_NO1 = master.ACCEPTANCE_NO;

            if (ACCNO1 == null) {
                ACCNO1 = 0L;
            }
            if (ACCEPTANCE_NO1 == null) {
                ACCEPTANCE_NO1 = 0L;
            }
            
            if (ACCNO1 > 0 && ACCEPTANCE_NO1 > 0) {
                dao.procPreUpdate(master);
                masterRepo.updateAccNo(master.ACC_NO, master.ACCEPTANCE_NO);
                dao.procPostUpdate(master);
            }

        }
        return masterList;
    }

    @Transactional
    public Map savePostVoucher(InPurdocacceptance master) {
        Map result = dao.savePostVoucher(master);
        return result;

    }
}
