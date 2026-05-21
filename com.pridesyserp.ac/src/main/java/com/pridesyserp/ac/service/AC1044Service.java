/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.jpa.entity.AcBudgetsetup;
import com.pridesyserp.ac.jpa.repo.AcBudgetsetupRepo;
import com.pridesyserp.core.service.ModelService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Service
public class AC1044Service {
    
    @Autowired
    ModelService modelService;
    
    @Autowired
    AcBudgetsetupRepo AcBudgetsetupRepo;
    
    
    @Transactional
    public List<AcBudgetsetup> save(List<AcBudgetsetup> data) {
        return modelService.saveDtls(AcBudgetsetupRepo, data);
    }
    
    
}
