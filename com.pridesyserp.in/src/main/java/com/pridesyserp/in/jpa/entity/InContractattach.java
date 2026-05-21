package com.pridesyserp.in.jpa.entity;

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
@Table(name = "IN_CONTRACTATTACH")
public class InContractattach extends Model {

    @Id
    @Column(updatable = false)
    public Long CONTRACT_ATTACH_NO;

    @Column
    public Long PURCONTRACT_NO;

    @Column
    public Long CONTRACT_NO;

    @Column
    public Long USED_VALUE;

    @Transient
    public String LC_NO;

    @Transient
    public Date OPENING_DATE;
    
     @Transient
    public String LC_VALUE;
     
   
}
