package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_ITEMRATE_CHANGES")
public class SlItemrateChanges extends Model {

	@Id
	@Column(updatable = false)
	public Long ITEMRATE_CHANGES_NO;

	@Column
	public String ITEMRATE_CHANGES_ID;

	@Column
	public Date ITEMRATE_CHANGES_DATE;

	@Column
	public String DESCR;

	@Column
	public String SUPPLIER_NAME;

	@Column
	public Long REF_COMPANY_NO;

	@Transient
	public List<SlItemrateChangesdtl> DTL_LIST;

}
