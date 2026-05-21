package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_BULLETIN")
public class GrBulletin extends Model {

	@Id
	@Column(updatable = false)
	public Long BULLETIN_NO;

	@Column
	public Long QTN_NO;

	@Column
	public Date BULLETIN_DATE;

	@Column
	public Double SAM;

	@Column
	public String STATUS;

	@Column
	public Long PPH;

	@Column
	public String REMARKS;

	@Column
	public Long BUYER_NO;

	@Column
	public String BUYER_REF;

	@Column
	public Long TGT_100PC_H;

	@Column
	public Long TGT_MANPOWER;

	@Column
	public Double PLANNED_EFF;

	@Column
	public Long BULLETINTEMPLATE_NO;

	@Column
	public String BULLETIN_ID;

	@Column
	public Long REQ_MP_FORMULA;

	@Column
	public Double BUDGETED_MP;

	@Column
	public String STYLE_CATEGORY;

	@Column
	public Double ACTIVE_STATUS;

	@Column
	public Double NO_OF_AMND;

	@Column
	public Double CHECK_BY;

	@Column
	public Date CHECK_DATE;

	@Column
	public Double APPROVE_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long BUYERSTYLE_NO;

	@Column
	public String BULLETIN_TYPE;

	@Column
	public String DESCR;

	@Column
	public Date APPRX_DEL_DATE;

	@Column
	public Long APPRX_ORDER_QTY;

	@Column
	public Double APPROVE_CM;

	@Column
	public Long APPRX_DEL_WEEK;

	@Column
	public Long PROCESS_NO;

	@Column
	public Double SMV_DEVIATION;

	@Column
	public Double ADJUSTED_SMV;

	@Column
	public Long BUYERSEASON_NO;

	@Column
	public Long ORDER_NO;

	@Column
	public Long REF_BULLETIN_NO;

	@Column
	public Double SEWING_RATE;

	@Column
	public Long BULLETIN_SIZESET_TYPE_NO;

	@Column
	public Double STATUS_NO;

	@Column
	public String PROCESS_TYPE;

	@Column
	public Long GMT_ITEM_NO;

	@Column
	public Long FABRIC_TYPE_NO;

	@Column
	public Double BUYERSTYLE_CATEGORY_NO;

	@Column
	public Long BUYERDEPT_NO;

	@Transient
	public List<GrBulletindtl> GR_BULLETINDTL;

}
