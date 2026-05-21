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
@Table(name = "HR_MOBILE_ALLOW_PROCESS")
public class HrMobileAllowProcess extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long MOBILE_ALLOW_PROCESS_NO;

    @TableId
    @Column(updatable = false)
    public String MOBILE_ALLOW_PROCESS_ID;

    @Column
    public Date PROCSTART_DATE;

    @Column
    public Date PROCEND_DATE;

    @Column
    public Long EMP_NO;

    @Column
    public String EMP_ID;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long BU_NO;

    @Column
    public Long LINE_NO;

    @Column
    public Long SCALE_NO;

    @Column
    public Long OPERATOR_NO;

    @Column
    public String MOBILE_NO;

    @Column
    public Double AMOUNT;

    @Column
    public String REMARKS;

    @Column
    public Long PAID_FLAG;

    @Transient
    public String OPERATOR;
    @Transient
    public String LINE_NAME;
    @Transient
    public String BU_NAME;

    @Transient
    public String JOBTITLE;

    @Transient
    public String EMP_NAME;


}
