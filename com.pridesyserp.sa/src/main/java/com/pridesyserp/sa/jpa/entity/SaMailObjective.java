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
@Table(name = "SA_MAILOBJECTIVE")
public class SaMailObjective extends Model{
    
    @Id
    @Column(updatable = false)
    public Long MAILOBJECTIVE_NO;

    @Column
    public String MAILOBJECTIVE_ID;
    
    @Column
    public String MAILOBJECTIVE_NAME;

    @Column
    public String MAIL_SUBJECT;

    @Column
    public String MAIL_HEADER;

    @Column
    public String MAIL_FOOTER;

    @Column
    public String MAIL_BODY;
    
    @Column
    public String MAIL_FROM;
    
    @Transient
    public List<SaMailUserGroup> SaMailUserGroup;
    
    @Transient
    public List<SaMailUser> SaMailUser;
    
}
