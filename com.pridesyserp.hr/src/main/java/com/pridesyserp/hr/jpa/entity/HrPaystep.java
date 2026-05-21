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
@Table(name = "HR_PAYSTEP")
public class HrPaystep extends Model {

    @Id
    @Column(updatable = false)
    public Long STEP_NO;

    @TableId
    @Column(updatable = false)
    public String STEP_ID;

    @Column
    public Long SCALE_NO;

    @Column
    public Double BASIC;

    @Column
    public String DESCRIPTION;

    @Column
    public Long ACTIVE_STATUS;

    @Column
    public Long JOBTITLE_NO;
    @Transient
    public String ELEMENT_NAME;

    @Transient
    public String COMPANY_NAME;

}
