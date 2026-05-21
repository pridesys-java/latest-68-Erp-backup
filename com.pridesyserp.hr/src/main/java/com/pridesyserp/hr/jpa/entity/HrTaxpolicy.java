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
@Table(name = "HR_TAXPOLICY")
public class HrTaxpolicy extends Model {

    @Id
    @Column(updatable = false)
    public Long TAXPOLICY_NO;

    @Column
    public Long POL_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Double EXAMAMT;

    @Column
    public Double PER;

    @Column
    public String PERON;

    @Column
    public String PRIORTY;

    @Column
    public Double MULTIPLY;

    @Transient
    public String POL_NAME;
    @Transient
    public String DESCR;

    @Transient
    public Long COMPANY_NO;

    @Transient
    public String ELEMENT_NAME;

}
