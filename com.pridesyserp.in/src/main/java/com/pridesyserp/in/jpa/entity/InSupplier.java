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
@Table(name = "IN_SUPPLIER")
public class InSupplier extends Model {

	@Id
	@Column(updatable = false)
	public Long SUPPLIER_NO;

	@Column
	public Long SPECIAL_SUPPLIER_FLAG;

	@Column
	public Long IMP_LC_ASSET_ACC_NO;

	@Column
	public Long IMP_LC_OFFSET_ACC_NO;

	@Column
	public Long CONTRACTOR_ID;

	@Column
	public String SUPPLIER_ID;

	@Column
	public String SUPPLIER;

	@Column
	public String COMPANY_NAME;

	@Column
	public String DESCR;

	@Column
	public String ADDR1;

	@Column
	public String ADDR2;

	@Column
	public String MOBILE;

	@Column
	public String PHONE1;

	@Column
	public String PHONE2;

	@Column
	public String FAX;

	@Column
	public String E_MAIL;

	@Column
	public String WEB;

	@Column
	public String CONTACT_PERSON;

	@Column
	public String CP_JOBTITLE;

	@Column
	public String CP_PHONE;

	@Column
	public String REMARKS;

	@Column
	public Long FOREIGN_FLAG;

	@Column
	public Long MANUFECTURER_FLAG;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public Long ACC_NO;

	@Column
	public Long S_TYPE_NO;

	@Column
	public Double OP_BAL;

	@Column
	public Date OP_DATE;

	@Column
	public Long VAT_ACC_NO;

	@Column
	public Long DISCOUNT_ACC_NO;

	@Column
	public Long LBL_OFFSET_ACC_NO;

	@Column
	public Long PAYOFFSET_ACC_NO;

	@Column
	public Long ROUND_DIFF_ACC_NO;

	@Column
	public Long LBL_ACC_NO;

	@Column
	public Long PAYMENT_ACC_NO;

	@Column
	public Long COUNTRY_NO;

	@Column
	public Long REF_COMPANY_NO;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public String OLD_SUPPLIER_NO;

	@Column
	public Long INSURANCE_FLAG;

	@Column
	public Long PORT_ID;

	@Column
	public String ITEM;

	@Column
	public Double GRADE;

	@Column
	public Long LEADING_DAY;

	@Column
	public Long ORIGIN_ID;

	@Column
	public Long AIT_ACC_NO;

	@Column
	public Long DIRECT_INVOICE;

	@Column
	public Long GROUP_SUPPLIER_NO;

	@Column
	public String SHOW_GROUP_NAME;

	@Column
	public String SUPPLIER_ALIAS;

	@Column
	public Long SISTER_CONCERN_FLAG;

	@Column
	public String NLS_SUPPLIER;

	@Column
	public String SUPPLIER_NID;

	@Column
	public String NLS_ADDR1;

	@Column
	public String NLS_COMPANY_NAME;

	@Column
	public Long EPZ_FLAG;

	@Column
	public String SUPPLIER_TYPE;

	@Transient
	public String TYPE_NAME;

	@Transient
	public String CUSTOMER_NAME;

	@Transient
	public String SUPP_AS_CUST;

	@Transient
	public String ACC_NAME;

	@Transient
	public List<InSuppOpenBal> DTL_LIST;

	@Transient
	public Long ORIG_SQL_STATE;

	@Transient
	public Date RETURN_DATE;

	@Transient
	public String AIT_ACC_NAME;

	@Transient
	public String VAT_ACC_NAME;
	@Transient
	public String LBL_OFFSET_ACC_NAME;

	@Transient
	public String LBL_CLEARING_ACC_NO;
	@Transient
	public String PAYOFFSET_ACC_NAME;

	@Transient
	public Long PAYMENT_CLEARING_ACC_NO;

	@Transient
	public String ROUND_DIFF_ACC_NAME;

	@Transient
	public String DISCOUNT_ACC_NAME;

	@Transient
	public String LBL_ACC_NAME;

	@Transient
	public String PAYMENT_ACC_NAME;

	@Transient
	public Long V_ALT;

	@Transient
	public String GROUP_SUPPLIER_NAME;

}
