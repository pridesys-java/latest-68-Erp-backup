/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.jpa.repo;
import com.pridesyserp.hr.jpa.entity.HrSpAwardSetupLock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrSpAwardSetupLockRepo extends JpaRepository<HrSpAwardSetupLock, Long>{}
    

