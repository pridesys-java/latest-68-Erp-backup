package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
//import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_PROJECTION")
public class GrProjection extends Model {

	@Id
	@Column(updatable = false)
	public Long PROJECTION_NO;

	@Column
	public String PROJECTION_ID;

	@Column
	public Date PROJECTION_DATE;

	@Column
	public Long BUYER_NO;

	@Column
	public Long BUYERSTYLE_NO;

	@Column
	public Long BUYERDEPT_NO;

	@Column
	public Long BUYERSEASON_NO;

	@Column
	public Long MERCHAN_USER_NO;

	@Column
	public Long YEAR;

	@Column
	public Long GMT_ITEM_NO;

	@Column
	public Double SAM;

	@Column
	public Double PPH;

	@Column
	public String DESCRIPTION;

	@Column
	public Long ACC_HOLDER_NO;

	@Column
	public Long GMTTYPE_NO;

	@Column
	public Long BUYERSTYLE_CATEGORY_NO;

	@Column
	public Long BUYERSUBDEPT_NO;

	@Column
	public String PROCESS_TYPE;

	@Transient
	public List<GrProjectiondtl> GR_PROJECTIONDTL;

	// #IMPORT_SECTION#

}
