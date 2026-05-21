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
@Table(name = "HR_MANPOWER_REQ")
public class HrManpowerReq extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long MANPOWERREQ_NO;

    @TableId
    @Column(updatable = false)
    public String MANPOWERREQ_ID;

    @NotNull
    @Column
    public Date REQ_DATE;

    @NotNull
    @Column
    public Long BU_NO;

    @Column
    public Long REQ_BY;

    @Column
    public String STAT;

    @Column
    public String DESCRIPTION;

    @Column
    public String REQ_TYPE;

    @Transient
    public List<HrManpowerReqdtl> DTL_LIST;

    @Transient
    public String BU_NAME;

    @Transient
    public String EMP_NAME;
    @Transient
    public String MANPOWERREQ_DATE_ID;

}
