package com.pridesyserp.hr.jpa.entity;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;


@Entity
@Table(name = "HR_INCREMENT_REQ")
public class HrIncrementReq extends Model{
	
	@Id
	@Column(updatable = false)
    public Long INCREMENT_REQ_NO;
        
    @Column
    public String INCREMENT_REQ_ID;
       
    @Column
    public Date INCREMENT_DATE;
        
    @Column
    public Long INCREMENT_TYPE;
        
    @Column
    public Long EMP_NO;
        
    @Column
    public Long OLD_BASIC;
        
    @Column
    public Long NEW_BASIC;
        
    @Column
    public Long OLD_GROSS;
        
    @Column
    public Long NEW_GROSS;
        
    @Column
    public String ACTUAL_INCR_ON;
        
    @Column
    public Long ACTUAL_INCR_PER;
        
    @Column
    public Long ACTUAL_INCR_AMT;
        
    @Column
    public Long INCREMENT_RULE_PER;
        
    @Column
    public Long INCREMENT_RULE_AMT;
        
    @Column
    public Date NEXT_INCREMENT_DATE;
        
    @Column
    public Long JOBTITLE_NO;
        
    @Column
    public Long SCALE_NO;
        
    @Column
    public Long BU_NO;
        
    @Column
    public String REMARKS;
       
    @Column
    public Long REQ_BY;
        
    @Column
    public Date REQ_DATE;
        
    @Column
    public String REQ_STATUS;
       
    @Column
    public Long APPROVE_BY;
        
    @Column
    public Date APPROVE_DATE;
        
    @Column
    public Long STATUS_NO;
        
    @Column
    public Long NEXT_STATUS_NO;
        
    @Column
    public Long APPROVE_FLAG;
        

}
