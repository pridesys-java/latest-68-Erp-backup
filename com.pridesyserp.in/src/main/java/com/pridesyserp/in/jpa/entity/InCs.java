package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_CS")
public class InCs extends Model {

	@Id
	@Column(updatable = false)
	public Long CS_NO;

	@Column
	public String CS_ID;

	@Column
	public Date CS_DATE;

	@Column
	public Long BU_NO;

	@Column
	public Long MAIN_GROUP_ID;

	@Column
	public Long STATUS;

	@Column
	public String NOTE;

	@Column
	public Long SUPPLIER_1;

	@Column
	public Long SUPPLIER_2;

	@Column
	public Long SUPPLIER_3;

	@Column
	public Long SUPPLIER_4;

	@Column
	public Long SUPPLIER_5;

	@Column
	public Long PAYMODE_1;

	@Column
	public Long PAYMODE_2;

	@Column
	public Long PAYMODE_3;

	@Column
	public Long PAYMODE_4;

	@Column
	public Long PAYMODE_5;

	@Column
	public Long DISCOUNT_1;

	@Column
	public Long DISCOUNT_2;

	@Column
	public Long DISCOUNT_3;

	@Column
	public Long DISCOUNT_4;

	@Column
	public Long DISCOUNT_5;

	@Column
	public Long ADD_COST_1;

	@Column
	public Long ADD_COST_2;

	@Column
	public Long ADD_COST_3;

	@Column
	public Long ADD_COST_4;

	@Column
	public Long ADD_COST_5;

	@Column
	public String NOTE_1;

	@Column
	public String NOTE_2;

	@Column
	public String NOTE_3;

	@Column
	public String NOTE_4;

	@Column
	public String NOTE_5;

	@Column
	public String LAST_COMMENT;

	@Column
	public Long CUR_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public String PROCURE_TYPE;

	@Column
	public Long COMMENT_STATUS;

	@Column
	public Long FOR_APP_USER_NO;

	@Column
	public Long ATTACHMENT_COUNT;

	@Column
	public Long CATEGORY_NO;

	@Column
	public Long STATUS_NO;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public Long APPROVE_BY;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public String CS_PAYMODE;

	@Column
	public Long INITIAL_CS_VALUE;

	@Column
	public Long VAT_COST_1;

	@Column
	public Long VAT_COST_2;

	@Column
	public Long VAT_COST_3;

	@Column
	public Long VAT_COST_4;

	@Column
	public Long VAT_COST_5;

	@Column
	public Long TAX_COST_1;

	@Column
	public Long TAX_COST_2;

	@Column
	public Long TAX_COST_3;

	@Column
	public Long TAX_COST_4;

	@Column
	public Long TAX_COST_5;

	@Column
	public Long ADVANCE_FLAG_1;

	@Column
	public Long ADVANCE_1;

	@Column
	public Long ADVANCE_FLAG_2;

	@Column
	public Long ADVANCE_2;

	@Column
	public Long ADVANCE_FLAG_3;

	@Column
	public Long ADVANCE_3;

	@Column
	public Long ADVANCE_FLAG_4;

	@Column
	public Long ADVANCE_4;

	@Column
	public Long ADVANCE_FLAG_5;

	@Column
	public Long ADVANCE_5;

	@Column
	public Long VAT_INCLUDED_FLAG_1;

	@Column
	public Long TAX_INCLUDED_FLAG_1;

	@Column
	public String VAT_PAYEE_FLAG_1;

	@Column
	public String TAX_PAYEE_FLAG_1;

	@Column
	public Long VAT_INCLUDED_FLAG_2;

	@Column
	public Long TAX_INCLUDED_FLAG_2;

	@Column
	public String VAT_PAYEE_FLAG_2;

	@Column
	public String TAX_PAYEE_FLAG_2;

	@Column
	public Long VAT_INCLUDED_FLAG_3;

	@Column
	public Long TAX_INCLUDED_FLAG_3;

	@Column
	public String VAT_PAYEE_FLAG_3;

	@Column
	public String TAX_PAYEE_FLAG_3;

	@Column
	public Long VAT_INCLUDED_FLAG_4;

	@Column
	public Long TAX_INCLUDED_FLAG_4;

	@Column
	public String VAT_PAYEE_FLAG_4;

	@Column
	public String TAX_PAYEE_FLAG_4;

	@Column
	public Long VAT_INCLUDED_FLAG_5;

	@Column
	public Long TAX_INCLUDED_FLAG_5;

	@Column
	public String VAT_PAYEE_FLAG_5;

	@Column
	public String TAX_PAYEE_FLAG_5;

	@Column
	public Long AMENDMENT_NO;

	@Column
	public Long AMENDMENT_BY;

	@Column
	public Date AMENDMENT_DATE;

	@Column
	public Long ADVANCE_PCT_1;

	@Column
	public Long ADVANCE_PCT_2;

	@Column
	public Long ADVANCE_PCT_3;

	@Column
	public Long ADVANCE_PCT_4;

	@Column
	public Long ADVANCE_PCT_5;
	
	@Column
	public String PREQDTL_NOS;

	@Transient
	public List<InCsdtl> IN_CSDTL;
	
	@Transient
	public List<InCsSupplier> IN_CS_SUPPLIER;

}
