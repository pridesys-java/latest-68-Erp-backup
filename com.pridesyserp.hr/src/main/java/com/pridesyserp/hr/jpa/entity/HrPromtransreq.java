package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_PROMTRANSREQ")
public class HrPromtransreq extends Model {

    @Id
    @Column(updatable = false)
    public Long PROMTRANSREQ_NO;

    @Column(updatable = false)
    public String PROMTRANSREQ_ID;

    @Column
    public String PROMTRANSREQ_FILE_NO;

    @Column
    public Date PROMTRANSREQ_DATE;

    @Column
    public String PROMTRANSREQ_TYPE;

    @Column
    public Long PROMTRANSREQ_COM_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long CURRENT_JOBTITLE_NO;

    @Column
    public Long CURRENT_BU_NO;

    @Column
    public Long DESIRED_JOBTITLE_NO;

    @Column
    public Long DESIRED_BU_NO;

    @Column
    public Long APPROVED_JOBTITLE_NO;

    @Column
    public Long APPROVED_BU_NO;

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
    public String PROMTRANSREQ_STAT;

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
    public String COMMITEE_DESCR;

    @Column
    public Long COMMITEE_SUBMIT;

    @Column
    public Long COMMITEE_SUBMITBY;

    @Column
    public Date COMMITEE_SUBMITDATE;

    @Column
    public Long COMMITEE_REJECT;

    @Column
    public Long COMMITEE_REJECTBY;

    @Column
    public Date COMMITEE_REJECTDATE;

    @Column
    public Long VARIFICATION_REJECT;

    @Column
    public String VARIFICATION_COMM;

    @Column
    public String HOD_COMM;

    @Column
    public Long SENT_TO_DA_FLAG;

    @Column
    public Long SENT_TO_DA_BY;

    @Column
    public Date SENT_TO_DA_DATE;

    @Column
    public String DA_COMMENTS;

    @Column
    public Long RETURN_FROM_DA_FLAG;

    @Column
    public Long RETURN_FROM_DA_BY;

    @Column
    public Date RETURN_FROM_DA_DATE;

    @Column
    public String REASON;
    
    @Column
    public Long PROMTRANS_FILE_NO;
    
    @Column
    public Long HOD_EMP_VALID_FLAG;
    
    @Column
    public Long SUBMIT_FOR_HOD_FLAG;
    
    @Column
    public Long SL;

}
