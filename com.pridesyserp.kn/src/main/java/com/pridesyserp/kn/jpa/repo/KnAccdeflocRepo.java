/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.kn.jpa.repo;

/**
 *
 * @author Sohel Ahmed
 */
import com.pridesyserp.kn.jpa.entity.KnAccdefloc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KnAccdeflocRepo extends JpaRepository<KnAccdefloc, Long>{}
