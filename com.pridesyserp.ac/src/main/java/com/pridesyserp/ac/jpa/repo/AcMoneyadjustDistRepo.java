/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.AcMoneyadjustDist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Kawshik Banerjee
 */
@Repository
public interface AcMoneyadjustDistRepo extends JpaRepository<AcMoneyadjustDist,Long>{
    
}
