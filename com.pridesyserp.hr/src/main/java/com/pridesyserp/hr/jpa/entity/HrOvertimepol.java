package com.pridesyserp.hr.jpa.entity;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.sql.Date; 
import javax.validation.constraints.*; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="HR_OVERTIMEPOL") 
public class HrOvertimepol   extends Model{ 

@Id
@Column(updatable = false)
public Long OVERTIMEPOL_NO;

@Column
public Long JOBTITLE_NO;

@Column
public Long MAXOTDR;

@Column
public Double OTRATE_AMT;

@Column
public Double OT_PER;

@Column
public String OT_PERON;

@Column
public Double EXTOTRATE_AMT;

@Column
public Double EXOT_PER;

@Column
public String EXOT_PERON;

@Column
public Long MAXEXOTDR;

@Column
public Date RULE_DATE;

@Column
public String DAY_STAT;

@Column
public Long ELEMENT_NO;

@Column
public Double PROVISION_MONTH;

@Column
public Long IS_EARLYOT;

@Column
public Double MAX_OT_SAL;

@Column
public Double MAX_EXT_OT_SAL;

@Column
public Long CALC_FLG;

@Column
public Long CALC_START_HR;

@Column
public Long CALC_END_HR;

@Column
public Long CALC_COUNT_HR;

@Column
public Long OT_RATE_FLG;

@Column
public Double OT_RATE_FORMULA;

@Column
public Long IS_OT_HR_ROUND;

@Column
public Double ROUND_MIN;

@Column
public Long CASH_RATIO;

@Column
public Long CHEQUE_RATIO;

@Column
public Long IS_APPLY_EARN_BASIC;

@Column
public Double MAX_OT_HR;

@Column
public Double OT_AMT;

@Column
public Double OT_MULTIPLY;

@Column
public Long EXTRA_OT_MULTIPLY;

@Column
public Long IS_OT_FROM_FIRST;

@Column
public Long EARLY_OT_FLAG;

@Column
public Long EARLY_OT_ROUND_MIN;

@Column
public Long OTHOT_PROCESS_WITH_SALARY;

@Column
public Long FIXED_OTRATE_FORMULA;

@Column
public Long FIXED_OTH_OTRATE_FORMULA;

@Transient
public String COMPANY_NAME;

@Transient
public String ELEMENT_NAME;

} 
