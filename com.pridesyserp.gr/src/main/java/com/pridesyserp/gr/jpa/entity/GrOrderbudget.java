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
@Table(name ="GR_ORDERBUDGET") 
public class GrOrderbudget extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERBUDGET_NO;

	@Column
	public String BUDGET_SL;

	@Column
	public Date BUDGET_DATE;

	@Column
	public Long ORDER_QTY;

	@Column
	public Double ORDER_VALUE;

	@Column
	public String NOTE;

	@Column
	public Long LC_FILE_NO;

	@Column
	public Long CONTRACT_NO;

	@Column
	public Long MERCHAN_USER_NO;

	@Column
	public Long OUR_REF_NO;

	@Column
	public String ORDERBUDGET_ID;

	@Column
	public Double SMV_QTD;

	@Column
	public Double SMV_IE;

	@Column
	public Long BUYERSTYLE_NO;

	@Column
	public Long APPROVE_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long CHECK_BY;

	@Column
	public Date CHECK_DATE;

	@Column
	public Long FINAL_APPROVE_BY;

	@Column
	public Date FINAL_APPROVE_DATE;

	@Column
	public Long AUDIT_BY;

	@Column
	public Date AUDIT_DATE;

	@Column
	public Long AUDIT_FLAG;

	@Column
	public Long AMENDMENT_NO;

	@Column
	public Long INACTIVE_FLAG;

	@Column
	public Long BUYERDEPT_NO;

	@Column
	public String CONSUM_TYPE;

	@Column
	public Long BUYERSEASON_NO;

	@Column
	public Long ACC_HOLDER_NO;

	@Column
	public Double COMMERCIAL_COST;

	@Column
	public Double COMMISSION_COST;

	@Column
	public Double AIT_COST;

	@Column
	public Double CM_COST;

	@Column
	public Long GMT_ITEM_NO;

	@Column
	public Date FIRST_DEL_DATE;

	@Column
	public Long STATUS_NO;

	@Column
	public Long SEND_BACK_STATUS_NO;

	@Column
	public Long APPROVED_FLAG;

	@Column
	public Double SAM;

	@Column
	public Long TNAJOB_NO;

	@Column
	public Double CORPORATE_COST;

	@Column
	public Long QTN_NO;

	@Column
	public Long ORDERPI_NO;

	@Column
	public Double COMMISSION_COST_PCT;

	@Column
	public Double CORPORATE_COST_PCS;

	@Column
	public String BUDGETDTL_BASED_ON;

	@Column
	public String PROCESS_TYPE;

	    @Transient
    public List<GrOrderbudgetval> GR_ORDERBUDGETVAL;

    @Transient
    public List<GrOrderbudgetdtl> GR_ORDERBUDGETDTL;

    

    
    //#IMPORT_SECTION#



} 
