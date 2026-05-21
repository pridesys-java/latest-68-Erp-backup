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
@Table(name = "HR_MOBILE_ALLOW")
public class HrMobileAllow extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long MOBILE_ALLOW_NO;

    @TableId
    @Column(updatable = false)
    public String MOBILE_ALLOW_ID;

    @Column
    public Long EMP_NO;

    @Column
    public Long OPERATOR_NO;

    @Column
    public String MOBILE_NO;

    @Column
    public Double AMOUNT;

    @Column
    public String REMARKS;

    @Column
    public Long ACTIVE_STAT;

    @Transient
    public String BU_NAME;
    @Transient
    public String EMP_NAME;
    @Transient
    public String EMP_ID;
    @Transient
    public String JOBTITLE;
    @Transient
    public String OPERATOR_NAME;

}
