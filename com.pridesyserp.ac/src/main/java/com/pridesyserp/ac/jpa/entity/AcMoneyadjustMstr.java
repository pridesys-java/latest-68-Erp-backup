/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;

import javax.persistence.*;
import java.sql.Date;
import java.util.List;

/**
 *
 * @author Kawshik Banerjee
 */
@Entity
@Table(name = "AC_MONEYADJUST_MSTR")
public class AcMoneyadjustMstr extends Model{
    
    @Id
    @Column
    public Long MONEYADJUST_MSTR_NO;
        
    @Column
    @TableId
    public String MONEYADJUST_MSTR_ID;
       
    @Column
    public Date MONEYADJUST_MSTR_DATE;
        
    @Column
    public Long V_NO;
        
    @Column
    public Date GL_POSTDATE;
        
    @Column
    public Long VTYPE_NO;
        
    @Column
    public String DESCR;

    @Transient
    public List<AcMoneyadjust> AcMoneyadjust;

    @Transient
    public List<AcMoneyadjustDist> AcMoneyadjustDist;
}
