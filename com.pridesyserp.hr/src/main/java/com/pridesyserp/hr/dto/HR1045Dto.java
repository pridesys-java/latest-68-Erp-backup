package com.pridesyserp.hr.dto;

import com.pridesyserp.hr.jpa.entity.HrFspfrule;
import com.pridesyserp.hr.jpa.entity.HrFssalelement;
import com.pridesyserp.hr.jpa.entity.HrFseleaverule;
import com.pridesyserp.hr.jpa.entity.HrFsfestivalrule;
import com.pridesyserp.hr.jpa.entity.HrFsgratuitydedrule;
import com.pridesyserp.hr.jpa.entity.HrFsgratuityrule;
import com.pridesyserp.hr.jpa.entity.HrFsnoticerule;
import java.util.List;

/**
 *
 * @author LENOVO
 */

public class HR1045Dto {
	public List<HrFseleaverule> LEAVERULE_LIST;
	public List<HrFsgratuityrule> GRATUITY_RULE_LIST;
	public List<HrFspfrule> HR_FSPFRULE;
	public List<HrFssalelement> HR_FSSALELEMENT;
	public List<HrFsnoticerule> HR_FSNOTICERULE;
	public List<HrFsfestivalrule> HR_FSFESTIVALRULE;

}
