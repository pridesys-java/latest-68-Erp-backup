package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="IN_EMPWISE_CS_ITEMCAT") 
public class InEmpwiseCsItemcat extends Model{ 

	@Id
	@Column(updatable = false)
	public Long EMPWISECSITEMCAT_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long CATEGORY_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long STATUS;

	@Column
	public Long BU_NO;

} 
