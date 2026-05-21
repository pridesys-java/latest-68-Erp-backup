package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_ATTN_REQ")
public class HrAttnReq extends Model {

    @Id
    @Column(updatable = false)
    public Long ATTN_REQ_NO;


    @Column
    public String ATTN_REQ_ID;

    @Column
    public Date REQ_DATE;

    @Column
    public Date ATTN_DATE;

    @Column
    public java.sql.Timestamp IN_TIME;

    @Column
    public java.sql.Timestamp OUT_TIME;

    @Column
    public Long EMP_NO;

    @Column
    public Long SERVICE_TYPE_NO;

    @Column
    public Long APPLIED_TO;

    @Column
    public String REQ_STATUS;

    @Column
    public Long STATUS_NO;

    @Column
    public String REMARKS;

    @Column
    public Long NEXT_STATUS_NO;

    @Column
    public Long ATTN_REQMST_NO;

    @Transient
    public String BU_NAME;
    @Transient
    public String EMP_ID;
    @Transient
    public String EMP_NAME;
    @Transient
    public String JOBTITLE;

    @Transient
    public String SHIFT_IN_TIME;

    @Transient
    public String SHIFT_OUT_TIME;

    @Transient
    public String CURR_SHIFT;

    @Transient
    public String SHIFT_ID;

    @Transient
    public Date ATTN_START_DATE;

    @Transient
    public Date ATTN_END_DATE;

    @Transient
    public Long HW_DAY;

    @Transient
    public Long BU_NO;

    @Transient
    public String IN_TIME_ST;
    @Transient
    public String OUT_TIME_ST;

    @Transient
    public String OUT_MSG;

}
