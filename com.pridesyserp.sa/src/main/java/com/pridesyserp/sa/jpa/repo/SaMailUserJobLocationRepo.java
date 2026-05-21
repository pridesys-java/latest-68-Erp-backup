/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaMailUserJobLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Repository
public interface SaMailUserJobLocationRepo extends JpaRepository<SaMailUserJobLocation, Long>{
    
}
