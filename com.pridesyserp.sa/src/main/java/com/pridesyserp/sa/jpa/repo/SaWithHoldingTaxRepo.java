/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaWithHoldingTax;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface SaWithHoldingTaxRepo extends JpaRepository<SaWithHoldingTax, Long>{}
