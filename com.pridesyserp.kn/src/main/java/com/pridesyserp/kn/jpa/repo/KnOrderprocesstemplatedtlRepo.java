/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.kn.jpa.repo;

/**
 *
 * @author Md. Muhaiminul Islam
 */
import com.pridesyserp.kn.jpa.entity.GrOrderprocesstemplatedtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KnOrderprocesstemplatedtlRepo extends JpaRepository<GrOrderprocesstemplatedtl, Long>{}
