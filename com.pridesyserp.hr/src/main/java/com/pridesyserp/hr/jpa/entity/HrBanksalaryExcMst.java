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
@Table(name = "HR_BANKSALARY_EXC_MST")
public class HrBanksalaryExcMst extends Model {

    @Id
    @Column(updatable = false)
    public Long BANKSALARY_EXC_MST_NO;

    @TableId
    @Column(updatable = false)
    public String BANKSALARY_EXC_MST_ID;

    @Column
    public Date EFFECTIVE_DATE;

    @Column
    public Long AIT_WITH_BANK;

    @Transient
    public List<HrBanksalaryExc> DTL_LIST;

}
