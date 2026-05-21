/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.repo.HrRepSortFieldRepo;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import com.pridesyserp.core.service.CoreFileService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.util.*;



/**
 *
 * @author LENOVO
 */
@Service
public class hrUploadService {
   @Autowired
    AuthService auth;
    @Autowired
    HrRepSortFieldRepo masterRepo;

    @Autowired
    ModelService modelService;
    
       @Autowired
    CoreFileService fileService; 
  
    @Transactional
    public String upload(MultipartFile file)   throws Exception {
       // String filePath = "/home/";
    //    String fileName = fileService.uploadFile(filePath, file);
     String fileName = fileService.uploadRemoteFile("/Shared/ext_tab_dir/excel", file);
        return fileName;

    }

    @Transactional
    public String upload2(MultipartFile file, String filePath) {

        String fileName = fileService.uploadFile(filePath, file);
        return fileName;
    }
    

    public String upload4(MultipartFile file) {
//        FTPClient client = new FTPClient();
//        String filename = "data.txt";
//
//        // Read the file from resources folder.
//        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
//        try (InputStream is = classLoader.getResourceAsStream(filename)) {
//            client.connect("ftp.example.com");
//            boolean login = client.login("demo", "password");
//            if (login) {
//              
//
//                // Store file to server
//                client.storeFile(filename, is);
//                client.logout();
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
        return "";
    }

			 public List<Map<String, Object>> convertExcelToJson(MultipartFile file) throws IOException {
					List<Map<String, Object>> dataList = new ArrayList<>();

					Workbook workbook = new XSSFWorkbook(file.getInputStream());
					Sheet sheet = workbook.getSheetAt(0);

					Row headerRow = sheet.getRow(0);
					List<String> headers = new ArrayList<>();
					for (Cell cell : headerRow) {
						headers.add(cell.getStringCellValue());
					}

					for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
						Row row = sheet.getRow(i);
						Map<String, Object> rowData = new HashMap<>();

						for (int j = 0; j < headers.size(); j++) {
							Cell cell = row.getCell(j);
							if (cell != null) {
								String cellValue = getCellValue(cell);
								rowData.put(headers.get(j), cellValue);
							} else {
								rowData.put(headers.get(j), "");
							}
						}
						dataList.add(rowData);
					}

					workbook.close();

					return dataList;
				}

				private String getCellValue(Cell cell) {
					switch (cell.getCellType()) {
					case STRING:
						return cell.getStringCellValue();
					case NUMERIC:
						if (DateUtil.isCellDateFormatted(cell)) {
							return cell.getDateCellValue().toString();
						} else {
							double value = cell.getNumericCellValue();
							if (value == (long) value) {
								return String.valueOf((long) value);
							} else {
								return String.valueOf(value);
							}
						}
					case BOOLEAN:
						return String.valueOf(cell.getBooleanCellValue());
					case BLANK:
						return "";
					default:
						return cell.toString();
					}
				}

			 
			 
}
    


