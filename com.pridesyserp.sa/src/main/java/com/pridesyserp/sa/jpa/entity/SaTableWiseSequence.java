/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SA_TABLE_PK_SEQUENCE")
public class SaTableWiseSequence extends Model {
    
    @Id
    @Column(updatable = false)
    public Long SL_NO;

    @Column
    public String TABLE_NAME;
    
    @Column
    public String SEQUENCE_NAME;

    @Column
    public String DESCR;
    
    @Column
    public String PK_COL_NAME;
    
    @Column
    public Long MANNUAL_UPDATE;

    @Column
    public String TRIGGER_NAME;
    
    @Column
    public Long VPD_POLICY_EXISTENCE;
    
    @Column
    public Long VPD_EXISTS;

    @Column
    public Long LOG_EXISTS;
    
    @Column
    public Long LOCK_POLICY;
    
    @Column
    public Date LOCK_DATE;

    @Column
    public Long OPEN_DAYS;
    
    @Column
    public String VALIDATION_ON;
    
    @Column
    public Long IS_BACKUP_DATA;
    
    @Column
    public String LOC_TRG_NAME;
    
    @Column
    public String BACKUP_ON;
}
