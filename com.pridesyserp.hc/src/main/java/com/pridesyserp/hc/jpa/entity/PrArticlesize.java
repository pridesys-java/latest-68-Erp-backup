package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_ARTICLESIZE")
public class PrArticlesize extends Model {

	@Id
	@Column(updatable = false)
	public Long ARTICLESIZE_NO;

	@Column
	public String SIZE_NAME;

	@Column
	public Long ARTICLE_NO;

}
