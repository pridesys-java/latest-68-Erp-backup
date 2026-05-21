package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.service.CoreFileService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.FileUtility;
import com.pridesyserp.hr.dao.HR1276Dao;
import com.pridesyserp.hr.jpa.entity.HrAppInterview;
import com.pridesyserp.hr.jpa.entity.HrAppInterviewUpload;
import com.pridesyserp.hr.jpa.repo.HrAppInterviewRepo;
import com.pridesyserp.hr.jpa.repo.HrAppInterviewUploadRepo;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author rajuan
 */
@Service
public class HR1276Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrAppInterviewRepo appInterviewRepo;

    @Autowired
    HrAppInterviewUploadRepo tempUploadRepo;

    @Autowired
    HR1276Dao dao;

    @Autowired
    CoreFileService coreFileService;

    @Autowired
    private NamedParameterJdbcTemplate db;

    public List<HrAppInterview> saveAppInterview(List<HrAppInterview> dataList) {
        return modelService.saveDtls(appInterviewRepo, dataList);
    }

    public List<HrAppInterviewUpload> saveAppInterviewTempData(List<HrAppInterviewUpload> dataList) {
        return modelService.saveDtls(tempUploadRepo, dataList);
    }

    public Map procPassReject(Map<String, Object> params) {
        return dao.procPassReject(params);
    }

    public List<HrAppInterviewUpload> readFileAndSaveTempData(MultipartFile excFile, Long interviewNo) throws IOException {

        List<Object> dataList;

        File file = FileUtility.multipartToFile(excFile);
        dataList = coreFileService.readExcel(file);
        return saveExcelDataTemporarily(dataList, interviewNo);
    }


    public List<HrAppInterviewUpload> readFinalSelectionFileAndSaveTempData(MultipartFile excFile, Long interviewNo) throws IOException {

        List<Object> dataList;

        File file = FileUtility.multipartToFile(excFile);
        dataList = coreFileService.readExcel(file);
        return saveFinalSelectionExcelDataTemporarily(dataList, interviewNo);
    }


    private List<HrAppInterviewUpload> saveExcelDataTemporarily(List<Object> excelData, Long interviewNo) {

        List<HrAppInterviewUpload> dataList = new ArrayList<HrAppInterviewUpload>();
//        ObjectMapper objectMapper;
        Long id = db.queryForObject(" SELECT S_INTERVIEW_UPLOAD_NO.nextval FROM DUAL ", new HashMap<>(), Long.class);

        for (Object data : excelData) {

            List<Map<String, Object>> tt = (List<Map<String, Object>>) data;
            HrAppInterviewUpload row = new HrAppInterviewUpload();

            Set<Entry<String, Object>> nameId = tt.get(0).entrySet();
            Set<Entry<String, Object>> roll = tt.get(1).entrySet();
            Set<Entry<String, Object>> totalMarks = tt.get(2).entrySet();
            Set<Entry<String, Object>> getMarks = tt.get(3).entrySet();
            
            row.APPINTERVIEW_UPLOAD_NO = null;
            row.INTERVIEW_UPLOAD_NO = id;
            row.INTERVIEW_NO = interviewNo;
            row.SQL_STATE = 1L;
//            row.APP_NAME_ID = (String) nameId.get("APP_NAME_ID");
//            row.ROLL_NO = (String) roll.get("ROLL_NO");
//            row.TOT_MARK = (Double) totalMarks.get("TOT_MARK");
//            row.GET_MARK = (Double) getMarks.get("GET_MARK");

            nameId.forEach(val -> row.APP_NAME_ID = (String) val.getValue());
            roll.forEach(val -> row.ROLL_NO = (String) val.getValue());
            totalMarks.forEach(val -> row.TOT_MARK = (Double) val.getValue());
            getMarks.forEach(val -> row.GET_MARK = (Double) val.getValue());


//            row.APP_NAME_ID = ((Entry<Integer, String>) nameId).getValue();
//            row.ROLL_NO = ((Entry<Integer, String>) roll).getValue();
//            row.TOT_MARK = ((Entry<Integer, Double>) totalMarks).getValue();
//            row.GET_MARK = ((Entry<Integer, Double>) getMarks).getValue();

            dataList.add(row);
        }
        return saveAppInterviewTempData(dataList);
    }

    private List<HrAppInterviewUpload> saveFinalSelectionExcelDataTemporarily(List<Object> excelData, Long interviewNo) {

        List<HrAppInterviewUpload> dataList = new ArrayList<HrAppInterviewUpload>();
//        ObjectMapper objectMapper;
        Long id = db.queryForObject(" SELECT S_INTERVIEW_UPLOAD_NO.nextval FROM DUAL ", new HashMap<>(), Long.class);

        for (Object data : excelData) {

            List<Map<String, Object>> tt = (List<Map<String, Object>>) data;
            HrAppInterviewUpload row = new HrAppInterviewUpload();

            Set<Entry<String, Object>> nameId = tt.get(0).entrySet();
            Set<Entry<String, Object>> roll = tt.get(1).entrySet();
            Set<Entry<String, Object>> waitingSerial = tt.get(2).entrySet();

            row.APPINTERVIEW_UPLOAD_NO = null;
            row.INTERVIEW_UPLOAD_NO = id;
            row.INTERVIEW_NO = interviewNo;
            row.SQL_STATE = 1L;

            nameId.forEach(val -> row.APP_NAME_ID = (String) val.getValue());
            roll.forEach(val -> row.ROLL_NO = (String) val.getValue());
            waitingSerial.forEach(val -> row.WAITING_LIST_SL_NO = (new Double((double)val.getValue())).longValue());
//            waitingSerial.forEach(val -> row.WAITING_LIST_SL_NO = (Long) val.getValue());


            dataList.add(row);
        }
        return saveAppInterviewTempData(dataList);
    }

    public Map procAppinterviewUpload(Map<String, Object> params) {
        return dao.procAppinterviewUpload(params);
    }
}
