
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 * @author rajuan
 */

@Entity
@Table(name = "HR_AIT_POL")
public class HrAitPol extends Model {

	@Id
	@Column(updatable = false)
	public Long AIT_POL_NO;

	@Column
	public String AIT_POL_ID;

	@Column
	public Long ELEMENT_POL_DTL_NO;

	@Column
	public String CALC_ON;

	@Column
	public Long MULTIPLY;

	@Column
	public Long DEPOSIT_PCT;

	@Column
	public Long REBATE_PCT;

	@Column
	public Long MAX_AMT;

	@Column
	public Long MIN_AMT;

	@Transient
	public List<HrAitPolDtl> AIT_DTL_LIST;

}
