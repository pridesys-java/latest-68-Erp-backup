package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "HR_JOBNOTICE")
public class HrJobNotice extends Model {

    @Id
    @Column(updatable = false)
    public Long JOBNOTICE_NO;

    @Column
    public String JOBNOTICE_ID;

    @Column
    public Date JOBNOTICE_DATE;

    @Column
    public Date APPLICATION_ST_DATE;

    @Column
    public Date DEADLINE_DATE;

    @Column
    public Date AGE_UPTO_DATE;

    @Column
    public String NOTICE_DESC;

    @Column
    public Long PUBLISH_FLAG;

    @Column
    public String STATUS;
    
    @Column
    public Long STATUS_NO;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Column
    public String HEADER;

    @Column
    public String BODY;

    @Column
    public String FOOTER;

    @Column
    public Date MEMO_DATE;

    @Column
    public String MEMO_NO;

    @Column
    public Long REQ_NO;

    @Transient
    public List<HrJobNoticeDtl> DTL_LIST;
}
