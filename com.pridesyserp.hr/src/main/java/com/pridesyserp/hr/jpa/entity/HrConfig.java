package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Blob;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import org.springframework.data.annotation.Transient;

@Entity
@Table(name = "HR_CONFIG")
public class HrConfig extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long HR_CONFIG_NO;

    @Column
    public Long OG_NO;

    @Column
    public Long TR_DR;

    @Column
    public Long DR_TR;

    @Column
    public Long SALARY_HOUR;

    @Column
    public String SAL_REPORT_TITLE;

    @Column
    public Double BASIC;

    @Column
    public Double HOUSE_RENT;

    @Column
    public Double MED_ALLOW;

    @Column
    public Double OT_RATE;

    @Column
    public Double ROUND_AMT;

    @Column
    public Double CONV;

    @Column
    public String SS_USER_DISPLAY_FMT;

    @Column
    public Long HR_NOF_WEEKEND;

    @Column
    public Long HR_WEEKEND1;

    @Column
    public Long HR_WEEKEND2;

    @Column
    public Long HR_WEEK_START_DAY;

    @Column
    public Long HR_SYS_GEN_EMP_ID;

    @Column
    public String HR_SYS_GEN_EMP_ID_PFIX;

    @Column
    public Double HR_OFFICE_HOUR;

    @Column
    public Double HR_LEAVE_HOUR;

    @Column
    public Long HR_SYS_GEN_EMP_ID_BU_PFIX;

    @Column
    public String HR_EMP_ID_NAME_STYLE;

    @Column
    public Long HR_EMP_ID_SUFFIX_LEN;

    @Column
    public String EMP_PHOTO_READ_BY;

    @Column
    public String SS_PATH_EMP_IMG;

    @Column
    public String SS_EMP_IMG_TYPE;

    @Column
    public String SS_CANDIDATE_IMG_FILE_PATH;

    @Column
    public Long SS_CANDIDATE_IMG_MAX_SIZE_KB;

    @Column
    public Long SS_CANDIDATE_IMG_EXT;

    @Column
    public Double LEAVE_ROUND;

    @Column
    public String ID_CARD_IMAGE_PATH;

    @Column
    public String ID_CARD_IMAGE_PATH_BACK;

    @Column
    public Long BU_DISPLAY;

    @Column
    public Double SERVICE_END_AGE;

    @Column
    public Double MAX_SERVICE_YEAR;
    
    @Column
    public Long ATTND_CARD_ENTER_DELAY;

    @Column
    public Long DEFAULT_SALARY_SHEET;

    @Column
    public Long EXCLUDE_ATTENDANCE_IN_PROCESS;

    @Column
    public String SALARY_ELEMENT_SHOW_BY;

    @Column
    public String SALARY_JOBTITLE_SHOW_BY;

    @Column
    public String BU_TITLE_BY;
   
    @Column
    public Long EMP_ID_IS_CHAR_CHECK;

    @Column
    public Long PROCESSING_DAY_START;

    @Column
    public Long PROCESSING_DAY_END;
   
    @Column
    public Long IS_FROM_PREVIOUS_MON;
   
    @Column
    public Long USE_ATTENDANCE_PROCESS;

    @Column
    public Long GEN_IN_TIME_FLAG;
    
    @Column
    public Long PRVS_INCRMNT_ELEMENT1;

    @Column
    public Long PRVS_INCRMNT_ELEMENT2;
    @Column
    public String CARD_NO_GEN_TYPE;

    @Column
    public Long OT_RATE_PER_HR_ROUND;
    
    @Column
    public Long SAL_DIV_FAC_PROCESS_START_DATE;
    
    @Column
    public Long NO_OF_DAY_LESS_PROCESS_FOR_OT;

    @Column
    public Long AUTO_ID_YEAR_COUNT_FLAG;

    @Column
    public Long OT_FOR_ONLY_EMP_PAYROLL_FLG;

    @Column
    public Double FOOD_ALLOW;

    @Column
    public Double OTHER_ALLOW;
    
    @Column
    public Blob NO_IMAGE;
    
    @Column
    public Blob ERROR_IMAGE;

    @Column
    public String BASIC_SALARY_FORMAT;

    @Column
    public Long PROVISION_VTYPE_NO;

    @Column
    public Long PAYMENT_VTYPE_NO;

    @Column
    public Double PIECE_RATE_SALARY;

    @Column
    public Long LEAVE_APPLICATION_TO_FLG;

    @Column
    public Long COMPANY_WISE_EMP_ID_SEQ;

    @Column
    public Long COMPANY_WISE_ID_LENGTH;
    
    @Column
    public Long JOB_LOCATION_FLG;

    @Column
    public Long MOVEMENT_AS_OUT_TIME;
    
    @Column
    public Long PRESENT_AT_FUTURE_DATE;

    //  no needd
    @Column
    public Long GROUP_FLAG;
    
    @Column
    public Long CALC_COUNT_HR_AS_OT_SKIP;
    
    @Column
    public Long REPORT_DESC_DISPLAY_FLAG;
    
    @Column
    public Long HIDE_PAYROLL_IN_EMP_FORM;

    @Column
    public Long HIDE_TRANSFER_IN_EMP_FORM;

    @Column
    public Long HIDE_INCREMENT_IN_EMP_FORM;

    @Column
    public Long HIDE_SALARY_IN_EMP_FORM;

    //--no need end
    @Column
    public Double ATTN_BONUS;

    @Column
    public Long DISPLAY_SALARY_PERIOD;

    @Column
    public Long EMP_IMG_SIZE_KB;

    @Column
    public Long EMP_SIGN_SIZE_KB;

    @Column
    public Long ALLOW_LEAVE_BE4_AFTER_HOLIDAY;

    @Column
    public Long CAL_BASIC_FROM_GROSS;

    @Column
    public Long DEFAULT_ATTN_SCHEDULE_POL;
   
    @Column
    public Long AUDIT_OUT_TIME_HR;

    @Column
    public Long MINIMUM_AGE;
    
    @Column
    public Long EARLY_APPROV_IN_POINT_CAL;

    @Column
    public Long LATE_APPROV_IN_POINT_CAL;
    
    @Column
    public Long PERSONNEL_INFO_CHANGE_FLAG;
 
    @Column
    public Long COMPANY_SCALE_TYPE;
    
    @Column
    public Long OTP_VALID_TIME;   
    
    @Column
    public String SS_APP_IMG_FILE_PATH;
    
    @Column
    public Long SERVICE_AGE_CAL_DAY;     
//    @Transient
//    public String EMP_ID_PFIX;
//    @Transient
//    public String SYS_GEN_EMP_ID;
//    @Transient
//    public String PATH_EMP_IMG;
}
