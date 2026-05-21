package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SA_LOOKUPDTL")
public class HrSaLookupdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long LOOKUPDTL_NO;

	@Column
	public Long LOOKUP_NO;

	@Column
	public String DTL_NAME;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public String DESCR;

	@Column
	public Long LOOKUPDTL_NO_PARENT;

	@Column
	public Long SL_NO;

	@Column
	public String SHORT_NAME;

	@Column
	public String NLS_NAME;

	@Column
	public Long OLD_PK_NO;

	@Column
	public Long PK_NO;

	@Column
	public Long PK_REF_NO;

	@Column
	public String NLS_NAME_UNI;
	
	@Transient
    public List<HrSaThana> DTL_THANA_LIST;

}
