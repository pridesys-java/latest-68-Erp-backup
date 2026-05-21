/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name = "SA_APPUSER")
public class SaAppuser extends Model{
    
    @Id
    @Column(updatable = false)
    public Long APPUSER_NO;

    @Column
    public Long APPSETDTL_NO;

    @Column
    public Long USER_NO;
    
    @Column
    public Long MAIL_FLAG;
    
    
}
