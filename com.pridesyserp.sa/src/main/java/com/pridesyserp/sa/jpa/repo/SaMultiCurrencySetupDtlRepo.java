/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaLookup;
import com.pridesyserp.sa.jpa.entity.SaMultiCurrencySetupDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaMultiCurrencySetupDtlRepo extends JpaRepository<SaMultiCurrencySetupDtl, Long>{} 
