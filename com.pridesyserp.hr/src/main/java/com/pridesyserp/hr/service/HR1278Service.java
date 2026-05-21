package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1278Dao;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author rajuan
 */
@Service
public class HR1278Service {

    @Autowired
    HR1278Dao dao;

    @Autowired
    SpRepo spRepo;

    public Map procVerifyReject(Map<String, Object> params) {
        return dao.procVerifyReject(params);
    }

    public List<Object> getFuncData(Map<String, Object> params, HttpServletRequest request) {

        List<Map<String, Object>> dataList = spRepo.callFunctionForList(null, "FG_HR1278_HR_APPINFO", params);

        String appUrl = getAppUrl(request);

        System.out.println("appUrl: " + appUrl);

        List<Object> formattedList = new ArrayList<>();

        try {
            File file;
            String filePath;
//            String fileName = "";
            String[] parts;

            for (Map<String, Object> data : dataList) {

                Map<String, Object> urlParams = new HashMap<>();
                urlParams.put("P_TABLE_NAME", "SA_CONFIG");
                urlParams.put("P_COLUMN_NAME", "E_REQ_FILE_SERVER");
                urlParams.put("P_DATA_ROW_ID", 1);
                urlParams.put("P_COMPANY_NO", 1);

                String url = spRepo.callFunctionString("FG_CUSTOM_ATTRIBUTE_DATA", urlParams);

                System.out.println("url:::  ::::: " + url);

                Map<String, Object> eduParam = new HashMap<>();

                eduParam.put("P_APP_NO", ParserUtils.getLong(data, "APP_NO"));

                List<Map<String, Object>> eduFileList = spRepo.callFunctionForList(null, "FG_PT1002_HR_APPEDUQUAL",
                        eduParam);

                filePath = ParserUtils.getString(data, "PHOTO_FILE_PATH");

                if (filePath.equals(null) || filePath.equalsIgnoreCase("")) {
                    data.put("PHOTO_FILE_URL", null);

                } else {
                    file = new File(filePath);

                    if (file != null) {

//                        URL fileUrl = file.toURI().toURL();
//                        fileName = filePath.substring(filePath.lastIndexOf(File.separator) + 1);
//                        parts = filePath.split(File.separator);
                        parts = filePath.split("\\\\");

                        URL fileUrl = new URL(url
                                + parts[parts.length - 2] + "/"
                                + parts[parts.length - 1]
                        );
                        
                        System.out.println("File Url :::: "+fileUrl);

                        data.put("PHOTO_FILE_URL", fileUrl);

                    } else {
                        data.put("PHOTO_FILE_URL", null);
                    }
                }
                data.remove("PHOTO_FILE_PATH");
                data.put("eduCirficateList", eduFileList);
                formattedList.add(data);
//                formattedList.add(eduFileList);
            }
        } catch (Exception e) {

        }
        return formattedList;
    }

    private String getRealPath(String filePath) {
        String osName = System.getProperty("os.name");
        String test = "";
        String replacement = "'\\'";
        String replacement2 = "\\\\";

        if (osName.startsWith("Win")) {
            test = filePath.replace(File.separator, replacement2);
        }
        return test;
    }

    private String getAppUrl(HttpServletRequest request) {
        return request.getScheme()
                + "://"
                + request.getServerName()
                + ":"
                + "8080"; //request.getServerPort();
    }

}
