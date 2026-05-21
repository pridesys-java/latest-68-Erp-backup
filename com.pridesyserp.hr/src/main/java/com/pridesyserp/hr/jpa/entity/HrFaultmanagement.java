package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_FAULTMANAGEMENT")
public class HrFaultmanagement extends Model {

    @Id
    @Column(updatable = false)
    public Long FAULTMANAGEMENT_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Date FROM_DATE;

    @Column
    public Date TO_DATE;

    @Column
    public Date TRAN_DATE;

    @Column
    public String REASON;

    @Column
    public String FAULT_TYPE;

    @Column
    public Long LETTER_NO;

    @Column
    public Long ISSUED_BY;

    @Column
    public Long BU_NO;

    @Column
    public Long LETTER_TYPE_NO;

    @Column
    public Date LETTER_SEND_DATE;

    @Column
    public String REF_SHOWCAUSE_NO;

    @Column
    public Date LETTER_RCV_DATE;

    @Column
    public Long LETTER_RCV_BY;
    @Column
    public String NLS_REASON;

//    @Transient
//    public List<HrFaultletterType> DTL_LIST;
    @Transient
    public String EMP_NAME_ID;
    @Transient
    public String JOBTITLE;
    @Transient
    public Long JOBTITLE_NO;
    @Transient
    public String LETTER_ISSUED_BY_NAME;
    @Transient
    public String LETTER_RCV_BY_NAME;
    @Transient
    public String LETTER_DESC;

    @Transient
    public String ALLOCATE_MANPOWER;

    @Transient
    public String EMP_ID;

    @Transient
    public String BU_NAME_ORG;
     @Transient
    public String ISSUED_BY_NAME;

}
