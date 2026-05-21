package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_PIECERATEPOLICY")
public class PrPriceratepolicy extends Model {

	@Id
	@Column(updatable = false)
	public Long PIECERATEPOLICY_NO;

	@Column
	public Long ARTICLE_NO;

	@Column
	public Long ARTICLESIZE_NO;

	@Column
	public Long ARTICLEPROCESS_NO;

	@Column
	public Double UNIT_RATE;

}
