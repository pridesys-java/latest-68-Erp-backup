package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "PR_DESIGN")
public class PrDesign extends Model {

	@Id
	@Column(updatable = false)
	public Long DESIGN_NO;

	@Column
	public String DESIGN_ID;

	@Column
	public Date DESIGN_DATE;

	@Column
	public String DESIGN_DESCR;

	@Column
	public String COL1;

	@Column
	public String COL2;

	@Column
	public String COL3;

	@Column
	public String COL4;

	@Column
	public String COL5;

	@Column
	public String COL6;

	@Column
	public String COL7;

	@Column
	public String COL8;

	@Column
	public String COL9;

	@Column
	public String COL10;

	@Column
	public Long AMENDMENT_NO;

	@Column
	public Date AMENDMENT_DATE;

	@Column
	public Long SALE_PRICE;

	@Column
	public String DESIGN_NAME;

	@Column
	public Long FILE_NO;

	@Column
	public Long FILE_SIZE;

	@Column
	public String FILE_NAME;

	@Column
	public String FILE_EXT;

	@Column
	public Long DESIGNTYPE_NO;

	@Column
	public Long INACTIVE_FLAG;

	@Column
	public Long TGT_FG_ITEM_NO;

	@Column
	public String DESIGN_STATUS;

	@Column
	public Long DESIGN_BY;

	@Column
	public Long COLOR_NO;

	@Transient
	public List<PrDesignfg> PR_DESIGNFG;

}
