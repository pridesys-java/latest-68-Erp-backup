package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_ATTNPOLDTL")
public class HrAttnpoldtl extends Model {

    @Id
    @Column(updatable = false)
    public Long ATTNPOLDTL_NO;

    @Column
    public Long ATTNPOL_NO;

    @Column
    public Double EARN_PER;

    @Column
    public Double EARN_AMT;

    @Column
    public String PERON;

    @Column
    public Double START_ATTN_PER;

    @Column
    public Double END_ATTN_PER;

    @Column
    public Double MAX_AMT;

    @Column
    public Double PIECE_EARN_AMT;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Long LATE_ENTRY_MIN;
    
    @Column
    public Long LEAVE_CONSIDER;
    
    @Transient
    public String ELEMENT_NAME;

    @Transient
    public String COMPANY_NAME;

}
