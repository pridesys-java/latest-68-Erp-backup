package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LEAVE")
public class HrLeave extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long LEAVE_NO;

	@Column
	public String LEAVE_NAME;

	@Column
	public Long ENCASHMENT;

	@Column
	public Long HOLIDAY_CHECK;

	@Column
	public Long PAY;

	@Column
	public String PRIFIX_NAME;

	@Column
	public String LEAVE_TYPE;

	@Column
	public Long IS_APPLICABLE;

	@Column
	public Long ENCASHMENT_ELEMENT;

	@Column
	public Long RELEIVER_NEED;

	@Column
	public Double BALANCE_SHOW;

	@Column
	public Long EXCLUDE_FOR_ATTND_BONUS;

	@Column
	public Long PROCESS_SEPARATELY;

	@Column
	public Double DIV_FACTOR;

	@Column
	public Double MULTI_FACTOR;

	@Column
	public Double NO_OF_PAYMENT_INSTALLMENT;

	@Column
	public Double ATTENDANCE_BONUS_EFFECT;

	@Column
	public Double HOLIDAY_PRESENT_CHECK;

	@Column
	public Double WEKEND_PRESENT_CHECK;

	@Column
	public Double MAX_EL_DAYS;

	@Column
	public Double ABSENT_CHECK;

	@Column
	public Double ADJUST_WITH_DOJ;

	@Column
	public Long FINAL_APPROVE_BY;

	@Column
	public Long FINAL_APPROVE_FLAG;

	@Column
	public Long EFFECT_ON_EL;

	@Column
	public Double BILL_PROCESS;

	@Column
	public Double ATTENDANCE_BONUS_CONSIDER;

	@Column
	public Long EFFECT_REVENUE_STAMP;

	@Column
	public Long IS_SEQUENCIAL;

	@Column
	public Long IS_SEQUENTIAL;

	@Column
	public Double PER_DAY_SAL_DIV;

	@Column
	public Long ENABLE_RANDOM_ENTRY;

	@Column
	public Long REF_ID;

	@Column
	public Long REF_LEAVE_ID;

	@Column
	public Double PREV_NO_OF_MON_FOR_COMP;

	@Column
	public Double NO_OF_PAYMENT_INSTALLMENT_COMP;

	@Column
	public Long APPLY_WITHOUT_APPROVE;

	@Column
	public Double PREV_NO_OF_MONTH;

	@Transient
	public HrLeavepol HRLEAVEPOL;

	@Transient
	public List<HrLeavepol> DTL_POL_LIST;

	@Transient
	public String FINAL_APPROVAL_NAME;
	@Transient
	public String MULTI_FACTOR_NAME;
	@Transient
	public String DIV_FACTOR_NAME;

	@Transient
	public Double HR_LEAVE_HOUR;

}
