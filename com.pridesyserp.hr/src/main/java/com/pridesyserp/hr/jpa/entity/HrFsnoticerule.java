
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_FSNOTICERULE")
public class HrFsnoticerule extends Model {

	@Id
	@Column(updatable = false)
	public Long FSNOTICERULE_NO;

	@Column
	public Long FS_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Long AMT;

	@Column
	public Long MIN_AMT;

	@Column
	public Long MAX_AMT;

	@Column
	public String PERON;

	@Column
	public Long PER;

	@Column
	public Long MONTH;

	@Column
	public Long LOOKUPDTL_NO;

}
