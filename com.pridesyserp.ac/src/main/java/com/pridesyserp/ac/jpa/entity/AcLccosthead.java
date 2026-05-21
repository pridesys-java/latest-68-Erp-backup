package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AC_LCCOSTHEAD")
public class AcLccosthead extends Model {

	@Id
	@Column(updatable = false)
	public Long LCCOSTHEAD_NO;

	@TableId
	public String LCCOSTHEAD_ID;

	@Column
	public String LCCOSTHEAD_NAME;

	@Column
	public Long DEFAULT_VALUE;

	@Column
	public Long LCM_FLAG;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public String DESCR;

	@Column
	public Long LOOKUPDTL_NO;

	@Column
	public String LC_TYPE;

	
}
