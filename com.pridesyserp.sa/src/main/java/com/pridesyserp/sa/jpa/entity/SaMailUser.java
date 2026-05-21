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
@Table(name = "SA_MAILUSER")
public class SaMailUser extends Model{
    
    @Id
    @Column(updatable = false)
    public Long MAILUSER_NO;

    @Column
    public Long MAILOBJECTIVE_NO;
    
    @Column
    public Long USER_NO;

    @Column
    public String PERMISSION_TYPE;

    @Column
    public Long MAILUSERGROUP_NO;

    @Column
    public String USER_TYPE;

    @Column
    public String MAIL_ID;
    
    @Transient
    public List<SaMailUserCompany> SaMailUserCompany;
    
    
}
