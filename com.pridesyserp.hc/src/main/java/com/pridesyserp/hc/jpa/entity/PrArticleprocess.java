package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_ARTICLEPROCESS")
public class PrArticleprocess extends Model {

	@Id
	@Column(updatable = false)
	public Long ARTICLEPROCESS_NO;

	@Column
	public Long PRODPROCESS_NO;

	@Column
	public Long ARTICLE_NO;

}
