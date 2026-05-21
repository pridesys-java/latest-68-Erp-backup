package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HC_PROCESSTEMPLATE")
public class PrProcesstemplate extends Model {

	@Id
	@Column(updatable = false)
	public Long PROCESSTEMPLATE_NO;

	@Column
	public String PROCESSTEMPLATE_ID;

	@Column
	public String PROCESSTEMPLATE_NAME;

	@Transient
	List<PrProcesstemplatedtl> HC_PROCESSTEMPLATEDTL;

}
