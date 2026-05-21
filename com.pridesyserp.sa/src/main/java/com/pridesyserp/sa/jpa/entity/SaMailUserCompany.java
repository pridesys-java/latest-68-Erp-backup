/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name = "SA_MAILUSERCOMPANY")
public class SaMailUserCompany extends Model{
    
    @Id
    @Column(updatable = false)
    public Long MAILUSERCOMPANY_NO;

    @Column
    public Long MAILUSER_NO;
    
    @Column
    public Long ALLOW_COMPANY;

    @Column
    public Long MAILUSERGROUP_NO;
    
    @Transient
    public List<SaMailUserJobTitle> SaMailUserJobTitle;
    
    @Transient
    public List<SaMailUserJobLocation> SaMailUserJobLocation;
        
    @Transient
    public List<SaMailUserJobType> SaMailUserJobType;

    
}
