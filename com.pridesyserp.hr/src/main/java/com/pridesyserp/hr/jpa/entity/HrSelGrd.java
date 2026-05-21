package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_SEL_GRD")
public class HrSelGrd extends Model {

    @Id
    @Column(updatable = false)
    public Long SEL_GRD_NO;

    @Column(updatable = false)
    public String SEL_GRD_ID;

    @Column
    public String SEL_GRD_FILE_NO;

    @Column
    public Date SEL_GRD_DATE;

    @Column
    public Long EMP_NO;

    @Column
    public Long CURRENT_GRADE_NO;

    @Column
    public Long CURRENT_SCALE_NO;

    @Column
    public Long CURRENT_STEP_NO;

    @Column
    public Long DESIRED_GRADE_NO;

    @Column
    public Long DESIRED_SCALE_NO;

    @Column
    public Long DESIRED_STEP_NO;

    @Column
    public Long APPROVED_GRADE_NO;

    @Column
    public Long APPROVED_SCALE_NO;

    @Column
    public Long APPROVED_STEP_NO;

    @Column
    public String DESCR;

    @Column
    public Long HOD_EMP_NO;

    @Column
    public Long HOD_EMP_NO_SUBMIT_CHECK;

    @Column
    public Date HOD_EMP_NO_SUBMIT_CHECK_DATE;

    @Column
    public Long HOD_CHECKED_EMP_NO;

    @Column
    public Long VARIFICATION_EMP_NO;

    @Column
    public Long VARIFICATION_EMP_CHECK;

    @Column
    public Date VARIFICATION_EMP_CHECK_DATE;

    @Column
    public Long VARIFICATION_CHECKED_EMP_NO;

    @Column
    public String SEL_GRD_STAT;

    @Column
    public Double STATUS_NO;

    @Column
    public Double NEXT_STATUS_NO;

    @Column
    public String STATUS_NAME;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Column
    public Long REJECT_FLAG;

    @Column
    public Long REJECT_BY;

    @Column
    public Date REJECT_DATE;

    @Column
    public Long CURRENT_JOBTITLE_NO;

    @Column
    public Long CURRENT_BU_NO;

    @Column
    public Date LAST_PROM_SAL_GRD_DATE;

    @Column
    public String REJECT_BY_COMMENTS;

    @Column
    public Long SUBMIT_FOR_HOD_FLAG;

}
