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
@Table(name = "SA_APPPRIVILEGE")
public class SaAppPrivilege extends Model{
    
    @Id
    @Column(updatable = false)
    public Long APPPRIVILEGE_NO;
        
    @Column
    public Long APPSETDTL_NO;
        
    @Column
    public Long PRIVILEGE_NO;
        
    @Column
    public String REMARKS;
       

    
}
