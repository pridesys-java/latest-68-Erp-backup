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
@Table(name = "HR_WORKDAYCNT_ELEMENT")
public class HrWorkdaycntElement extends Model {

    @Id
    @Column(updatable = false)
    public Long WORKDAYCNT_ELEMENT_NO;

    @Column
    public Long WORK_DAY;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long AS_SAL_DIV;

    @Column
    public Long JOB_TYPE_NO;

    @Transient
    public String ELEMENT_NAME;
    @Transient
    public String JOB_TYPE;

}
