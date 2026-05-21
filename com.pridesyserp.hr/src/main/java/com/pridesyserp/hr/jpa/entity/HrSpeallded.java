package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import java.util.Map;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SPEALLDED")
public class HrSpeallded extends Model {

    @Id
    @Column(updatable = false)
    public Long SPALLDED_NO;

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

    @Column
    public Double MAX_AMT;

    @Column
    public Date EFFECTIVE_DATE;

    @Column
    public Long SAL_DED_ELEMENT;

    @Column
    public Date SAL_DED_DATE;

    @Transient
    public List<HrSpealldeddtl> DTL_LIST;

    @Transient
    public String ELEMENT_NAME;
    @Transient
    public String EMP_NAME_ID;

    @Transient
    public Long EMP_NO;
    @Transient
    public Double CURRENT_BASIC;

    @Transient
    public Double CURRENT_GROSS;

    @Transient
    public String APPROVED_BY_NAME;

    @Transient
    public Long SPALLDED_PER;
    @Transient
    public String PERON;

    @Transient
    public Long GROUP_FLAG;

    @Transient
    public Double DAY;

    @Transient
    public Double HOUR;

    @Transient
    public String DAYON;
    @Transient
    public String EARNING_TYPE;

    @Transient
    public String REMARKS;

    @Transient
    public Long ELEMENT_LIST;

    @Transient
    public Long JOBRULE_APPLY;

    @Transient
    public String OUT_REF;

    @Transient
    public Double DED_AMT;
    @Transient
    public Double SPALLDED_AMT;
    @Transient
    public Long CASH_RATIO;

    @Transient
    public Long CHEQUE_RATIO;
    @Transient
    public Double CASH_AMT;

    @Transient
    public Double CHEQUE_AMT;

    @Transient
    public Long CHK_COPIED_NOW;

    @Transient
    public Double AMOUNT;
    @Transient
    public Double PAID_AMT;

    @Transient
    public Map result;

    @Transient
    public List RESULT_LIST;

    @Transient
    public String N_EMP_ID;

    @Transient
    public String EMP_LIST_NO;

    @Transient
    public Long ROUND_DIV;

    @Transient
    public Long ROUND_D;

    @Transient
    public Long ROUND_U;

    @Transient
    public String FILE_NAME;

    @Transient
    public String SHEET_NAME;
    @Transient
    public String SESSION_NO;

}
