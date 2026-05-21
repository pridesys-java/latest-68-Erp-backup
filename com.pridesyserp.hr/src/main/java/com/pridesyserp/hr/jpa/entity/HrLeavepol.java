package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.*;

@Entity
@Table(name = "HR_LEAVEPOL")
public class HrLeavepol extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long LEAVEPOL_NO;

    @Column(updatable = false)
    public Long LEAVE_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long MAX_DURATION;

    @Column
    public Long PERIOD_NO;

    @Column
    public Long DIV_FACTOR;

    @Column
    public Double WORKING_DURATION;

    @Column
    public Long ELMONTH_DURATION;

    @Column
    public Long EL_FISCAL_YEAR;

    @Column
    public Double ENCASH_HOUR_AMT;

    @Column
    public Double ENCASH_PER;

    @Column
    public String ENCASH_PERON;

    @Column
    public Long INTERVAL_DAY;

    @Column
    public Long LIMIT_COUNT;

    @Column
    public Double SAL_PER;

    @Column
    public String SAL_PERON;

    @Column
    public Long PROVISION_MONTH;

    @Column
    public Date RULE_DATE;

    @Column
    public Double SAL_AMT;

    @Column
    public Long EL_ON_ATTN;

    @Column
    public Date RULE_DT;

    @Transient
    public Long MAX_DAY;

    @Transient
    public Date START_PERIOD_DATE;

    @Transient
    public Date END_PERIOD_DATE;

    @Transient
    public Long CHK;

    @Transient
    public Long OLD_MAX_DURATION;

    @Transient
    public String LEAVE_TYPE;
    
    @Transient
    public String MSG;

}
