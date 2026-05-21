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
@Table(name = "HR_SERVICES_MST")
public class HrServicesMst extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long SERVICES_NO;

    @TableId
    @Column(updatable = false)
    public String SERVICES_ID;

    @Column
    public Date SERVICES_DATE;

    @Column
    public Long EMP_NO;

    @Column
    public Long SERVICE_TYPE_NO;

    @Column
    public Long APPLIED_TO;

    @Column
    public String NOTE;

    @Column
    public String REQ_STATUS;

    @Column
    public Long STATUS_NO;

    @Transient
    public List<HrServicesDtl> DTL_LIST;

    @Transient
    public String JOBTITLE;
    @Transient
    public String EMP_NAME;
    @Transient
    public String APPLIED;
    @Transient
    public String STATUS;


}
