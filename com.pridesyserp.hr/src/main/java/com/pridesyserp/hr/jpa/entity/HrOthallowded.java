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
@Table(name = "HR_OTHALLOWDED")
public class HrOthallowded extends Model {

    @Id
    @Column(updatable = false)
    public Long OTHALLDED_NO;

    @Column
    public Long ELEMENT_NO;
    @Column
    public Date ALLDED_DATE;
    @Column
    public String DESCR;

    @Column
    public String TRAN_ID;
    @Column
    public Long WITH_SAL;

    @Column
    public Double AMT;
    @Column
    public Double PER;
    @Column
    public String PER_ON;
    @Column
    public Long APPROVED_BY;

//@Column
//public Double MAX_AMT;
    @Column
    public Date EFFECTIVE_DATE;

    @Transient
    public List<HrOthalldeddtl> DTL_LIST;

    @Transient
    public String EMP_NAME_ID;

    @Transient
    public String APPROVED_BY_NAME;

}
