package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_ALLOWDED_EXCP")
public class HrAllowdedExcp extends Model {

    @Id
    @Column(updatable = false)
    public Long ALLOWDED_EXCP_NO;   
    @Column
    public String ALLOWDED_EXCP_ID;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Date START_DATE;

    @Column
    public Date END_DATE;

    @Column
    public Long ACTIVE_STAT;

    @Transient
    public String ELEMENT_NAME;

    @Transient
    public String EMP_ID;

    @Transient
    public String EMP_NAME;

    @Transient
    public String JOBTITLE;
    @Transient
    public String BU_NAME;

    @Transient
    public Date JOIN_DATE;



}
