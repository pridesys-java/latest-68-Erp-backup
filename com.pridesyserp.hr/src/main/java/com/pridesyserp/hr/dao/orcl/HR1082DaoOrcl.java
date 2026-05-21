/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1082Dao;

import com.pridesyserp.hr.dto.HrConfigDto;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * HR_1082 Configuration
 * 
 */
@Repository
public class HR1082DaoOrcl implements HR1082Dao {

	private final NamedParameterJdbcTemplate db;
	@Autowired
	private JdbcTemplate dbTemplate;
	@Autowired
	SpRepo spRepo;

	@Autowired
	public HR1082DaoOrcl(NamedParameterJdbcTemplate _db) {
		this.db = _db;
	}

	@Override
	public HrConfigDto saveConig(HrConfigDto configDto) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();

		params.put("HR_CONFIG_NO", configDto.HR_CONFIG_NO);
		params.put("OG_NO", configDto.OG_NO);
		params.put("TR_DR", configDto.TR_DR);
		params.put("DR_TR", configDto.DR_TR);
		params.put("SALARY_HOUR", configDto.SALARY_HOUR);
		params.put("SAL_REPORT_TITLE", configDto.SAL_REPORT_TITLE);
		params.put("BASIC", configDto.BASIC);
		params.put("HOUSE_RENT", configDto.HOUSE_RENT);
		params.put("MED_ALLOW", configDto.MED_ALLOW);
		params.put("OT_RATE", configDto.OT_RATE);
		params.put("ROUND_AMT", configDto.ROUND_AMT);
		params.put("CONV", configDto.CONV);
		params.put("SS_USER_DISPLAY_FMT", configDto.SS_USER_DISPLAY_FMT);
		params.put("HR_NOF_WEEKEND", configDto.HR_NOF_WEEKEND);
		params.put("HR_WEEKEND1", configDto.HR_WEEKEND1);
		params.put("HR_WEEKEND2", configDto.HR_WEEKEND2);
		// params.put("SS_COMPANY_NO", comDto.SS_COMPANY_NO);

		params.put("HR_WEEK_START_DAY", configDto.HR_WEEK_START_DAY);
		params.put("HR_SYS_GEN_EMP_ID", configDto.HR_SYS_GEN_EMP_ID);
		params.put("HR_SYS_GEN_EMP_ID_PFIX", configDto.HR_SYS_GEN_EMP_ID_PFIX);
		params.put("HR_OFFICE_HOUR", configDto.HR_OFFICE_HOUR);
		params.put("HR_LEAVE_HOUR", configDto.HR_LEAVE_HOUR);
		params.put("HR_SYS_GEN_EMP_ID_BU_PFIX", configDto.HR_SYS_GEN_EMP_ID_BU_PFIX);
		params.put("HR_EMP_ID_NAME_STYLE", configDto.HR_EMP_ID_NAME_STYLE);
		// params.put("SS_COMPANY_NO", comDto.SS_COMPANY_NO);
		params.put("HR_EMP_ID_SUFFIX_LEN", configDto.HR_EMP_ID_SUFFIX_LEN);
		params.put("EMP_PHOTO_READ_BY", configDto.EMP_PHOTO_READ_BY);
		params.put("SS_PATH_EMP_IMG", configDto.SS_PATH_EMP_IMG);
		params.put("SS_EMP_IMG_TYPE", configDto.SS_EMP_IMG_TYPE);
		params.put("SS_CANDIDATE_IMG_FILE_PATH", configDto.SS_CANDIDATE_IMG_FILE_PATH);
		params.put("SS_CANDIDATE_IMG_MAX_SIZE_KB", configDto.SS_CANDIDATE_IMG_MAX_SIZE_KB);
		params.put("SS_CANDIDATE_IMG_EXT", configDto.SS_CANDIDATE_IMG_EXT);
		// params.put("SS_COMPANY_NO", comDto.SS_COMPANY_NO);

		params.put("LEAVE_ROUND", configDto.LEAVE_ROUND);
		params.put("ID_CARD_IMAGE_PATH", configDto.ID_CARD_IMAGE_PATH);
		params.put("ID_CARD_IMAGE_PATH_BACK", configDto.ID_CARD_IMAGE_PATH_BACK);
		params.put("BU_DISPLAY", configDto.BU_DISPLAY);
		params.put("SERVICE_END_AGE", configDto.SERVICE_END_AGE);
		params.put("MAX_SERVICE_YEAR", configDto.MAX_SERVICE_YEAR);
		params.put("SS_CREATOR", configDto.SS_CREATOR);
		// params.put("SS_COMPANY_NO", comDto.SS_COMPANY_NO);

		params.put("SS_CREATED_ON", configDto.SS_CREATED_ON);
		params.put("SS_OG_NO", configDto.SS_OG_NO);
		params.put("ATTND_CARD_ENTER_DELAY", configDto.ATTND_CARD_ENTER_DELAY);
		params.put("DEFAULT_SALARY_SHEET", configDto.DEFAULT_SALARY_SHEET);
		params.put("EXCLUDE_ATTENDANCE_IN_PROCESS", configDto.EXCLUDE_ATTENDANCE_IN_PROCESS);
		params.put("SALARY_ELEMENT_SHOW_BY", configDto.SALARY_ELEMENT_SHOW_BY);
		params.put("SALARY_JOBTITLE_SHOW_BY", configDto.SALARY_JOBTITLE_SHOW_BY);
		// params.put("SS_COMPANY_NO", comDto.SS_COMPANY_NO);
		params.put("COMPANY_NO", configDto.COMPANY_NO);
		params.put("BU_TITLE_BY", configDto.BU_TITLE_BY);
		params.put("EMP_ID_IS_CHAR_CHECK", configDto.EMP_ID_IS_CHAR_CHECK);
		params.put("PROCESSING_DAY_START", configDto.PROCESSING_DAY_START);
		params.put("PROCESSING_DAY_END", configDto.PROCESSING_DAY_END);
		params.put("IS_FROM_PREVIOUS_MON", configDto.IS_FROM_PREVIOUS_MON);
		params.put("USE_ATTENDANCE_PROCESS", configDto.USE_ATTENDANCE_PROCESS);
		// params.put("SS_COMPANY_NO", comDto.SS_COMPANY_NO);

		params.put("GEN_IN_TIME_FLAG", configDto.GEN_IN_TIME_FLAG);
		params.put("PRVS_INCRMNT_ELEMENT1", configDto.PRVS_INCRMNT_ELEMENT1);
		params.put("PRVS_INCRMNT_ELEMENT2", configDto.PRVS_INCRMNT_ELEMENT2);
		params.put("CARD_NO_GEN_TYPE", configDto.CARD_NO_GEN_TYPE);
		params.put("OT_RATE_PER_HR_ROUND", configDto.OT_RATE_PER_HR_ROUND);
		params.put("NO_OF_DAY_LESS_PROCESS_FOR_OT", configDto.NO_OF_DAY_LESS_PROCESS_FOR_OT);
		params.put("SAL_DIV_FAC_PROCESS_START_DATE", configDto.SAL_DIV_FAC_PROCESS_START_DATE);
		// params.put("SS_COMPANY_NO", comDto.SS_COMPANY_NO);

		params.put("AUTO_ID_YEAR_COUNT_FLAG", configDto.AUTO_ID_YEAR_COUNT_FLAG);
		params.put("OT_FOR_ONLY_EMP_PAYROLL_FLG", configDto.OT_FOR_ONLY_EMP_PAYROLL_FLG);
		params.put("FOOD_ALLOW", configDto.FOOD_ALLOW);
		params.put("NO_IMAGE", configDto.NO_IMAGE);
		params.put("ERROR_IMAGE", configDto.ERROR_IMAGE);
		params.put("OTHER_ALLOW", configDto.OTHER_ALLOW);
		params.put("BASIC_SALARY_FORMAT", configDto.BASIC_SALARY_FORMAT);
		// params.put("SS_COMPANY_NO", comDto.SS_COMPANY_NO);
		params.put("PROVISION_VTYPE_NO", configDto.PROVISION_VTYPE_NO);
		params.put("PAYMENT_VTYPE_NO", configDto.PAYMENT_VTYPE_NO);
		params.put("PIECE_RATE_SALARY", configDto.PIECE_RATE_SALARY);
		params.put("LEAVE_APPLICATION_TO_FLG", configDto.LEAVE_APPLICATION_TO_FLG);
		params.put("COMPANY_WISE_EMP_ID_SEQ", configDto.COMPANY_WISE_EMP_ID_SEQ);
		params.put("COMPANY_WISE_ID_LENGTH", configDto.COMPANY_WISE_ID_LENGTH);
		params.put("JOB_LOCATION_FLG", configDto.JOB_LOCATION_FLG);
		params.put("MOVEMENT_AS_OUT_TIME", configDto.MOVEMENT_AS_OUT_TIME);
		params.put("PRESENT_AT_FUTURE_DATE", configDto.PRESENT_AT_FUTURE_DATE);
		params.put("CALC_COUNT_HR_AS_OT_SKIP", configDto.CALC_COUNT_HR_AS_OT_SKIP);
		params.put("REPORT_DESC_DISPLAY_FLAG", configDto.REPORT_DESC_DISPLAY_FLAG);
		params.put("HIDE_PAYROLL_IN_EMP_FORM", configDto.HIDE_PAYROLL_IN_EMP_FORM);
		params.put("HIDE_TRANSFER_IN_EMP_FORM", configDto.HIDE_TRANSFER_IN_EMP_FORM);
		params.put("HIDE_INCREMENT_IN_EMP_FORM", configDto.HIDE_INCREMENT_IN_EMP_FORM);

		params.put("HIDE_SALARY_IN_EMP_FORM", configDto.HIDE_SALARY_IN_EMP_FORM);
		params.put("ATTN_BONUS", configDto.ATTN_BONUS);
		params.put("DISPLAY_SALARY_PERIOD", configDto.DISPLAY_SALARY_PERIOD);
		params.put("EMP_IMG_SIZE_KB", configDto.EMP_IMG_SIZE_KB);

		params.put("EMP_SIGN_SIZE_KB", configDto.EMP_SIGN_SIZE_KB);
		params.put("EMP_IMG_SIZE_KB", configDto.EMP_IMG_SIZE_KB);

		params.put("ALLOW_LEAVE_BE4_AFTER_HOLIDAY", configDto.ALLOW_LEAVE_BE4_AFTER_HOLIDAY);
		params.put("EMP_ID_PFIX", configDto.EMP_ID_PFIX);
		params.put("SYS_GEN_EMP_ID", configDto.SYS_GEN_EMP_ID);
		params.put("PATH_EMP_IMG", configDto.PATH_EMP_IMG);
		params.put("GROUP_FLAG", configDto.GROUP_FLAG);
		params.put("SS_MODIFIER", configDto.SS_MODIFIER);
		params.put("PS_NODE_ID", configDto.PS_NODE_ID);
		params.put("GEN_CARD_FROM_EMPID_OFF", configDto.GEN_CARD_FROM_EMPID_OFF);

		if (configDto.SQL_STATE == KEY.SQL_UPDATE) {

			sql.append("   UPDATE HR_CONFIG SET ");
			sql.append("   OG_NO = :OG_NO,");
			sql.append("   TR_DR = :TR_DR,");
			sql.append("   DR_TR = :DR_TR,");
			sql.append("   SALARY_HOUR = :SALARY_HOUR,");
			sql.append("   SAL_REPORT_TITLE = :SAL_REPORT_TITLE,");
			sql.append("   BASIC = :BASIC,");
			sql.append("   HOUSE_RENT = :HOUSE_RENT,");
			sql.append("   MED_ALLOW = :MED_ALLOW,");
			sql.append("   OT_RATE = :OT_RATE,");
			sql.append("   ROUND_AMT = :ROUND_AMT,");
			sql.append("   CONV = :CONV,");
			sql.append("   SS_USER_DISPLAY_FMT = :SS_USER_DISPLAY_FMT,");
			sql.append("   HR_NOF_WEEKEND = :HR_NOF_WEEKEND,");
			sql.append("   HR_WEEKEND1 = :HR_WEEKEND1,");
			sql.append("   HR_WEEKEND2 = :HR_WEEKEND2,");
			sql.append("   HR_WEEK_START_DAY = :HR_WEEK_START_DAY,");
			sql.append("   HR_SYS_GEN_EMP_ID = :HR_SYS_GEN_EMP_ID,");
			sql.append("   HR_SYS_GEN_EMP_ID_PFIX = :HR_SYS_GEN_EMP_ID_PFIX,");
			sql.append("   HR_OFFICE_HOUR = :HR_OFFICE_HOUR,");
			sql.append("   HR_LEAVE_HOUR = :HR_LEAVE_HOUR,");
			sql.append("   HR_SYS_GEN_EMP_ID_BU_PFIX = :HR_SYS_GEN_EMP_ID_BU_PFIX,");
			sql.append("   HR_EMP_ID_NAME_STYLE = :HR_EMP_ID_NAME_STYLE,");
			sql.append("   HR_EMP_ID_SUFFIX_LEN = :HR_EMP_ID_SUFFIX_LEN,");
			sql.append("   EMP_PHOTO_READ_BY = :EMP_PHOTO_READ_BY,");
			sql.append("   SS_PATH_EMP_IMG = :SS_PATH_EMP_IMG,");
			sql.append("   SS_EMP_IMG_TYPE = :SS_EMP_IMG_TYPE,");
			sql.append("   SS_CANDIDATE_IMG_FILE_PATH = :SS_CANDIDATE_IMG_FILE_PATH,");
			sql.append("   SS_CANDIDATE_IMG_MAX_SIZE_KB = :SS_CANDIDATE_IMG_MAX_SIZE_KB,");
			sql.append("   SS_CANDIDATE_IMG_EXT = :SS_CANDIDATE_IMG_EXT,");
			sql.append("   LEAVE_ROUND = :LEAVE_ROUND,");
			sql.append("   ID_CARD_IMAGE_PATH = :ID_CARD_IMAGE_PATH,");
			sql.append("   ID_CARD_IMAGE_PATH_BACK = :ID_CARD_IMAGE_PATH_BACK,");
			sql.append("   BU_DISPLAY = :BU_DISPLAY,");
			sql.append("   SERVICE_END_AGE = :SERVICE_END_AGE,");
			sql.append("   MAX_SERVICE_YEAR = :MAX_SERVICE_YEAR,");
			sql.append("   SS_MODIFIER = :SS_MODIFIER,");
			sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
			sql.append("   SS_OG_NO = :SS_OG_NO,");
			sql.append("   ATTND_CARD_ENTER_DELAY = :ATTND_CARD_ENTER_DELAY,");
			sql.append("   DEFAULT_SALARY_SHEET = :DEFAULT_SALARY_SHEET,");
			sql.append("   EXCLUDE_ATTENDANCE_IN_PROCESS = :EXCLUDE_ATTENDANCE_IN_PROCESS,");
			sql.append("   SALARY_ELEMENT_SHOW_BY = :SALARY_ELEMENT_SHOW_BY,");
			sql.append("   SALARY_JOBTITLE_SHOW_BY = :SALARY_JOBTITLE_SHOW_BY,");
			sql.append("   COMPANY_NO = :COMPANY_NO,");
			sql.append("   BU_TITLE_BY = :BU_TITLE_BY,");
			sql.append("   EMP_ID_IS_CHAR_CHECK = :EMP_ID_IS_CHAR_CHECK,");
			sql.append("   PROCESSING_DAY_START = :PROCESSING_DAY_START,");
			sql.append("   PROCESSING_DAY_END = :PROCESSING_DAY_END,");
			sql.append("   IS_FROM_PREVIOUS_MON = :IS_FROM_PREVIOUS_MON,");
			sql.append("   USE_ATTENDANCE_PROCESS = :USE_ATTENDANCE_PROCESS,");
			sql.append("   GEN_IN_TIME_FLAG = :GEN_IN_TIME_FLAG,");
			sql.append("   PRVS_INCRMNT_ELEMENT1 = :PRVS_INCRMNT_ELEMENT1,");
			sql.append("   PRVS_INCRMNT_ELEMENT2 = :PRVS_INCRMNT_ELEMENT2,");
			sql.append("   CARD_NO_GEN_TYPE = :CARD_NO_GEN_TYPE,");
			sql.append("   OT_RATE_PER_HR_ROUND = :OT_RATE_PER_HR_ROUND,");
			sql.append("   NO_OF_DAY_LESS_PROCESS_FOR_OT = :NO_OF_DAY_LESS_PROCESS_FOR_OT,");
			sql.append("   SAL_DIV_FAC_PROCESS_START_DATE = :SAL_DIV_FAC_PROCESS_START_DATE,");
			sql.append("   AUTO_ID_YEAR_COUNT_FLAG = :AUTO_ID_YEAR_COUNT_FLAG,");
			sql.append("   OT_FOR_ONLY_EMP_PAYROLL_FLG = :OT_FOR_ONLY_EMP_PAYROLL_FLG,");
			sql.append("   FOOD_ALLOW = :FOOD_ALLOW,");
			sql.append("   NO_IMAGE = :NO_IMAGE,");
			sql.append("   ERROR_IMAGE = :ERROR_IMAGE,");
			sql.append("   OTHER_ALLOW = :OTHER_ALLOW,");
			sql.append("   BASIC_SALARY_FORMAT = :BASIC_SALARY_FORMAT,");
			sql.append("   PROVISION_VTYPE_NO = :PROVISION_VTYPE_NO,");
			sql.append("   PAYMENT_VTYPE_NO = :PAYMENT_VTYPE_NO,");
			sql.append("   PIECE_RATE_SALARY = :PIECE_RATE_SALARY,");
			sql.append("   LEAVE_APPLICATION_TO_FLG = :LEAVE_APPLICATION_TO_FLG,");
			sql.append("   COMPANY_WISE_EMP_ID_SEQ = :COMPANY_WISE_EMP_ID_SEQ,");
			sql.append("   COMPANY_WISE_ID_LENGTH = :COMPANY_WISE_ID_LENGTH,");
			sql.append("   JOB_LOCATION_FLG = :JOB_LOCATION_FLG,");
			sql.append("   MOVEMENT_AS_OUT_TIME = :MOVEMENT_AS_OUT_TIME,");
			sql.append("   PRESENT_AT_FUTURE_DATE = :PRESENT_AT_FUTURE_DATE,");
			sql.append("   GROUP_FLAG = :GROUP_FLAG,");
			sql.append("   CALC_COUNT_HR_AS_OT_SKIP = :CALC_COUNT_HR_AS_OT_SKIP,");
			sql.append("   REPORT_DESC_DISPLAY_FLAG = :REPORT_DESC_DISPLAY_FLAG,");
			sql.append("   HIDE_PAYROLL_IN_EMP_FORM = :HIDE_PAYROLL_IN_EMP_FORM,");
			sql.append("   HIDE_TRANSFER_IN_EMP_FORM = :HIDE_TRANSFER_IN_EMP_FORM,");
			sql.append("   HIDE_INCREMENT_IN_EMP_FORM = :HIDE_INCREMENT_IN_EMP_FORM,");
			sql.append("   HIDE_SALARY_IN_EMP_FORM = :HIDE_SALARY_IN_EMP_FORM,");
			sql.append("   ATTN_BONUS = :ATTN_BONUS,");
			sql.append("   DISPLAY_SALARY_PERIOD = :DISPLAY_SALARY_PERIOD,");
			sql.append("   EMP_IMG_SIZE_KB = :EMP_IMG_SIZE_KB,");
			sql.append("   EMP_SIGN_SIZE_KB = :EMP_SIGN_SIZE_KB,");
			sql.append("   GEN_CARD_FROM_EMPID_OFF = :GEN_CARD_FROM_EMPID_OFF");
			sql.append("   WHERE HR_CONFIG_NO = :HR_CONFIG_NO");

			// sql.append(" SELECT BRANCH_NAME FROM AC_BANK WHERE BANK_NO = :SUBBANK_OF");
			db.update(sql.toString(), params);
		}
		return configDto;
	}

	@Override
	public HrConfigDto updateEmpType(HrConfigDto empType) {
		StringBuilder sql = new StringBuilder();
		Map<String, Object> params = new HashMap<>();
		params.put("DTL_NAME", empType.DTL_NAME);
		params.put("DESCR", empType.DESCR);
		params.put("LOOKUPDTL_NO", empType.LOOKUPDTL_NO);
		if (empType.SQL_STATE == KEY.SQL_UPDATE) {
			sql.append("  UPDATE SA_LOOKUPDTL");
			sql.append("  SET DTL_NAME=:DTL_NAME,DESCR=:DESCR");
			sql.append("  WHERE LOOKUPDTL_NO=:LOOKUPDTL_NO");

			db.update(sql.toString(), params);
		}
		return empType;
	}

	@Override
	public Map processShiftEndDate(Long shiftNo) {
		Map<String, Object> param = new HashMap();
		param.put("P_SHIFT_NO", shiftNo);
		Map result = spRepo.callProcedure(null, "PS_HR1009_SHIFT_END_DT_UPDATE", param);
		return result;

	}
}
