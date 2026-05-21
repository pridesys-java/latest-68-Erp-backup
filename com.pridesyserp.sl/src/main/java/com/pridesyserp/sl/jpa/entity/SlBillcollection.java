package com.pridesyserp.sl.jpa.entity;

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
@Table(name = "SL_BILLCOLLECTION")
public class SlBillcollection extends Model {

	@Id
	@Column(updatable = false)
	public Long COLL_NO;

	@TableId
	@Column(updatable = false)
	public String COLL_ID;

	@Column
	public Date COLL_DATE;

	@Column
	public String DESCR;

	@Column
	public Long V_NO;

	@Column
	public Date GL_POSTDATE;

	@Column
	public String COLLECT_FORM;

	@Column
	public Long COLL_VTYPE_NO;

	@Transient
	public List<SlBillcollectionDtl> DTL_LIST;

	@Transient
	public List<SlBillcollectionDist> DTL_LIST_DIST;

	@Transient
	public Date POST_DATE;

	@Transient
	public Long GL_CHECK;

	@Transient
	public Long VOUCHER_OPTION;

}
