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
@Table(name = "HR_SERVICE_USER")
public class HrServiceUser extends Model {

    @Id
    @Column(updatable = false)
    public Long SERVICE_USER_NO;

    @Column
    public Long SERVICEAPRVDTL_NO;

    @Column
    public Long USER_NO;

    @Transient
    public String USER_NAME;

    @Transient
    public String JOBTITLE;
    @Transient
    public String BU_NAME;
    
    @Transient
    public String INT_EMP_NAME;
     @Transient
    public Long COMPANY_NO;
}
