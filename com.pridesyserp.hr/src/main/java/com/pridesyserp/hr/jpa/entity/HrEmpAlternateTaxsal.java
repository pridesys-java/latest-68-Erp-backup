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
@Table(name = "HR_EMP_ALTERNATE_TAXSAL")
public class HrEmpAlternateTaxsal extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long ALTERNATE_TAXSAL_NO;

    @TableId
    @Column(updatable = false)
    public String ALTERNATE_TAXSAL_ID;

    @NotNull
    @Column
    public Long EMP_NO;

    @Column
    public String DESCR;

    @Column
    public Long ACTIVE_STAT;

    @Column
    public Long MASTER_BA_FLAG;

    @Transient
    public String JOIN_DATE;

    @Transient
    public String JOBTITLE;

    @Transient
    public String EMP_ID;

    @Transient
    public String BU_NAME;

    @Transient
    public String COMPANY_NAME;

}
