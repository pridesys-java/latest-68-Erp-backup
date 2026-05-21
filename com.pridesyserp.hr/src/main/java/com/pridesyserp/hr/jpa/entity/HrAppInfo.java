package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Asif Ahmed on 09-Oct-22
 */
@Entity
@Table(name = "HR_APPINFO")
public class HrAppInfo extends Model {

    @Id
    @Column(updatable = false)
    public Long APP_NO;

//    @Column
//    public Long NOTICEDTL_NO;
//
//    @Column
//    public Date APP_DATE;
//
//    @Column
//    public Long CV_ATTCH_FILE_NO;
//
//    @Column
//    public String CV_ATTCH_FILE_NAME;
//
//    @Column
//    public Long FILE_SIZE;
//
//    @Column
//    public String FILE_EXT;
//
//    @Column
//    public String TRACK_NO;
//
//    @Column
//    public Long SHORT_LISTED;
//
//    @Column
//    public String SALUTATION;
//
//    @Column
//    public String FNAME;
//
//    @Column
//    public String LNAME;
//
//    @Column
//    public String FATHER_NAME;
//
//    @Column
//    public String MOTHER_NAME;
//
//    @Column
//    public String HUSBAND_NAME;
//
//    @Column
//    public String PR_ADDR1;
//
//    @Column
//    public String PR_ADDR2;
//
//    @Column
//    public Long PR_ADDR_DIST;
//
//    @Column
//    public Long PR_ADDR_COUNTRY;
//
//    @Column
//    public String PREFERED_ADDR;
//
//    @Column
//    public String NATIONALITY;
//
//    @Column
//    public String EMAIL_PERSONAL;
//
//    @Column
//    public String EMAIL_OFFICIAL;
//
//    @Column
//    public String PHONE_HOME;
//
//    @Column
//    public String PHONE_OFFICE;
//
//    @Column
//    public String PHONE_MOBILE;
//
//    @Column
//    public String PREFERED_PHONE;
//
//    @Column
//    public String EXTRA_CUR_ATC;
//
//    @Column
//    public String FAX_NO;
//
//    @Column
//    public String M_STATUS;
//
//    @Column
//    public String RELIGION;
//
//    @Column
//    public String PRO_MEMBERSHIP;
//
//    @Column
//    public String PREFERED_LVL;
//
//    @Column
//    public String CAREER_OBJECTIVE;
//
//    @Column
//    public String AVAILABLE_FOR;
//
//    @Column
//    public Long PRESENT_SALARY;
//
//    @Column
//    public Long EXPECTED_SALARY;
//
//    @Column
//    public Date JOIN_TIME;
//
//    @Column
//    public String APP_BEFORE;
//
//    @Column
//    public String APP_REASON;
//
//    @Column
//    public String INTEREST;
//
//    @Column
//    public String PE_ADDR1;
//
//    @Column
//    public String PE_ADDR2;
//
//    @Column
//    public Long PE_ADDR_DIST;
//
//    @Column
//    public Long PE_ADDR_COUNTRY;
//
//    @Column
//    public String GENDER;
//
//    @Column
//    public Date DOB;
//
//    @Column
//    public String PR_ADDR_POST;
//
//    @Column
//    public String PE_ADDR_POST;
//
//    @Column
//    public Long SELECTED;
//
//    @Column
//    public Long APPOINTMENT_LETTER_NO;
//
//    @Column
//    public String FATHERS_OCCUPATION;
//
//    @Column
//    public String MOTHERS_OCCUPATION;
//
//    @Column
//    public String HUSBAND_OCCUPATON;
//
//    @Column
//    public String PASSPORT_NO;
//
//    @Column
//    public String DRIVINGLC_NO;
//
//    @Column
//    public String TIN_NO;
//
//    @Column
//    public String SS_NO;
//
//    @Column
//    public String IMG_NO;
//
//    @Column
//    public String IMG_EXT;
//
//    @Column
//    public Long YEAR_OF_EXP;
//
//    @Column
//    public String PAYORDER_NO;
//
//    @Column
//    public String SERIAL_NO;
//
//    @Column
//    public Date PAYORDER_DATE;
//
//    @Column
//    public Long BANK_NO;
//
//    @Column
//    public String ROLL_NO;
//
//    @Column
//    public Long SL_NO;
//
//    @Column
//    public String MIMETYPE;
//
////    @Column
////    public String APP_IMAGE;
//
//    @Column
//    public String FILENAME;
//
//    @Column
//    public Long IMAGE_LAST_UPDATE;
//
//    @Column
//    public Date APPX_JOIN_DATE;
    @Column
    public Date APP_JOIN_DATE;
//
//    @Column
//    public Long JOIN_CONFIRM;
//
//    @Column
//    public Date SA_PWD_MODIFIEDON;
//
//    @Column
//    public Date SA_LAST_LOGIN;
//
//    @Column
//    public String SA_PRIV_TYPE;
//
//    @Column
//    public String SS_OS_IP;
//
//    @Column
//    public Long PABX_EXT;
//
//    @Column
//    public Long QUOTA_NO;
//
//    @Column
//    public String SERVICE_PASSWORD;
//
//    @Column
//    public String NOMINEE_RELATION;
//
//    @Column
//    public String NOMINEE_ADD;
//
//    @Column
//    public String NOMINEE_NAME;
//
//    @Column
//    public String USER_NAME;
//
//    @Column
//    public String PWD;
//
//    @Column
//    public String PREFERRED_PHONE;
//
//    @Column
//    public String ATTACH_FILE_NAME;
//
//    @Column
//    public Long ATTACH_FILE_NO;
//
//    @Column
//    public Date LAST_UPDATED;
//
//    @Column
//    public Long APPLICANT_TYPE;
//
//    @Column
//    public Date NEXT_INCR_DATE;
//
//    @Column
//    public String EXTRA_CUR_ACT;
//
//    @Column
//    public String PLACE_OF_BIRTH;
//
//    @Column
//    public String SALARY_BANK_ACC_NO;
//
//    @Column
//    public Long MERIT_POSITION;
//
//    @Column
//    public Date CONTRACT_DATE;
//
//    @Column
//    public Date CONTRACT_EXPIRE_DATE;
//
//    @Column
//    public Long CHILDREN_NUMBER;
//
//    @Column
//    public String GRP_INS_NOM;
//
//    @Column
//    public String TYPE_OF_AGE_PROVE;
//
//    @Column
//    public String PR_ADDR3;
//
//    @Column
//    public String PR_CARE_OF_ADDR;
//
//    @Column
//    public String PE_ADDR3;
//
//    @Column
//    public String PE_CARE_OF_ADDR;
//
//    @Column
//    public String APPLICANTLOYEE_GRADE;
//
//    @Column
//    public String NLS_FNAME;
//
//    @Column
//    public String NLS_LNAME;
//
//    @Column
//    public String CONTRACT_PERSON_NAME;
//
//    @Column
//    public String CONTRACT_RELATION;
//
//    @Column
//    public String CONTRACT_PHONE;
//
//    @Column
//    public String CONTRACT_MOBILE;
//
//    @Column
//    public String CONTRACT_EMAIL;
//
//    @Column
//    public String FILE_NO;
//
//    @Column
//    public String PF_NO;
//
//    @Column
//    public Long APPLICATION_USER_ACTIVE_STATUS;
//
//    @Column
//    public String NEW_LAST_NAME;
//
//    @Column
//    public String NLS_ADDRESS1;
//
//    @Column
//    public String NLS_ADDRESS2;
//
//    @Column
//    public Long SCH_OFF_DAY_NO;
//
//    @Column
//    public String NLS_FATHER_NAME;
//
//    @Column
//    public String NLS_MOTHER_NAME;
//
//    @Column
//    public String NLS_HUSBAND_NAME;
//
//    @Column
//    public String PR_NLS_ADDRESS1;
//
//    @Column
//    public String PR_NLS_ADDRESS2;
//
//    @Column
//    public Long PIECE_RATE_APPLICANT;
//
//    @Column
//    public Long BP_SYSTOLIC;
//
//    @Column
//    public Long BP_DIASTOLIC;
//
//    @Column
//    public Long HEIGHT_FEET;
//
//    @Column
//    public Long HEIGHT_INCHES;
//
//    @Column
//    public Long WEIGHT_KG;
//
//    @Column
//    public Long CHILD_BOY;
//
//    @Column
//    public Long CHILD_GIRL;
//
//    @Column
//    public Long FAMILY_MEMBERS;
//
//    @Column
//    public Long FAMILY_EARNING_MEMBER;
//
//    @Column
//    public String IDENTIFICATION_MARK;
//
//    @Column
//    public Long RELATIVE_IN_COMPANY;
//
//    @Column
//    public String RELATIVE_RELATION;
//
//    @Column
//    public Long INTRODUCER_IN_COMAPANY;
//
//    @Column
//    public String REF1_NAME;
//
//    @Column
//    public String REF1_DESIG;
//
//    @Column
//    public String REF1_DEPT;
//
//    @Column
//    public String REF1_ORG;
//
//    @Column
//    public String REF1_REL;
//
//    @Column
//    public String REF1_MOBILE;
//
//    @Column
//    public String REF2_NAME;
//
//    @Column
//    public String REF2_DESIG;
//
//    @Column
//    public String REF2_DEPT;
//
//    @Column
//    public String REF2_ORG;
//
//    @Column
//    public String REF2_REL;
//
//    @Column
//    public String REF2_MOBILE;
//
//    @Column
//    public String SUR_NAME;
//
//    @Column
//    public String NLS_SHORT_NAME;
//
//    @Column
//    public String NOTE;
//
//    @Column
//    public Long PE_UNION_NO;
//
//    @Column
//    public Long PE_POST_OFFICE_NO;
//
//    @Column
//    public Long PE_THANA_NO;
//
//    @Column
//    public Long PE_DIVISION_NO;
//
//    @Column
//    public Long PR_UNION_NO;
//
//    @Column
//    public Long PR_POST_OFFICE_NO;
//
//    @Column
//    public Long PR_THANA_NO;
//
//    @Column
//    public Long PR_DIVISION_NO;
//
//    @Column
//    public Date NID_ISSUING_DATE;
//
//    @Column
//    public String NID_ISSUING_PLACE;
//
//    @Column
//    public String INSURANCE_NO;
//
//    @Column
//    public String NLS_SUR_NAME;
//
//    @Column
//    public Long PE_VILLAGE_NO;
//
//    @Column
//    public Long PR_VILLAGE_NO;
//
//    @Column
//    public String NLS_ADDRESS3;
//
//    @Column
//    public String NLS_ADDRESS4;
//
//    @Column
//    public String PR_NLS_ADDRESS3;
//
//    @Column
//    public String PR_NLS_ADDRESS4;
//
//    @Column
//    public String ROUTING_NO;
//
//    @Column
//    public Long ACTIVE_STAT;
//
//    @Column
//    public Long BLOOD_GRP;
//
//    @Column
//    public String APP_ID;
//
//    @Column
//    public Long APP_SL_NO;
//
//    @Column
//    public Long APP_PROF_VERIFY_FLAG;
//
//    @Column
//    public Long VERIFY_BY;
//
//    @Column
//    public Date VERIFY_DATE;
//
    @Column
    public Long REJECT_FLAG;
//
//    @Column
//    public Date REJECT_DATE;
//
//    @Column
//    public Long REJECT_BY;
//
//    @Column
//    public Long REJECT_APPINTERVIEW_NO;
//
//    @Column
//    public Long JOBNOTICEDTL_NO;
//
//    @Column
//    public Long CANDIDATE_NO;
//
//    @Column
//    public Long LEVEL_NO;
//
//    @Column
//    public Long PAYMENT_FLAG;
//
//    @Column
//    public String PAYMENT_DESCRIPTION;
//
//    @Column
//    public Long WAITING_LIST_SL_NO;
//
//    @Column
//    public Long CATEGORY_CANDIDATE_FLAG;
//
//    @Column
//    public Long AUTHORITY_FLAG;
//
//    @Column
//    public Long NO_WORK_NO_WAGES_FLAG;
//
//    @Column
//    public Long WORK_DHAKA_WASA_FLAG;
//
//    @Column
//    public String SIGNATURE_FILE_PATH;
//
//    @Column
//    public String PHOTO_FILE_PATH;
//
//    @Column
//    public String CATEGORY_CAND_FILE_PATH;
//
//    @Column
//    public String AUTHORITY_FILE_PATH;
//
//    @Column
//    public String NO_WORK_NO_WAGE_FILE_PATH;
//
//    @Column
//    public String WORK_DHAKA_FILE_PATH;
//
//    @Column
//    public String NATIONAL_ID;
//
//    @Column
//    public String PASSPORT_ID;
//
//    @Column
//    public Long ROLL_SL_NO;
//
//    @Column
//    public Long ROLL_EDUMAJOR_NO;
//
    @Column
    public Long SEND_OFFER_FLAG;

    @Column
    public Date SEND_OFFER_DATE;

    @Column
    public Long REFUSE_OFFERBY_APP_FLAG;

    @Column
    public Date REFUSE_OFFERBY_APP_DATE;

    @Column
    public String REFUSE_OFFERBY_APP_REMARKS;

//    @Column
//    public Long SEND_OFFER_BY;
//
    @Column
    public String HEADER;

    @Column
    public String BODY;

    @Column
    public String FOOTER;

    @Column
    public Long REPORTING_TO;

    @Column
    public Long REPORTING_BU_NO;

    @Column
    public Long REPORTING_JOBTITLE_NO;

    @Column
    public String REPORTING_ADDRESS;

    @Column
    public Date REPORTING_DATE;

    @Column
    public Date REPORTING_TIME;

    @Column
    public Long REFUSE_OFFERBY_EMP_NO;

    @Column
    public Long JOIN_FLAG;

    @Column
    public String REJECT_BY_REMARKS;

    @Column
    public String WORK_DHAKA_WASA_DESIG;

    @Column
    public Date WORK_DHAKA_WASA_JOIN_DATE;

    @Column
    public Date WORK_DHAKA_WASA_END_DATE;

    @Column
    public String WORK_DHAKA_WASA_INSTITUTE;

    @Column
    public String WORK_DHAKA_WASA_DIV;

    @Column
    public Long APP_PROF_VER_COMM_APP_FLAG;
}
