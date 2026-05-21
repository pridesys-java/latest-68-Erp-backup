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
@Table(name = "HR_EMPFAMALY")
public class HrEmpfamaly extends Model {

    @Id
    @Column(updatable = false)
    public Long SL_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String FNAME;

    @Column
    public String RELATION;

    @Column
    public Date DOB;

    @Column
    public String CURRENT_STATUS;

    @Column
    public String DESCRIPTION;

    @Column
    public Long RELATION_TYPE;

    @Column
    public String GENDER;

    @Column
    public Long RELIGION;

    @Column
    public String QUALIFICATION;

    @Column
    public String PROFESSION;

    @Column
    public String MOBILE;

    @Column
    public String EMAIL;

    @Column
    public Long EDUCATION_ALLOW_STAT;

    @Transient
    public String RELIGION_NAME;

}
