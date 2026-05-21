package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_NOC")
public class HrNoc extends Model {

    @Id
    @Column(updatable = false)
    public Long NOC_NO;

    @Column(updatable = false)
    public String NOC_ID;

    @Column
    public String NOC_FILE_NO;

    @Column
    public Date NOC_DATE;

    @Column
    public Long EMP_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long BU_NO;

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
    public String NOC_STAT;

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
    public Long NOC_REJECT;

    @Column
    public Date NOC_REJECT_DATE;

    @Column
    public Long NOC_TYPE_NO;

    @Column
    public String DIS_ACT_APPROVE_COMMENT;

    @Column
    public Long NOC_REJECT_BY;

    @Column
    public String NOC_REJECT_BY_COMMENTS;
    
    @Transient
    public List<HrNocFamily> DTL_LIST;

}
