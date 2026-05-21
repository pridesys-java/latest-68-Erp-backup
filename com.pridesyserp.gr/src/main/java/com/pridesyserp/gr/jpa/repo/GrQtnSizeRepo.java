/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrQtnDtl;
import com.pridesyserp.gr.jpa.entity.GrQtnSize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrQtnSizeRepo extends JpaRepository<GrQtnSize, Long>{
    
}
