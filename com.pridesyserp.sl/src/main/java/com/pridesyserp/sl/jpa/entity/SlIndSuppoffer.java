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
@Table(name = "SL_IND_SUPPOFFER")
public class SlIndSuppoffer extends Model {

	@Id
	@Column(updatable = false)
	public Long INDOFFER_NO;

	@Column
	public String INDOFFER_ID;

	@Column
	public Date INDOFFER_DATE;

	@Column
	public Date EXPIRY_DATE;

	@Column
	public String DESCR;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public Long APPROVE_BY;

	@Column
	public Long URGENT_FLAG;

	@Column
	public String OFFER_STATUS;

	@Column
	public Long CUR_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long FILE_NO;

	@Column
	public Long FILE_SIZE;

	@Column
	public String FILE_NAME;

	@Column
	public String FILE_EXT;

	@Column
	public Long SUPP_REF_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long AMENDMENT_NO;

	@Column
	public Date AMENDMENT_DATE;

	@Column
	public Long OFFERTYPE_NO;

	@Column
	public Long INDREQ_NO;

	@Column
	public Long OG_NO;

	@Column
	public Long INDOFFER_TYPE_NO;

	@Column
	public Long IND_CONTRACT_NO;

	@Column
	public Long IND_NO;

	@Column
	public Long CANCEL_FLAG;

	@Column
	public Long VOID_FLAG;

	@Column
	public Long VOID_BY;

	@Column
	public Long BU_NO;

	@Transient
	public List<SlIndSuppofferdtl> SL_IND_SUPPOFFERDTL;

}
