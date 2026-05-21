package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_BASIC_FORMULA_SETUP")
public class HrBasicFormulaSetup extends Model {

    @Id
    @Column(updatable = false)
    public Long FORMULA_SETUP_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long JOB_TYPE_NO;

    @Column
    public String CAL_BASIC_FROM_GROSS_FORMULA;

    @Transient
    public String JOBTITLE;
    @Transient
    public String JOB_TYPE;
    
    

}
