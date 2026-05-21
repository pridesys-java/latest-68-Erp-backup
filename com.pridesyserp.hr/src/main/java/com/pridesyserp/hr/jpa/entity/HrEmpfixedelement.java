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
@Table(name = "HR_EMPFIXEDELEMENT")
public class HrEmpfixedelement extends Model {

    @Id
    @Column(updatable = false)
    public Long EMPFIXEDELEMENT_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Double AMT;

    @Column
    public Double PER;

    @Column
    public String PER_ON;

    @Column
    public Double MAX_AMT;

    @Column
    public Long ACTIVE;

    @Transient
    public String ELEMENT_NAME;
    @Transient
    public String PF_PERCENT;
    @Transient
    public String PF_SERVICE_MONTH;
    @Transient
    public String COMPANY_NAME;

    @Transient
    public String PERON_NAME;

}
