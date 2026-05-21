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
@Table(name = "HR_OTEMP")
public class HrOtemp extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long OTEMP_NO;
    @Column
    public Long EMP_NO;
    @Column
    public Long REQDTL_NO;
    @Transient
    public String JOBTITLE;
    @Transient
    public Long JOBTITLE_NO;
    @Transient
    public String LINE_NAME;
    @Transient
    public Long LINE_NO;
    @Transient
    public String BU_NAME;
    @Transient
    public Long BU_NO;
    @Transient
    public String EMP_ID;
    @Transient
    public String EMP_NAME;

    @Transient
    public Long SHIFT_NO;
    @Transient
    public Long ZONE_NO;

    @Transient
    public Date ATTN_DATE;

    @Transient
    public Long JOBTITLE_GROUP_NO;

    @Transient
    public Date REQ_DATE;
    @Transient
    public Long REQ_FROM;

    @Transient
    public Long TTL_EMP;
    @Transient
    public String P_OUT_REF;

    @Transient
    public Long P_EMP_NO;

    @Transient
    public Long P_OUT_STATUS;
    @Transient
    public String P_OUT_MSG;
}
