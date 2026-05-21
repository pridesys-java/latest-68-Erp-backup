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
@Table(name ="HR_LATERULE") 
public class HrLaterule   extends Model{ 

@Id
@Column(updatable = false)
public Long LATERULE_NO;

@Column
public Long JOBTITLE_NO;

@Column
public Long LATE_DAY;

@Column
public Long ELEMENT_NO;

@Column
public Double PER;

@Column
public String PERON;
//special case database does not accept decimal value
@Column
public Long AMT;

@Column
public Date RULE_DATE;

@Column
public Double PROVISION_MONTH;

@Column
public Long IS_DAY_SEQ;

@Column
public Double MAX_AMT;

@Column
public Long CASH_RATIO;

@Column
public Long CHEQUE_RATIO;

@Column
public Long WORKING_DAY_ONLY;

@Column
public String LATE_DAY_TYPE;

@Column
public Long EFFECT_ON_ATTNBONUS;
@Transient
public String COMPANY_NAME;

@Transient
public String ELEMENT_NAME;

} 
