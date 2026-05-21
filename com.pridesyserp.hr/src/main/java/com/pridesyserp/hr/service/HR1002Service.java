/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.CoreCommonDao;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1002Dao;
import com.pridesyserp.hr.jpa.entity.AdditionalInfoBangla;
import com.pridesyserp.hr.jpa.entity.HrAppDualCharge;
import com.pridesyserp.hr.jpa.entity.HrAppeduqual;
import com.pridesyserp.hr.jpa.entity.HrApplang;
import com.pridesyserp.hr.jpa.entity.HrAppskill;
import com.pridesyserp.hr.jpa.entity.HrEduarea;
import com.pridesyserp.hr.jpa.entity.HrEduboard;
import com.pridesyserp.hr.jpa.entity.HrEduinstitute;
import com.pridesyserp.hr.jpa.entity.HrEdulevel;
import com.pridesyserp.hr.jpa.entity.HrEdumajor;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.entity.HrEmpAdditionalTitle;
import com.pridesyserp.hr.jpa.entity.HrEmpCardList;
import com.pridesyserp.hr.jpa.entity.HrEmpTermsCondition;
import com.pridesyserp.hr.jpa.entity.HrEmpfamaly;
import com.pridesyserp.hr.jpa.entity.HrExperience;
import com.pridesyserp.hr.jpa.entity.HrGrNomineeInfo;
import com.pridesyserp.hr.jpa.entity.HrInsurance;
import com.pridesyserp.hr.jpa.entity.HrNomineeInfo;
import com.pridesyserp.hr.jpa.entity.HrOtherinfo;
import com.pridesyserp.hr.jpa.entity.HrPfNomineeInfo;
import com.pridesyserp.hr.jpa.entity.HrProcertificate;
import com.pridesyserp.hr.jpa.entity.HrTraining;
import com.pridesyserp.hr.jpa.entity.HrWorkerSkill;
import com.pridesyserp.hr.jpa.repo.AdditionalInfoBanglaRepo;
import com.pridesyserp.hr.jpa.repo.HrAppDualChargeRepo;
import com.pridesyserp.hr.jpa.repo.HrAppeduqualRepo;
import com.pridesyserp.hr.jpa.repo.HrApplangRepo;
import com.pridesyserp.hr.jpa.repo.HrAppskillRepo;
import com.pridesyserp.hr.jpa.repo.HrEduareaRepo;
import com.pridesyserp.hr.jpa.repo.HrEduboardRepo;
import com.pridesyserp.hr.jpa.repo.HrEduinstituteRepo;
import com.pridesyserp.hr.jpa.repo.HrEdulevelRepo;
import com.pridesyserp.hr.jpa.repo.HrEdumajorRepo;
import com.pridesyserp.hr.jpa.repo.HrEmpAdditionalTitleRepo;
import com.pridesyserp.hr.jpa.repo.HrEmpCardListRepo;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
import com.pridesyserp.hr.jpa.repo.HrEmpTermsConditionRepo;
import com.pridesyserp.hr.jpa.repo.HrEmpfamalyRepo;
import com.pridesyserp.hr.jpa.repo.HrEmppayrollRepo;
import com.pridesyserp.hr.jpa.repo.HrExperienceRepo;
import com.pridesyserp.hr.jpa.repo.HrGrNomineeInfoRepo;
import com.pridesyserp.hr.jpa.repo.HrInsuranceRepo;
import com.pridesyserp.hr.jpa.repo.HrNomineeInfoRepo;
import com.pridesyserp.hr.jpa.repo.HrOtherinfoRepo;
import com.pridesyserp.hr.jpa.repo.HrPfNomineeInfoRepo;
import com.pridesyserp.hr.jpa.repo.HrProcertificateRepo;
import com.pridesyserp.hr.jpa.repo.HrTrainingRepo;
import com.pridesyserp.hr.jpa.repo.HrWorkerSkillRepo;

import lombok.RequiredArgsConstructor;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.persistence.Column;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * HR_1002 Personnel Info.
 */
@Service
@RequiredArgsConstructor
public class HR1002Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	HrEmpRepo masterRepo;

	@Autowired
	HrEmpCardListRepo hrEmpCardListRepo;
	@Autowired
	HrWorkerSkillRepo hrWorkerSkillRepo;
	@Autowired
	HrExperienceRepo hrExperienceRepo;
	@Autowired
	HrOtherinfoRepo hrOtherinfoRepo;
	@Autowired
	HrProcertificateRepo hrProcertificateRepo;
	@Autowired
	HrAppskillRepo hrAppskillRepo;
	@Autowired
	HrAppeduqualRepo hrAppEduqualRepo;
	@Autowired
	HrAppDualChargeRepo hrAppDualChargeRepo;
	@Autowired
	HrApplangRepo hrApplangRepo;
	@Autowired
	HrTrainingRepo hrTrainingRepo;

	@Autowired
	HrInsuranceRepo hrInsuranceRepo;
	@Autowired
	HrEmpTermsConditionRepo hrEmpTermsConditionRepo;

	@Autowired
	HrEmpfamalyRepo hrEmpfamalyRepo;

	@Autowired
	HrEdulevelRepo edulevelRepo;
	@Autowired
	HrEduboardRepo eduboardRepo;
	@Autowired
	HrEduinstituteRepo eduinstituteRepo;

	@Autowired
	HrEdumajorRepo edumajorRepo;

	@Autowired
	HrEduareaRepo eduareaRepo;
	@Autowired
	private KeyDao keyDao;
	@Autowired
	SpRepo spRepo;

	@Autowired
	HR1002Dao dao;

	@Autowired
	HrNomineeInfoRepo nomineeInfoRepo;

	@Autowired
	AdditionalInfoBanglaRepo additionalInfoBanglaRepo;

	@Autowired
	HrEmppayrollRepo hrEmppayrollRepo;

	private final hrUploadService uploadService;

	private final HrEmpRepo hrEmpRepo;

	private final HrEdulevelRepo hrEdulevelRepo;

	private final HrEduareaRepo hrEduareaRepo;

	private final HrEdumajorRepo hrEdumajorRepo;

	private final HrEduboardRepo hrEduboardRepo;

	private final HrEduinstituteRepo hrEduinstituteRepo;

	private final HrAppeduqualRepo hrAppeduqualRepo;

	private final HrPfNomineeInfoRepo pfNomineeInfoRepo;

	private final HrGrNomineeInfoRepo grNomineeInfoRepo;

	private final HrEmpAdditionalTitleRepo additionalTitleRepo;

	@PersistenceContext
	private EntityManager entityManager;

	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public HrEmp saveEmp(HrEmp master) {
		HrEmp emp = new HrEmp();
		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

			// TO_CHAR (D.POST_DATE, 'DD/MM/RRRR') APPROVE_DATE
			DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			String keyDate = formatter.format(master.JOIN_DATE);

			master.EMP_NO = keyDao.getPk(master.pickTableName(), "EMP_NO", keyDate);
			if (master.EMP_ID == null) {
				master.EMP_ID = keyDao.getId(master.pickTableName(), "EMP_ID", master.pickNo(), null, null, null,
						master.JOIN_DATE, master.EMP_TYPE, master.COMPANY_NO);
			}

			modelService.bindAccessInfo(master);

			master.EMP_NAME_ID = master.FNAME + " " + master.LNAME + ":" + master.EMP_ID + "";
			master = modelService.save(masterRepo, master);

			emp = masterRepo.getEmpByEmpNo(master.EMP_NO);
			masterRepo.flush();

			if (emp != null) {
				HrEmpCardList ec = new HrEmpCardList();
				Long pk = hrEmpCardListRepo.getExixtingPk(master.CARD_NO.toString());

				if (pk == null) {
					pk = hrEmpCardListRepo.getPk();
				}

				ec.EMPCARD_LIST_NO = pk;

				ec.CARD_NO = master.CARD_NO;
				ec.EMP_NO = master.EMP_NO;
				ec.EMP_ID = master.EMP_ID;
				ec.ACTIVE_STAT = 1L;

				modelService.bindAccessInfo(ec);

				modelService.save(hrEmpCardListRepo, ec);
			}

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {

			modelService.bindAccessInfo(master);

			master.EMP_NAME_ID = master.FNAME + " " + master.LNAME + ":" + master.EMP_ID + "";
			master = modelService.save(masterRepo, master);
			emp = masterRepo.getEmpByEmpNo(master.EMP_NO);
		}

		Long polempmasterNo = null;

		if (emp != null) {
			polempmasterNo = emp.POLEMPMASTER_NO;
		}

		if (polempmasterNo != null) {
			dao.procIncUpdPolEmp(master);
		}
		return master;
	}

	@Transactional
	public HrEmp getEmpId(HrEmp master) {

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.EMP_ID = keyDao.getId(master.pickTableName(), "EMP_ID", master.pickNo(), null, null, null,
					master.JOIN_DATE, master.EMP_TYPE, master.COMPANY_NO);

			master = modelService.save(masterRepo, master);

		}
		return master;
	}

//getId(String tableName, String columnName, Long no, Date date, String preFiex, String meta, Date pJoinDate, Long pEmpType, Long pCompanyNo) 
	public Optional<HrEmp> getEmp(Long id) {
		return masterRepo.findById(id);
	}

	@Transactional
	public List<HrEmpCardList> saveCardList(List<HrEmpCardList> cardList) {

		return modelService.saveDtls(hrEmpCardListRepo, cardList);
	}

	@Transactional
	public List<HrWorkerSkill> saveWorkerSkill(List<HrWorkerSkill> SkillList) {

		return modelService.saveDtls(hrWorkerSkillRepo, SkillList);
	}

	@Transactional
	public List<HrExperience> saveExperiance(List<HrExperience> masterList) {

		return modelService.saveDtls(hrExperienceRepo, masterList);
	}

	@Transactional
	public List<HrAppskill> saveSkill(List<HrAppskill> masterList) {

		return modelService.saveDtls(hrAppskillRepo, masterList);
	}

	@Transactional
	public List<HrOtherinfo> saveOtherInfo(List<HrOtherinfo> masterList) {

		return modelService.saveDtls(hrOtherinfoRepo, masterList);
	}

	@Transactional
	public List<HrProcertificate> saveProCertificate(List<HrProcertificate> masterList) {

		return modelService.saveDtls(hrProcertificateRepo, masterList);
	}

	@Transactional
	public List<HrAppeduqual> saveAppEdu(List<HrAppeduqual> masterList) {

		return modelService.saveDtls(hrAppEduqualRepo, masterList);
	}

	@Transactional
	public List<HrAppDualCharge> saveAppDualCharge(List<HrAppDualCharge> masterList) {

		return modelService.saveDtls(hrAppDualChargeRepo, masterList);
	}

	@Transactional
	public List<HrApplang> saveAppLang(List<HrApplang> masterList) {

		return modelService.saveDtls(hrApplangRepo, masterList);
	}

	@Transactional
	public List<HrTraining> saveTraining(List<HrTraining> masterList) {

		return modelService.saveDtls(hrTrainingRepo, masterList);
	}

	@Transactional
	public List<HrInsurance> saveInsurance(List<HrInsurance> masterList) {

		return modelService.saveDtls(hrInsuranceRepo, masterList);
	}

	@Transactional
	public List<HrEmpTermsCondition> saveTerms(List<HrEmpTermsCondition> masterList) {

		return modelService.saveDtls(hrEmpTermsConditionRepo, masterList);
	}

	@Transactional
	public List<HrEmpfamaly> saveEmpFamily(List<HrEmpfamaly> masterList) {

		return modelService.saveDtls(hrEmpfamalyRepo, masterList);
	}

	@Transactional
	public boolean delete(Long empNo) {
		hrAppEduqualRepo.delete(empNo);
		hrApplangRepo.delete(empNo);
		hrExperienceRepo.delete(empNo);
		hrOtherinfoRepo.delete(empNo);
		hrProcertificateRepo.delete(empNo);
		hrAppskillRepo.delete(empNo);
		hrTrainingRepo.delete(empNo);
		hrInsuranceRepo.delete(empNo);
		hrEmpTermsConditionRepo.delete(empNo);
		hrEmpfamalyRepo.delete(empNo);
		hrEmpCardListRepo.delete(empNo);
		masterRepo.deleteById(empNo);
		return true;
	}

	@Transactional
	public List<HrEdulevel> saveEduLavel(List<HrEdulevel> masterList) {

		return modelService.saveDtls(edulevelRepo, masterList);
	}

	@Transactional
	public List<HrEduboard> saveEduBoard(List<HrEduboard> masterList) {

		return modelService.saveDtls(eduboardRepo, masterList);
	}

	@Transactional
	public List<HrEduinstitute> saveEduinstitutes(List<HrEduinstitute> masterList) {

		return modelService.saveDtls(eduinstituteRepo, masterList);
	}

	@Transactional
	public List<HrEdumajor> saveEdumajors(List<HrEdumajor> masterList) {

		return modelService.saveDtls(edumajorRepo, masterList);
	}

	@Transactional
	public List<HrEduarea> saveEduArea(List<HrEduarea> masterList) {

		return modelService.saveDtls(eduareaRepo, masterList);
	}

	@Transactional
	public HrEmp saveReporting(HrEmp data) {

		data = dao.saveReporting(data);

		return data;

	}

	@Transactional
	public Map deleteEmpPermanent(Long empNo) {

		Map result = dao.deleteEmpPermanent(empNo);

		return result;

	}

	@Transactional
	public boolean deletePhoto(Long empNo) {
		masterRepo.updatePhoto(empNo);
		return true;

	}

	@Transactional
	public boolean deleteSign(Long empNo) {
		masterRepo.updateSign(empNo);
		return true;

	}

	@Transactional
	public boolean deleteFingerPrint(Long empNo) {
		masterRepo.updateFingerPrint(empNo);
		return true;

	}

	@Transactional
	public boolean deleteTermCondition(Long termCondition) {

		hrEmpTermsConditionRepo.deleteTermCondition(termCondition);

		return true;

		// TERMS_CONDATION_NO
	}

	@Transactional
	public Map<String, Object> updateEmpByExcelData(List<Map<String, Object>> jsonData) throws Exception {

		Map<String, Object> empMap = new HashMap<String, Object>();
		List<String> empNotfoundIdList = new ArrayList<String>();
		List<HrEmp> empList = new ArrayList<HrEmp>();
		List<String> bankNotfoundIdList = new ArrayList<String>();

		for (Map<String, Object> data : jsonData) {

			Object empId = data.get("Emp ID");
			if (empId == null || empId.equals("")) {
				continue;
			}

			HrEmp empFromDB = hrEmpRepo.getEmpByEmpId((String) data.get("Emp ID"));

			if (empFromDB != null && empFromDB.EMP_NO != null) {

				String salaryAccNo = data.get("Salary Acc No") != null ? (String) data.get("Salary Acc No") : null;
				String salaryBankName = data.get("Salary Bank") != null ? (String) data.get("Salary Bank") : null;
				Long payroll = data.get("Update Payroll") != null
						? Long.parseLong(data.get("Update Payroll").toString())
						: null;

				Map<String, Object> param = new HashMap<String, Object>();
				param.put("P_EMP_ID", empId);
				param.put("P_SAL_BANK_ACC_NO", salaryAccNo);
				param.put("P_SAL_FROM_ACC_NAME", salaryBankName);
				param.put("P_UPDATE_PAYROLL", payroll);

				Map result = dao.updateBankAccNoExcel(param);

				if (result.get("P_OUT_CODE OUT") == "000") {
					empNotfoundIdList.add(empId.toString());
					continue;
				}

				empList.add(empFromDB);

			} else {
				empNotfoundIdList.add(empId.toString());
			}

		}

		if (empNotfoundIdList.size() > 0) {
			String failedIds = String.join(",", empNotfoundIdList);
			empMap.put("EmpNotfoundIds", failedIds);
		} else {
			empMap.put("EmpNotfoundIds", "");
		}

		if (bankNotfoundIdList.size() > 0) {
			String ids = String.join(",", bankNotfoundIdList);
			empMap.put("BankNotfoundEmpIds", ids);
		} else {
			empMap.put("BankNotfoundEmpIds", "");
		}

		empMap.put("Data", empList);

		return empMap;

	}

	public List<AdditionalInfoBangla> saveAdditionalInfoBangla(List<AdditionalInfoBangla> listData) {

		for (AdditionalInfoBangla data : listData) {
			if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(data);
				data = modelService.save(additionalInfoBanglaRepo, data);
			} else if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
				data = modelService.save(additionalInfoBanglaRepo, data);
			} else if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
				additionalInfoBanglaRepo.deleteById(data.ADDITIONAL_INFO_NO);
			}

		}

		return listData;
	}

	public List<HrEdulevel> saveHrEduLevel(List<HrEdulevel> data) {
		data = modelService.saveDtls(hrEdulevelRepo, data);
		return data;
	}

	public Object saveHrEduArea(List<HrEduarea> data) {
		data = modelService.saveDtls(hrEduareaRepo, data);
		return data;
	}

	public Object saveHrEduMajor(List<HrEdumajor> data) {
		data = modelService.saveDtls(hrEdumajorRepo, data);
		return data;
	}

	public Object saveHrEduBoard(List<HrEduboard> data) {
		data = modelService.saveDtls(hrEduboardRepo, data);
		return data;
	}

	public Object saveHrEduInstitute(List<HrEduinstitute> data) {
		data = modelService.saveDtls(hrEduinstituteRepo, data);
		return data;
	}

	public Object saveHrAppEduQual(List<HrAppeduqual> data) {
		data = modelService.saveDtls(hrAppeduqualRepo, data);
		return data;
	}

	public List<Map<String, Object>> savePfNomineeInfo(List<Map<String, Object>> dataList) {
		List<Map<String, Object>> response = modelService.saveDtl(pfNomineeInfoRepo, dataList, HrPfNomineeInfo.class);
		return response;
	}

	public List<Map<String, Object>> saveGrNomineeInfo(List<Map<String, Object>> dataList) {
		List<Map<String, Object>> response = modelService.saveDtl(grNomineeInfoRepo, dataList, HrGrNomineeInfo.class);
		return response;
	}

	public List<Map<String, Object>> saveNomineeInfo(List<Map<String, Object>> dataList) {
		List<Map<String, Object>> response = modelService.saveDtl(nomineeInfoRepo, dataList, HrNomineeInfo.class);
		return response;
	}

	public List<Map<String, Object>> saveHrEmapAddTitle(List<Map<String, Object>> dataList) {
		List<Map<String, Object>> response = modelService.saveDtl(additionalTitleRepo, dataList,
				HrEmpAdditionalTitle.class);
		return response;
	}
}
