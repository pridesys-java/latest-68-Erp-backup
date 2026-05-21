package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LEAVEPAYROLL")
public class HrLeavepayroll extends Model {

    @Id
    @Column(updatable = false)
    public Long LEAVEPAYROLL_NO;

    @Column
    public Long LEAVE_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Date EFFECT_DATE;

    @Transient
    public List<HrLeavepayrolldtl> LEAVE_PAY_ROLL_DTL;
    
    @Transient
    public String ELEMENT_NAME;

    @Transient
    public String COMPANY_NAME;
    

}
