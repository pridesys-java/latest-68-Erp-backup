package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_OTREQ")
public class HrOtreq extends Model {

    @Id
    @Column(updatable = false)
    public Long REQ_NO;

    @TableId
    @Column(updatable = false)
    public String REQ_ID;

    @Column
    public Date REQ_DATE;

    @Column
    public Long REQ_FROM;

    @Column
    public Long SHIFT_NO;

    @Column
    public String REQ_STAT;

    @Column
    public Long REQ_BY;

    @Column
    public Long APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

    @Column
    public String DESCRIPTION;

    @Column
    public Long MGT_APRV_FLAG;

    @Column
    public Long HR_TYPE;

    @Column
    public Long JOB_TYPE;

    @Column
    public Long NEXT_STATUS_NO;
    @Column
    public Long STATUS_NO;
    @Transient
    public List<HrOtreqdtl> DTL_LIST;

//    @Transient
//    public List<HrOtemp> DTL_LIST_OT_TEMP;
//
//    @Transient
//    public List<HrOtemp> DTL_EMP_LIST;
    @Transient
    public String BU_NAME;
    @Transient
    public String HR_TYPE_NAME;
    @Transient
    public String JOB_TYPE_NAME;
    @Transient
    public String REQ_BY_NAME_ID;
    @Transient
    public String REQ_FROM_NAME;
    @Transient
    public String SHIFT_ID;
    @Transient
    public String STATUS;
    @Transient
    public Long REQDTL_NO;
    @Transient
    public Long BU_NO;

    @Transient
    public Long LINE_NO;
    @Transient
    public Long ZONE_NO;
    @Transient
    public Date ATTN_DATE;

    @Transient
    public Long JOBTITLE_GROUP_NO;

    @Transient
    public Long EMP_NO;
    @Transient
    public Long OTEMP_NO;

}
