package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_ITEMRETURN")
public class GrItemreturn extends Model {

	@Id
	@Column(updatable = false)
	public Long ITEMRETURN_NO;

	@Column
	public String ITEMRETURN_ID;

	@Column
	public Date RETURN_DATE;

	@Column
	public Long FROM_DEPT;

	@Column
	public Long TO_DEPT;

	@Column
	public Long RETURN_BY;

	@Column
	public String STATUS;

	@Column
	public Long APPROVED_BY;

	@Column
	public String RETURN_DESC;

	@Column
	public Long OG_NO;

	@Column
	public String ITEM_TYPE;

	@Column
	public Date APPROVED_DATE;

	@Column
	public Long REQ_NO;

	@Transient
	public List<GrItemreturndtl> GR_ITEMRETURNDTL;

}
