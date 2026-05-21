package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_ITEM_LOAD")
public class InItemLoad extends Model {

	@Id
	@Column(updatable = false)
	public Long LOAD_NO;

	@TableId
	@Column(updatable = false)
	public String LOAD_ID;

	@Column
	public Date LOAD_DATE;

	@Column
	public String DESCR;

	@Column
	public Long CREATE_FLAG;

	@Transient
	public String TRN_ID;

	@Transient
	public List<InItemLoaddtl> DTL_LIST;

}
