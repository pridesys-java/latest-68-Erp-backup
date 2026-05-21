package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_JOBTITLEBASIC")
public class HrJobtitlebasic extends Model {

    @Id
    @Column(updatable = false)
    public Long JOBTITLEBASIC_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Long SCALE_NO;

//    @Transient
//    public List<HrPfrule> PF_RULE_LIST;
    @Transient
    public Long JTPAYROLL_NO;

    @Transient
    public String ELEMENT_NAME;
    @Transient
    public String COMPANY_NAME;

    @Transient
    public Date EFFECTIVE_DATE;
}
