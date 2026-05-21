package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "PR_ARTICLE")
public class PrArticle extends Model {

	@Id
	@Column(updatable = false)
	public Long ARTICLE_NO;

	@Column
	public String ARTICLE_ID;

	@Column
	public Date ARTICLE_DATE;

	@Column
	public String ARTICLE_NAME;

	@Column
	public String REMARKS;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long PRODUCTTYPE_NO;

	@Column
	public Long ACTIVE_FLAG;

	@Transient
	public List<PrArticlesize> PR_ARTICLESIZE;

	@Transient
	public List<PrArticleprocess> PR_ARTICLEPROCESS;

}
