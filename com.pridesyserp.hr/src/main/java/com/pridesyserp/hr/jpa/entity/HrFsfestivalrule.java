
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_FSFESTIVALRULE")
public class HrFsfestivalrule extends Model {

	@Id
	@Column(updatable = false)
	public Long FSFESTIVALRULE_NO;

	@Column
	public Long FS_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Long AMT;

	@Column
	public String PERON;

	@Column
	public Long PER;

	@Column
	public Long SAL;

	@Column
	public Long MAX_AMT;

	@Column
	public Long LOOKUPDTL_NO;

}
