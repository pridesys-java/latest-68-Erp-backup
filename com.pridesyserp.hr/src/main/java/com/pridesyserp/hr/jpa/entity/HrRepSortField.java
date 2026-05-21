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
@Table(name = "HR_REP_SORT_FIELD")
public class HrRepSortField extends Model {

    @Column
    public Long EMP_NO;

    @Column
    public Long BU_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long SCALE_NO;

    @Column
    public Long GRADE_NO;

    @Id
    @Column(updatable = false)
    public Long REP_SORT_FIELD_NO;

    @Transient

    public String GRADE_NAME;
}
