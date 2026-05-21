package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Clob;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_EMP")
public class HrEmp extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long EMP_NO;

	@Column
	public String EMP_ID;

	@Column
	public String USER_NAME;

	@Column
	public String PWD;

	@Column
	public Long BU_NO;

	@Column
	public Long JOBTITLE_NO;

	@Column
	public String SALUTATION;

	@Column
	public String FNAME;

	@Column
	public String LNAME;

	@Column
	public String GENDER;

	@Column
	public String EMAIL_PERSONAL;

	@Column
	public String EMAIL_OFFICIAL;

	@Column
	public String PHONE_HOME;

	@Column
	public String PHONE_MOBILE;

	@Column
	public String PHONE_OFFICE;

	@Column
	public String PREFERRED_PHONE;

	@Column
	public String PE_ADDR1;

	@Column
	public String PE_ADDR2;

	@Column
	public Long PE_ADDR_DIST;

	@Column
	public Date DOB;

	@Column
	public Long BLOOD_GRP;

	@Column
	public Long RELIGION;

	@Column
	public Long REPORTING_TO;

	@Column
	public Date SA_PWD_MODIFIEDON;

	@Column
	public Date SA_LAST_LOGIN;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public String SA_PRIV_TYPE;

	@Column
	public Long SA_ROLE_NO;

	@Column
	public String SS_OS_IP;

	@Column
	public Long ATTN_SCHEDULE_POL;

	@Column
	public Long INSEC_BEFOREGRACE;

	@Column
	public Long INSEC_AFTERGRACE;

	@Column
	public Date JOBTITLE_DATE;

	@Column
	public Long CURRENT_BASIC;

	@Column
	public Long SCALE_NO;

	@Column
	public Date JOIN_DATE;

	@Column
	public Long PABX_EXT;

	@Column
	public String PASSPORT_NO;

	@Column
	public String DRIVINGLC_NO;

	@Column
	public Long PE_ADDR_COUNTRY;

	@Column
	public String TIN_NO;

	@Column
	public String SS_NO;

	@Column
	public String FAX_NO;

	@Column
	public Long DEFAULT_SHIFT_NO;

	@Column
	public Long DEFAULT_JOBLOC_NO;

	@Column
	public Long DEFAULT_JOBGROUP_NO;

	@Column
	public String ATTACH_FILE_NAME;

	@Column
	public String FILE_EXT;

	@Column
	public Long FILE_SIZE;

	@Column
	public Long ATTACH_FILE_NO;

	@Column
	public Date LAST_UPDATED;

	@Column
	public Long EMP_TYPE;

	@Column
	public Date NEXT_INCR_DATE;

	@Column
	public String FATHER_NAME;

	@Column
	public String MOTHER_NAME;

	@Column
	public String HUSBAND_NAME;

	@Column
	public String PR_ADDR1;

	@Column
	public String PR_ADDR2;

	@Column
	public Long PR_ADDR_DIST;

	@Column
	public Long PR_ADDR_COUNTRY;

	@Column
	public String PREFERED_ADDR;

	@Column
	public String NATIONALITY;

	@Column
	public String EXTRA_CUR_ACT;

	@Column
	public String M_STATUS;

	@Column
	public String PRO_MEMBERSHIP;

	@Column
	public String INTEREST;

	@Column
	public String PR_ADDR_POST;

	@Column
	public String PE_ADDR_POST;

	@Column
	public String PLACE_OF_BIRTH;

	@Column
	public String SALARY_TYPE;

	@Column
	public String CARD_NO;

	@Column
	public Long SALARY_REPORT_SL_NO;

	@Column
	public String SALARY_BANK_ACC_NO;

	@Column
	public Date ATTN_SCH_POL_DATE;

	@Column
	public Long CAT_NO;

	@Column
	public Long SERVICE_DURATION;

	@Column
	public String SERVICE_DURATION_TYPE;

	@Column
	public Long MERIT_POSITION;

	@Column
	public Date CONTRACT_DATE;

	@Column
	public Date CONTRACT_EXPIRE_DATE;

	@Column
	public Long CHILDREN_NUMBER;

	@Column
	public Date SERVICE_END_DATE;

	@Column
	public Long GRP_INS_NOM;

	@Column
	public Date NEXT_TRANSFER_DATE;

	@Column
	public Long PROBABLE_TRANSFER_DURATION;

	@Column
	public String TYPE_OF_AGE_PROVE;

	@Column
	public String PR_ADDR3;

	@Column
	public String PR_CARE_OF_ADDR;

	@Column
	public String PE_ADDR3;

	@Column
	public String PE_CARE_OF_ADDR;

	@Column
	public String EMPLOYEE_GRADE;

	@Column
	public String NLS_FNAME;

	@Column
	public String NLS_LNAME;

	@Column
	public String CONTRACT_PERSON_NAME;

	@Column
	public String CONTRACT_RELATION;

	@Column
	public String CONTRACT_PHONE;

	@Column
	public String CONTRACT_MOBILE;

	@Column
	public String CONTRACT_EMAIL;

	@Column
	public Long HR_TYPE;

	@Column
	public Long JOB_TYPE;

	@Column
	public Long HOLD_SALARY;

	@Column
	public String FILE_NO;

	@Column
	public Long STEP_NO;

	@Column
	public Long CUR_NO;

	@Column
	public String PF_NO;

	@Column
	public Long APP_NO;

	@Column
	public Long PROV_MONTH;

	@Column
	public Date JOB_CONFIRM_DATE;

	@Column
	public Long AUTO_REFRESH_PENDING_JOB;

	@Column
	public Long APPLICATION_USER_ACTIVE_STATUS;

	@Column
	public Date LAST_TRANSFER_DATE;

	@Column
	public Date LAST_INCREMENT_DATE;

	@Column
	public Date PF_CONFIRM_DATE;

	@Column
	public Long PF_APPROVE;

	@Column
	public Long PF_MEMBER_FLG;

	@Column
	public Date WF_CONFIRM_DATE;

	@Column
	public Long WF_APPROVE;

	@Column
	public Long WF_MEMBER_FLG;

	@Column
	public String WF_NO;

	@Column
	public Date LAST_PROMOTION_DATE;

	@Column
	public Long SERVICE_EXTENTION_MONTH;

	@Column
	public Long SALARY_BANK_NO;

	@Column
	public Long LINE_NO;

	@Column
	public Long OLD_EMP_NO;

	@Column
	public String NEW_LAST_NAME;

	@Column
	public String NLS_ADDRESS1;

	@Column
	public String NLS_ADDRESS2;

	@Column
	public Long SCH_OFF_DAY_NO;

	@Column
	public Long PRIMARY_COMPANY_NO;

	@Column
	public String NLS_FATHER_NAME;

	@Column
	public String NLS_MOTHER_NAME;

	@Column
	public String NLS_HUSBAND_NAME;

	@Column
	public String PR_NLS_ADDRESS1;

	@Column
	public String PR_NLS_ADDRESS2;

	@Column
	public Long SAL_FROM_ACCOUNT_NO;

	@Column
	public Long PIECE_RATE_EMP;

	@Column
	public Long DEFAULT_PRODUCT_TYPE;

	@Column
	public Long DEFAULT_OPERATION_NO;

	@Column
	public Long REQDETL_NO;

	@Column
	public Long NATURE_OF_WORK;

	@Column
	public Long BP_SYSTOLIC;

	@Column
	public Long BP_DIASTOLIC;

	@Column
	public Long HEIGHT_FEET;

	@Column
	public Long HEIGHT_INCHES;

	@Column
	public Long WEIGHT_KG;

	@Column
	public Long CHILD_BOY;

	@Column
	public Long CHILD_GIRL;

	@Column
	public Long FAMILY_MEMBERS;

	@Column
	public Long FAMILY_EARNING_MEMBER;

	@Column
	public String IDENTIFICATION_MARK;

	@Column
	public Long RELATIVE_IN_COMPANY;

	@Column
	public String RELATIVE_RELATION;

	@Column
	public Long INTRODUCER_IN_COMAPANY;

	@Column
	public String REF1_NAME;

	@Column
	public String REF1_DESIG;

	@Column
	public String REF1_DEPT;

	@Column
	public String REF1_ORG;

	@Column
	public String REF1_REL;

	@Column
	public String REF1_MOBILE;

	@Column
	public String REF2_NAME;

	@Column
	public String REF2_DESIG;

	@Column
	public String REF2_DEPT;

	@Column
	public String REF2_ORG;

	@Column
	public String REF2_REL;

	@Column
	public String REF2_MOBILE;

	@Column
	public String SUR_NAME;

	@Column
	public String NLS_SHORT_NAME;

	@Column
	public String NOTE;

	@Column
	public Long PE_UNION_NO;

	@Column
	public Long PE_POST_OFFICE_NO;

	@Column
	public Long PE_THANA_NO;

	@Column
	public Long PE_DIVISION_NO;

	@Column
	public Long PR_UNION_NO;

	@Column
	public Long PR_POST_OFFICE_NO;

	@Column
	public Long PR_THANA_NO;

	@Column
	public Long PR_DIVISION_NO;

	@Column
	public Date NID_ISSUING_DATE;

	@Column
	public String NID_ISSUING_PLACE;

	@Column
	public String INSURANCE_NO;

	@Column
	public String NLS_SUR_NAME;

	@Column
	public Long PE_VILLAGE_NO;

	@Column
	public Long PR_VILLAGE_NO;

	@Column
	public String PE_VILLAGE_NAME;

	@Column
	public String PE_VILLAGE_NAME_NLS;

	@Column
	public String PR_VILLAGE_NAME;

	@Column
	public String PR_VILLAGE_NAME_NLS;

	@Column
	public String PE_UNION_NAME;

	@Column
	public String PE_UNION_NAME_NLS;

	@Column
	public String PR_UNION_NAME;

	@Column
	public String PR_UNION_NAME_NLS;

	@Column
	public String NLS_ADDRESS3;

	@Column
	public String NLS_ADDRESS4;

	@Column
	public String PR_NLS_ADDRESS3;

	@Column
	public String PR_NLS_ADDRESS4;

	@Column
	public Long POLEMPMASTER_NO;

	@Column
	public String ROUTING_NO;

	@Column
	public String SALARY_BANK_CODE;

	@Column
	public Long EMP_BANK_NO;

	@Column
	public String WASA_ID;

	@Column
	public Long COMPLIANCE_SAL_FLAG;

	@Column
	public Long ACTUAL_SAL_FLAG;

	@Column
	public Long REPLACE_EMP_NO;

	@Column
	public Date PF_EFFECTIVE_DATE;

	@Column
	public Long TRAN_CHK;

	@Column
	public Long REPLACE_EMP_FLG;

	@Column
	public Long EMP_ADDITIONAL_TITLE_NO;

	@Column
	public Long SEC_SALARY_BANK_NO;

	@Column
	public String SEC_SALARY_BANK_ACC_NO;

	@Column
	public Long EXP_COMPANY_NO;

	@Column
	public String NLS_SHORT_NAME_UNI;

	@Column
	public String REF1_DESIG_NLS;

	@Column
	public String REF1_DEPT_NLS;

	@Column
	public String REF1_ORG_NLS;

	@Column
	public String REF1_REL_NLS;

	@Column
	public String REF2_NAME_NLS;

	@Column
	public String REF2_DESIG_NLS;

	@Column
	public String REF2_DEPT_NLS;

	@Column
	public String REF2_ORG_NLS;

	@Column
	public String REF2_REL_NLS;

	@Column
	public String TEST_PE_ADDR1;

	@Column
	public String NOMINEE_RELATION;

	@Column
	public String NOMINEE_ADD;

	@Column
	public String NOMINEE_NAME;

	@Column
	public Long ALTERNATE_TAXSAL;

	@Column
	public Long QUOTA_NO;

	@Column
	public String SERVICE_PASSWORD;

	@Column
	public String PENSION_DATA_DESC;

	@Column
	public String NLS_ADDRESS3_UNI;

	@Column
	public String NLS_ADDRESS4_UNI;

	@Column
	public String PR_NLS_ADDRESS3_UNI;

	@Column
	public String PR_NLS_ADDRESS4_UNI;

	@Column
	public String NLS_FNAME_UNI;

	@Column
	public String NLS_LNAME_UNI;

	@Column
	public String NLS_ADDRESS1_UNI;

	@Column
	public String NLS_ADDRESS2_UNI;

	@Column
	public String NLS_FATHER_NAME_UNI;

	@Column
	public String NLS_MOTHER_NAME_UNI;

	@Column
	public String NLS_SUR_NAME_UNI;

	@Column
	public String NLS_HUSBAND_NAME_UNI;

	@Column
	public String PR_NLS_ADDRESS2_UNI;

	@Column
	public String PR_NLS_ADDRESS1_UNI;

	@Column
	public String NLS_EMP_NAME_UNI;

	@Column
	public String REF1_NAME_NLS;

	@Column
	public String NLS_IDENTIFICATION_MARK;

	@Transient
	public Long SAL_REPORT_SL_NO;

	@Transient
	public String NLS_UNION_NAME;

	@Transient
	public String NLS_NAME;

	@Transient
	public String COUNTRY_PERMANENT;

	@Transient
	public String DIVISION_PERMANENT;

	@Transient
	public String THANA_PERMANENT;

	@Transient
	public String POST_OFFICE_PERMANENT;

	@Transient
	public String UNION_PERMANENT;

	@Transient
	public String VILLAGE_PERMANENT;

	@Transient
	public String DISTRICT_PERMANENT;

	@Transient
	public String DISTRICT_PRESENT;

	@Transient
	public String COUNTRY_PRESENT;

	@Transient
	public String DIVISION_PRESENT;

	@Transient
	public String THANA_PRESENT;

	@Transient
	public String POST_OFFICE_PRESENT;

	@Transient
	public String UNION_PRESENT;

	@Transient
	public String VILLAGE_PRESENT;

	@Transient
	public String BRANCH_NAME;

	@Transient
	public String ORGIN_EMP_ID;

	@Transient
	public String NLS_THANA_NAME;

	@Transient
	public String NLS_VILLAGE_NAME;

	@Transient
	public String NLS_POST_OFFICE_NAME;

	@Transient
	public String OPERATION_NAME;

	@Transient
	public String BANKDTL;

	@Transient
	public String SERVICE_REMAIN;

	@Transient
	public Long MAX_LIMIT;

	@Transient
	public Date LAST_INCR_DATE;

	@Transient
	public Double LAST_INCR_AMT;

	@Transient
	public Long JOB_TYPE_NO;

	@Transient
	public Long INTERVAL_MONTH;

	@Transient
	public Double INC_RATE;

	@Transient
	public Double INC_AMT;

	@Transient
	public Date INCREMENT_DATE;

	@Transient
	public Long GRADE_NO;

	@Transient
	public String EMP_TYPE_NAME;

	@Transient
	public Long CNT_INCR;

	@Transient
	public Long BU_NO_ALL;

	@Transient
	public Long OPERATOR_NAME;

	@Transient
	public Long MOBILE_NO;

	@Transient
	public String REMARKS;

	@Transient
	public Long OPERATOR_NO;

	@Transient
	public Long HR_TYPE_NO;

	@Transient
	public String SHIFT_NAME;

	@Transient
	public Long MOBILE_ALLOW_ID;

	@Transient
	public Double AMOUNT;

	@Transient
	public Long MOBILE_ALLOW_NO;

	@Transient
	public String JOBTITLE;

	@Transient
	public String BU_NAME;

	@Transient
	public String COMPANY_NAME;

	@Transient
	public String JOBTITLE1;

	@Transient
	public String BU_NAME1;

	@Transient
	public String COMPANY_NAME1;

	@Transient
	public String EMP_NAME;

	@Transient
	public String EMP_NAME_ID1;

	@Transient
	public String EMP_NAME_ID2;

	@Transient
	public String EMP_NAME_ID;

	@Transient
	public Long COMPANY_NO;

	@Transient
	public Long BLOOD_GRP_NO;

	@Transient
	public Long RELIGION_NO;

	@Transient
	public String MARITAL_STARUS;

	@Transient
	public String LINE_NAME;

	@Transient
	public String BU_NAME_PARENT;

	@Transient
	public String GRADE;

	@Transient
	public String RELATIVE_NAME;

	@Transient
	public String RELATIVE_JOBTITLE;

	@Transient
	public String RELATIVE_BU;

	@Transient
	public String RELATIVE_COMPANY;

	@Transient
	public String INTRO_NAME;

	@Transient
	public String INTRO_JOBTITLE;

	@Transient
	public String NTRO_BU;

	@Transient
	public String INTRO_COMPANY;

	@Transient
	public String NLS_DIVISION_PRESENT;

	@Transient
	public String NLS_UNION_PRESENT;

	@Transient
	public String NLS_POST_OFFICE_PRESENT;

	@Transient
	public String NLS_DISTRICT_PRESENT;

	@Transient
	public String NLS_DIVISION_PERMANENT;

	@Transient
	public String NLS_THANA_PRESENT;

	@Transient
	public String NLS_THANA_PERMANENT;

	@Transient
	public String NLS_VILLAGE_PERMANENT;

	@Transient
	public String NLS_DISTRICE_PERMANENT;

	@Transient
	public String NLS_UNION_PERMANENT;

	@Transient
	public String NLS_POST_OFFICE_PERMANENT;

	@Transient
	public String NLS_VILLAGE_PRESENT;

	@Transient
	public Long REPORTING_NO;

	@Transient
	public String EMP_LIST;

	@Transient
	public Long OUT_STATUS;

	@Transient
	public String OUT_MSG;

	@Transient
	public Clob OUT_REF;

	@Transient
	public String AGE;

	@Transient
	public String DEFAULT_PRODUCT_TYPE_NAME;

	@Transient
	public String POLEMPMASTER_NAME;

	@Transient
	public String CARD_GENERATE_TYPE;

	@Transient
	public String OUT_CARD_NO;

	@Transient
	public String SYS_GEN_EMP_ID;

	@Transient
	public String REPORTING_TO_NAME;

	@Transient
	public String ISSUED_BY_NAME;

	@Transient
	public String SEC_SALARY_BANK_NAME;

	@Transient
	public String STEP_NAME;

	@Transient
	public String CLASS_NAME;

	@Transient
	public Date SALARY_START_DATE;
	
	@Transient
	public String SKILL_GRADE;

}
