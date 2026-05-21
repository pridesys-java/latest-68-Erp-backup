package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_HANDICRAFTPROD")
public class PrHandicraftprod extends Model {

	@Id
	@Column(updatable = false)
	public Long HANDICRAFTPROD_NO;

	@Column
	public Long PIECERATEPOLICY_NO;

	@Column
	public Long ARTICLE_NO;

	@Column
	public Long ARTICLESIZE_NO;

	@Column
	public Long ARTICLEPROCESS_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Date PROD_DATE;

	@Column
	public Double PROD_QTY;

	@Column
	public Long SUPERVISOR_NO;

	@Column
	public Long INCHARGE_NO;

	@Column
	public Long MANAGER_NO;

	@Column
	public Long SHIFT_NO;

	@Column
	public Long BU_NO;

}
