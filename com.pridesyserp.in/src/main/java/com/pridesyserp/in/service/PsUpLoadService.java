package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.service.CoreFileService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.FileUtility;
import com.pridesyserp.in.jpa.entity.PsSupplierUpload;
import com.pridesyserp.in.jpa.repo.InSupplierRepo;
import com.pridesyserp.in.jpa.repo.PsSupplierUploadRepo;
//import com.pridesyserp.hr.dao.HR1276Dao;
//import com.pridesyserp.hr.jpa.entity.HrAppInterview;
//import com.pridesyserp.hr.jpa.entity.HrAppInterviewUpload;
//import com.pridesyserp.hr.jpa.repo.HrAppInterviewRepo;
//import com.pridesyserp.hr.jpa.repo.HrAppInterviewUploadRepo;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author Asif Ahmed on 03-Nov-2022
 */
@Service
public class PsUpLoadService {

    @Autowired
    ModelService modelService;

    @Autowired
    InSupplierRepo appInterviewRepo;

    @Autowired
    PsSupplierUploadRepo tempUploadRepo;

//    @Autowired
//    HR1276Dao dao;
    @Autowired
    CoreFileService coreFileService;

    @Autowired
    private NamedParameterJdbcTemplate db;

//    public List<HrAppInterview> saveAppInterview(List<HrAppInterview> dataList) {
//        return modelService.saveDtls(appInterviewRepo, dataList);
//    }
//
    public List<PsSupplierUpload> saveAppInterviewTempData(List<PsSupplierUpload> dataList) {
        return modelService.saveDtls(tempUploadRepo, dataList);
    }

//    public Map procPassReject(Map<String, Object> params) {
//        return dao.procPassReject(params);
//    }
    public List<PsSupplierUpload> readFileAndSaveTempData(MultipartFile excFile) throws IOException {

        List<Object> dataList;

        File file = FileUtility.multipartToFile(excFile);
        dataList = readExcelFromIn(file, true);
        System.out.println(dataList);
        return saveExcelDataTemporarily(dataList);
    }

    public List<Object> readExcelFromIn(File excelFile, boolean hasHeader) {
        List<Object> objectList = new ArrayList<>();

        try {
            FileInputStream file = new FileInputStream(excelFile);

            //Create Workbook instance holding reference to .xlsx file
            XSSFWorkbook workbook = new XSSFWorkbook(file);

            //Get first/desired sheet from the workbook
            XSSFSheet sheet = workbook.getSheetAt(0);

            //Iterate through each rows one by one
            Iterator<Row> rowIterator = sheet.iterator();

            List<Map<String, Object>> dataList = new ArrayList<>();
            List<String> headers = new ArrayList<>();
            DataFormatter dataFormatter = new DataFormatter();
            FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();

            String value = "";

            while (rowIterator.hasNext()) {
                int idx = 0;
                dataList = new ArrayList<>();
                Row row = rowIterator.next();

                Cell tmpCell = row.getCell(row.getRowNum());

                try {
                    if (hasHeader && !tmpCell.getStringCellValue().trim().isEmpty() && headers.isEmpty()) {
                        headers = getHeaders(row);
                        continue;
                    }
                    if (!hasHeader && !tmpCell.getStringCellValue().trim().isEmpty() && headers.isEmpty()) {
                        headers = getHeaders(row);
                    }
                } catch (Exception exc) {
                }

                //For each row, iterate through all the columns
                Iterator<Cell> cellIterator = row.cellIterator();

                while (cellIterator.hasNext()) {
                    Cell cell = cellIterator.next();
                    Map<String, Object> kv = new HashMap<>();
                    if (cell.getCellType() == CellType.BLANK) {
                        kv.put(headers.get(cell.getColumnIndex()), "");

                    } else if (cell.getCellType() == CellType.ERROR) {
                        kv.put(headers.get(cell.getColumnIndex()), cell.getErrorCellValue());

                    } else if ((cell.getCellType() == CellType.BOOLEAN) || (cell.getCellType() == CellType.STRING) || (cell.getCellType() == CellType.NUMERIC)) {
//                        kv.put(headers.get(cell.getColumnIndex()), cell.getStringCellValue());
                        kv.put(headers.get(cell.getColumnIndex()), dataFormatter.formatCellValue(cell, evaluator));

                    }
                    dataList.add(idx++, kv);

                }
                objectList.add(dataList);

                System.out.println("");
            }
            file.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return objectList;
    }

    private List<String> getHeaders(Row row) {
        List<String> headers = new ArrayList<>();

        Iterator<Cell> headerIterator = row.cellIterator();

        while (headerIterator.hasNext()) {
            Cell cell = headerIterator.next();
            headers.add(cell.getStringCellValue());
        }

        return headers;
    }

//    public List<PsDataUpload> readFinalSelectionFileAndSaveTempData(MultipartFile excFile, Long interviewNo) throws IOException {
//
//        List<Object> dataList;
//
//        File file = FileUtility.multipartToFile(excFile);
//        dataList = coreFileService.readExcel(file);
//        return saveFinalSelectionExcelDataTemporarily(dataList, interviewNo);
//    }
    private List<PsSupplierUpload> saveExcelDataTemporarily(List<Object> excelData) {

        List<PsSupplierUpload> dataList = new ArrayList<PsSupplierUpload>();
        Long id = db.queryForObject(" SELECT S_IN_SUPPLIER_UPLOAD.nextval FROM DUAL ", new HashMap<>(), Long.class);

        for (Object data : excelData) {

            List<Map<String, Object>> singleRowData = (List<Map<String, Object>>) data;
            PsSupplierUpload row = new PsSupplierUpload();

            Set<Entry<String, Object>> SUPPLIER_ID = singleRowData.get(0).entrySet();
            Set<Entry<String, Object>> SUPPLIER_NAME = singleRowData.get(1).entrySet();
            Set<Entry<String, Object>> SHORT_NAME = singleRowData.get(2).entrySet();
            Set<Entry<String, Object>> OPENTING_BAL = singleRowData.get(3).entrySet();
            Set<Entry<String, Object>> OPENING_DATE = singleRowData.get(4).entrySet();
            Set<Entry<String, Object>> COMPANY_NAME = singleRowData.get(5).entrySet();
            Set<Entry<String, Object>> DESCRIPTION = singleRowData.get(6).entrySet();
            Set<Entry<String, Object>> ADDR1 = singleRowData.get(7).entrySet();
            Set<Entry<String, Object>> ADDR2 = singleRowData.get(8).entrySet();
            Set<Entry<String, Object>> PHONE1 = singleRowData.get(9).entrySet();
            Set<Entry<String, Object>> PHONE2 = singleRowData.get(10).entrySet();
            Set<Entry<String, Object>> MOBILE = singleRowData.get(11).entrySet();
            Set<Entry<String, Object>> FAX = singleRowData.get(12).entrySet();
            Set<Entry<String, Object>> EMAIL = singleRowData.get(13).entrySet();
            Set<Entry<String, Object>> WEB = singleRowData.get(14).entrySet();
            Set<Entry<String, Object>> CONTACT_P = singleRowData.get(15).entrySet();
            Set<Entry<String, Object>> CONTACT_JOB = singleRowData.get(16).entrySet();
            Set<Entry<String, Object>> CONTACT_PH = singleRowData.get(17).entrySet();
            Set<Entry<String, Object>> TYPE_NO = singleRowData.get(18).entrySet();

            row.SUPPLIER_UPLOAD_NO = null;
            row.UPLOAD_NO = System.currentTimeMillis();
            row.SQL_STATE = 1L;

            SUPPLIER_ID.forEach(val -> row.SUPPLIER_ID = (String) val.getValue());
            SUPPLIER_NAME.forEach(val -> row.SUPPLIER_NAME = (String) val.getValue());
            SHORT_NAME.forEach(val -> row.SHORT_NAME = (String) val.getValue());
            COMPANY_NAME.forEach(val -> row.COMPANY_NAME = (String) val.getValue());
            DESCRIPTION.forEach(val -> row.DESCRIPTION = (String) val.getValue());
            ADDR1.forEach(val -> row.ADDR1 = (String) val.getValue());
            ADDR2.forEach(val -> row.ADDR2 = (String) val.getValue());
            PHONE1.forEach(val -> row.PHONE1 = (String) String.valueOf(val.getValue()));
            PHONE2.forEach(val -> row.PHONE2 = (String) String.valueOf(val.getValue()));
            MOBILE.forEach(val -> row.MOBILE = (String) String.valueOf(val.getValue()));
            FAX.forEach(val -> row.FAX = (String) String.valueOf(val.getValue()));
            EMAIL.forEach(val -> row.EMAIL = (String) val.getValue());
            WEB.forEach(val -> row.WEB = (String) val.getValue());
            CONTACT_P.forEach(val -> row.CONTACT_P = (String) val.getValue());
            CONTACT_JOB.forEach(val -> row.CONTACT_JOB = (String) val.getValue());
            CONTACT_PH.forEach(val -> row.CONTACT_PH = (String) val.getValue());
            TYPE_NO.forEach(val -> row.TYPE_NO = Long.parseLong((String) val.getValue()));
            OPENING_DATE.forEach(val -> row.OPENING_DATE = (String) val.getValue());
            OPENTING_BAL.forEach(val -> row.OPENTING_BAL = Long.parseLong((String) val.getValue()));

            dataList.add(row);
        }
        return saveAppInterviewTempData(dataList);
    }

//    private List<PsDataUpload> saveFinalSelectionExcelDataTemporarily(List<Object> excelData, Long interviewNo) {
//
//        List<PsDataUpload> dataList = new ArrayList<PsDataUpload>();
////        ObjectMapper objectMapper;
//        Long id = db.queryForObject(" SELECT S_INTERVIEW_UPLOAD_NO.nextval FROM DUAL ", new HashMap<>(), Long.class);
//
//        for (Object data : excelData) {
//
//            List<Map<String, Object>> tt = (List<Map<String, Object>>) data;
//            PsDataUpload row = new PsDataUpload();
//
//            Set<Entry<String, Object>> nameId = tt.get(0).entrySet();
//            Set<Entry<String, Object>> roll = tt.get(1).entrySet();
//            Set<Entry<String, Object>> waitingSerial = tt.get(2).entrySet();
//
//            row.APPINTERVIEW_UPLOAD_NO = null;
//            row.INTERVIEW_UPLOAD_NO = id;
//            row.INTERVIEW_NO = interviewNo;
//            row.SQL_STATE = 1L;
//
//            nameId.forEach(val -> row.APP_NAME_ID = (String) val.getValue());
//            roll.forEach(val -> row.ROLL_NO = (String) val.getValue());
//            waitingSerial.forEach(val -> row.WAITING_LIST_SL_NO = (new Double((double)val.getValue())).longValue());
////            waitingSerial.forEach(val -> row.WAITING_LIST_SL_NO = (Long) val.getValue());
//
//
//            dataList.add(row);
//        }
//        return saveAppInterviewTempData(dataList);
//    }
//    public Map procAppinterviewUpload(Map<String, Object> params) {
//        return dao.procAppinterviewUpload(params);
//    }
}
