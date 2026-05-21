package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_INCREMENT")
public class HrIncrement extends Model {

	@Id
	@Column(updatable = false)
	public Long INCREMENT_NO;

	@Column
	public Date INCREMENT_DATE;

	@Column
	public Long EMP_NO;

	@Column
	public Double OLD_BASIC;

	@Column
	public Double NEW_BASIC;

	@Column
	public Double INCREMENT_RULE_PER;

	@Column
	public Long PRV_EMPPAYROLLNO;

	@Column
	public Long APPROVED_BY;

	@Column
	public Long SCALE_NO;

	@Column
	public Double INCREMENT_RULE_AMT;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long BU_NO;

	@Column
	public Double ACTUAL_INCR_AMT;

	@Column
	public String ACTUAL_INCR_ON;

	@Column
	public Double ACTUAL_INCR_PER;

	@Column
	public Double OLD_GROSS;

	@Column
	public Double NEW_GROSS;

	@Column
	public Long INCREMENT_TYPE;

	@Column
	public Long STEP_NO;

	@Column
	public Date OLD_JOBTITLE_DATE;

	@Column
	public Double BASIC;

	@Column
	public Double SPECIAL_BASIC;

	@Column
	public Long INCREMENT_ELEMENT1;

	@Column
	public Date NEXT_INCREMENT_DATE;

	@Column
	public Date OLD_NEXT_INCREMENT_DATE;

	@TableId
	@Column(updatable = false)
	public String INCREMENT_ID;

	@Column
	public String REMARKS;

	@Column
	public Long OLD_SCALE_NO;

	@Column
	public Date OLD_STEP_NO;

	@Transient
	public Long ELEMENT_NO;

	@Transient
	public Long EMPPAYROLL_NO;

	@Transient
	public Long OUT_STATUS;

	@Transient
	public String OUT_MSG;

	@Transient
	public String DTL_NAME;

	@Transient
	public Double INC_RATE;

	@Transient
	public Double INC_BASIC_AMT;

	@Transient
	public Double CURR_GROSS;

	@Transient
	public Long JOBTITLE_LIST_NO;

	@Transient
	public Date JOIN_DATE;

	@Transient
	public Long CTRL_SCALE_NO;

	@Transient
	public Long PER;

	@Transient
	public String PER_ON;

	@Transient
	public Double MAX_AMT;
	
	@Transient
	public Double MIN_AMT;

	@Transient
	public Double INC_AMT;

	@Transient
	public Date NEXT_INCR_DATE;

	@Transient
	public Date JOBTITLE_DATE;

	@Transient
	public Long PAYROLLDTL;

	@Transient
	public Double INC_BASIC;

	@Transient
	public Long POST_OUT_STATUS;

	@Transient
	public String POST_OUT_MSG;

	@Transient
	public String OUT_REF;

	@Transient
	public String POST_OUT_REF;

	@Transient
	public Double INC_PER;

	@Transient
	public Double AMT;

	@Transient
	public Double CURRENT_BASIC;

	@Transient
	public String TYPE;

	@Transient
	public String APPROVE_BY;

	@Transient
	public Long CHK_SELECT;

	@Transient
	public String EMP_ID;
	
	@Transient
	public String EMP_NAME_ID;
	
	@Transient
	public String message;
	
	@Transient
	public Double CURRENT_GROSS;
	
	@Transient
	public int result;

}
