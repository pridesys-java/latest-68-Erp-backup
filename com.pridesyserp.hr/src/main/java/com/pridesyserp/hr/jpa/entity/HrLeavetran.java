package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LEAVETRAN")
public class HrLeavetran extends Model {

    @Id
    @Column(updatable = false)
    public Long LEAVETRAN_NO;

    @Column
    public Long LEAVE_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Date TRAN_DATE;

    @Column
    public Date LEAVE_STDATE;

    @Column
    public Date LEAVE_ENDDATE;

    @Column
    public Double LEAVE_HOUR;

    @Column
    public Double OBAL_HOUR;

    @Column
    public String DESCR;

    @Column
    public Double ENCASH_AMT;

    @Column
    public Double APP_REJOINHOUR;

    @Column
    public Date JOIN_DATE;

    @Column
    public Long APPROVE;

    @Column
    public String LEAVE_REASON;

    @Column
    public String TRAN_TYPE;

    @Column
    public Long APPROVED_BY;

    @Column
    public Long APPLICATION_TO;

    @Column
    public Double LASTDAY_HOUR;

    @Column
    public Double FIRSTDAY_HOUR;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long PERIOD_NO;

    @Column
    public Long SHIFTDTL_NO;

    @Column
    public Long FORWARD_TO;

    @Column
    public Long FORWARD_STEP;

    @Column
    public Long REF_EMP_NO;

    @Column
    public Long REF_STATUS;

    @Column
    public String REF_DESCR;

    @Column
    public String LEAVE_ADDRESS1;

    @Column
    public String LEAVE_ADDRESS2;

    @Column
    public String LEAVE_PHONE1;

    @Column
    public String LEAVE_PHONE2;

    @Column
    public String LEAVE_STATION;

    @Column
    public Date APP_STDATE;

    @Column
    public Date APP_ENDDATE;

    @Column
    public Double APP_LEAVE_HOUR;

    @Column
    public Long ENCASHMENT;

    @Column
    public Double ENCASH_AMT_PER_LEAVE;

    @Column
    public Long ENCASH_FLAG;

    @Column
    public String PROCESS_TYPE;

    @Column
    public Double STATUS_NO;

    @Column
    public String STATUS;
    
    @Column
    public Double NEXT_STATUS_NO;
    
    @Column
    public Date EXPECTED_DELIVERY_DATE;

    @Transient
    public Long TASK;
    @Transient
    public String REMARKS;

    @Transient
    public Long BU_NO;

    @Transient
    public Date START_PERIOD_DATE;

    @Transient
    public Date END_PERIOD_DATE;

    @Transient
    public Long OBAL_DAY;

    @Transient
    public Long ENJOYED_DAY;

    @Transient
    public Long ENCASHED_DAY;
    @Transient
    public Long CBAL_DAY;

    @Transient
    public Date PERIOD_DATE;

    @Transient
    public String EMP_NAME_ID;
    @Transient
    public String JOBTITLE;

    @Transient
    public Long EMP;
    @Transient
    public Long LEAVE;
    @Transient
    public Long APP_TO;

    @Transient
    public Long PERIOD;

    @Transient
    public Date DATE_MASS;

    @Transient
    public Date START_DATE;
    @Transient
    public Date END_DATE;

    @Transient
    public Long EMP_JOBTITLE_NO;

    @Transient
    public String LEAVE_STATUS;

    @Transient
    public String APP_TO_NAME_ID;
    @Transient
    public String APPROVED_BY_NAME;
    @Transient
    public String LEAVE_NAME;

    @Transient
    public Long OUT_STATUS;

    @Transient
    public String OUT_MSG;

    @Transient
    public String ATTN_SCHEDULE_POL;
    @Transient
    public String HOLIDAY_CHECK;
    @Transient
    public String APPLY_BY;
    @Transient
    public String APP_PROCESSTYPE_NO;
    @Transient
    public String APPROVED_TO_NAME;
    @Transient
    public String SUBMENU_ID;
    @Transient
    public String LEAVE_STAT;
    @Transient
    public String PRIFIX_NAME;
    @Transient
    public Double LEAVE_DAY;

    @Transient
    public String LEAVE_HOUR_TYPE;

    @Transient
    public Date APP_DATE;

    @Transient
    public Long APP_TO_NO;
    
      

}
