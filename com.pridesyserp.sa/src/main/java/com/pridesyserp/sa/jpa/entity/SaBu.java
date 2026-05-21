/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import org.springframework.transaction.annotation.Transactional;

@Entity
@Table(name = "HR_BU")
public class SaBu extends Model {

	@Id
	@Column(updatable = false)
	public Long BU_NO;

	@Column
	public Long BU_NO_PARENT;

	@Column
	public String BU_NAME;

	@Column
	public String DESCR;

	@Column
	public String BU_ALIAS;

	@Column
	public String LOC;

	@Column
	public Long BU_TYPE_NO;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public Long LOOKUPDTL_NO;

	@Column
	public Date BU_OPENING_DATE;

	@Column
	public String BU_ADDRESS;

	@Column
	public String BU_PHONE;

	@Column
	public String BU_CATEGORY;

	@Column
	public Long CONTRACT_BY;

	@Column
	public Long OPERATION_BY;

	@Column
	public String BU_LOCATION_TYPE;

	@Column
	public String BU_GRADE;

	@Column
	public Long REPORT_SL_NO;

	@Column
	public String BU_CATEGORY_FLAG;

	@Column
	public Long BA_NO;

	@Column
	public String BU_NO_TREE;

	@Column
	public String BU_NAME_TREE;

	@Column
	public Long IS_LEAF;

	@Column
	public String BU_NAME_LEVEL;

	@Column
	public String BU_CODE;

	@Column
	public Long ROOT_BU_NO;

	@Column
	public Long REF_COMPANY_NO;

	@Column
	public Long TREE_LEVEL;

	@Column
	public String BU_ADDRESS_2;

	@Column
	public String FAX;

	@Column
	public String E_MAIL;

	@Column
	public String WEB;

	@Column
	public Long CASH_ACC_NO;

	@Column
	public Long CHEQUE_ACC_NO;

	@Column
	public Long LC_ACC_NO;

	@Column
	public String NLS_BU_NAME;

	@Column
	public String CREDIT_FLAG;

	@Column
	public Long BU_ACTIVITY_TYPE_NO;

	@Column
	public Long DEFALT_FLAG;

	@Column
	public Long PRODUCTION_ACTIVITY_NO;

	@Column
	public Long DISPLAY_ATTN_IN_HOLIDAY;

	@Column
	public Long SHOW_LINE_IN_SALARY;

	@Column
	public Long EXCLUDE_ABSENT_INACTIVE;

	@Column
	public Long JOB_LOC_NO;

	@Column
	public Long OLD_BU_NO;

	@Column
	public Long OLD_DIV_ID;

	@Column
	public String NLS_BU_NAME_UNI;

	@Column
	public String BU_NAME_TEMP;

	@Column
	public String DEPT_ACC_NO;

	@Column
	public String DEPT_BANK_NAME;

	@Transient
	public String PARENT_BU_NAME;

	@Transient
	public String LEVEL_NAME;

	@Transient
	public String LOCATION_NAME;

	@Transient
	public String DISTRICT_NAME;

	@Transient
	public String FINANCIAL_BUSINESS_AREA;

	@Transient
	public List<SaBuDtl> SaBuDtl;

	@Transient
	public List<SaHrBuchecklist> HR_BUCHECKLIST;
}
