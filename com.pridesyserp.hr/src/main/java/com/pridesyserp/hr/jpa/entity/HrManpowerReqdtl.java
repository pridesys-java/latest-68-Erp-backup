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
@Table(name = "HR_MANPOWER_REQDTL")
public class HrManpowerReqdtl extends Model {

    @Column
    public Long MANPOWERREQ_NO;

    @Id
    @NotNull
   @Column(updatable = false)
    public Long MANPOWERREQDTL_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long ALLOCATE_MANPOWER;

    @Column
    public Long CURR_MANPOWER;

    @Column
    public Long REQ_MANPOWER;

    @Column
    public Long APP_MANPOWER;

    @Column
    public String REASON;

    @Column
    public Long PRODUCT_TYPE_NO;

    @Column
    public Long OPERATION_NO;

    @Column
    public Long LINE_NO;

    @Transient
    public String JOBTITLE;
    @Transient
    public String LINE_NAME;
    @Transient
    public String OPERATION_NAME;

    @Transient
    public String PRODUCT_TYPE;


}
