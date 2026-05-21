package com.pridesyserp.ap.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ap.jpa.entity.ApCommobj;
import com.pridesyserp.ap.jpa.entity.ApSubmenucommobj;
import com.pridesyserp.ap.jpa.entity.ApSubmenuobj;
import com.pridesyserp.ap.jpa.entity.ApSubmenuscript;
import com.pridesyserp.ap.jpa.entity.JavaApiIntegration;
import com.pridesyserp.ap.jpa.repo.ApCommobjRepo;
import com.pridesyserp.ap.jpa.repo.ApSubmenucommobjRepo;
import com.pridesyserp.ap.jpa.repo.ApSubmenuobjRepo;
import com.pridesyserp.ap.jpa.repo.ApSubmenuscriptRepo;
import com.pridesyserp.ap.jpa.repo.JavaApiIntegrationRepo;
import com.pridesyserp.ap.model.ApiJson;
import com.pridesyserp.core.controller.JpaGeneratorController;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author rajuan
 */
@Service
public class AP1001Service {

    @Autowired
    ModelService modelService;

    @Autowired
    SpRepo spRepo;

    @Autowired
    ApSubmenuobjRepo apSubmenuobjRepo;

    @Autowired
    ApCommobjRepo apCommobjRepo;

    @Autowired
    ApSubmenucommobjRepo apSubmenucommobjRepo;

    @Autowired
    JpaGeneratorController apiGenerator;

    @Autowired
    ApSubmenuscriptRepo scriptRepo;

    public String getApiJson(Map<String, Object> params) {

        Map<String, Object> data = spRepo.callFunctionMap("FG_AP1001_AP_SUBMENUOBJ_LIST", params);
        return "["+ParserUtils.getString(data, "JSONOBJ_SYS_REFCURSOR")+"]";
    }

    public String getCommonObjectApiJson(Map<String, Object> params) {

        Map<String, Object> data = spRepo.callFunctionMap("FG_AP1001_COMMOBJ_LIST", params);
        return ParserUtils.getString(data, "JSONOBJ_SYS_REFCURSOR");
    }

    @Transactional
    public ApSubmenuobj saveApSubmenuSingle(ApSubmenuobj data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(apSubmenuobjRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(apSubmenuobjRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            // delete childs first
            apSubmenuobjRepo.deleteChilds(data.OBJ_NO);
            apSubmenuobjRepo.deleteById(data.pickNo());
        }
        return data;
    }

    public Map<String, Object> apSubmenuProcess(ApSubmenuobj data) {

        data.SQL_STATE = 2L;
        data = saveApSubmenuSingle(data);
        
        Map<String, Object> params = new HashMap<>();
        params.put("P_OBJ_NO", data.OBJ_NO);

        Map<String, Object> apiModel = formatApiJson(params);

        System.out.println("--------------- apiModel ------------");
        apiModel.forEach((k, v) -> System.out.println("Key: " + k + " value: " + v));

        // call core code Generation
        Map<String, Object> apiInfo = apiGenerator.generateApiCode(apiModel);
        
        System.out.println("--------------- apiInfo ------------");
        apiInfo.forEach((k, v) -> System.out.println("Key: " + k + " value: " + v));

        if (!apiInfo.isEmpty()) {
            if ("ERROR".equalsIgnoreCase(ParserUtils.getString(apiInfo, "STATUS"))) {
                throw AppEx.get("Code generation error");
            }
            //update api status in db
            data.SQL_STATE = 2L;
            data.API_STATUS = "Y";
            data.JAVE_URL = ParserUtils.getString(apiInfo, "URL");
            
            data = modelService.save(apSubmenuobjRepo, data);
        }

        return apiInfo;
    }

    public String getChildValues(List<ApiJson> apiJson) {

        for (ApiJson t : apiJson) {

            System.out.println("-----------------------------------");
            System.out.println("OBJ_NO >> " + t.OBJ_NO);
            System.out.println("OBJECT_NAME >> " + t.OBJECT_NAME);
            System.out.println("PARENT_OBJ_NO >> " + t.PARENT_OBJ_NO);

            if (t.submenu != null) {
                getChildValues(t.submenu);
            }

        }

        return "reached to end";
    }

    public Map<String, Object> formatApiJson(Map<String, Object> params) {

        try {
            Map<String, Object> res = spRepo.callFunctionMap("FG_AP1001_SUB_OBJTREE", params);

            String jsonInString = ParserUtils.getString(res, "JSONOBJ_SYS_REFCURSOR");

            System.out.println("jsonInString: " + jsonInString);

            ApiJson data = new ObjectMapper().readValue(jsonInString, ApiJson.class);

            System.out.println("--------------- Master start ------------");

            System.out.println("OBJ_NO: " + data.OBJ_NO);
            System.out.println("OBJECT_NAME: " + data.OBJECT_NAME);
            System.out.println("API_NAME: " + data.API_NAME);
            System.out.println("PARENT_OBJ_NO: " + data.PARENT_OBJ_NO);

            System.out.println("--------------- Master end ------------");

            Map<String, Object> apiMap = new HashMap<>();

            apiMap.put("MASTER_TABLE_NAME", data.OBJECT_NAME);
//            apiMap.put("MODULE_NAME", data.SUBMENU_ID.substring(0, 2));
            apiMap.put("MODULE_NAME", data.PARENT_MENU_ID);
            apiMap.put("FORM_NAME", data.SUBMENU_ID);
            apiMap.put("SAVE_TYPE", data.API_TYPE);
            apiMap.put("API", data.API_NAME);

            String childTables = "";

            if (data.submenu != null) {

                System.out.println("--------------- Child start ------------");
                int len = data.submenu.size();

                for (int i = 0; i < len; i++) {

                    ApiJson child = data.submenu.get(i);

                    System.out.println("OBJ_NO: " + child.OBJ_NO);
                    System.out.println("OBJECT_NAME: " + child.OBJECT_NAME);
                    System.out.println("API_NAME: " + child.API_NAME);
                    System.out.println("PARENT_OBJ_NO: " + child.PARENT_OBJ_NO);

                    childTables += child.OBJECT_NAME;

                    if (i < (len - 1)) {
                        childTables += ",";
                    }
                }

//            val = getChildValues(data.submenu);
                System.out.println("--------------- Child end ------------");
            }

            apiMap.put("CHILD_TABLE_NAME", childTables);
            return apiMap;
        } catch (Exception ex) {

            Logger.getLogger(AP1001Service.class.getName()).log(Level.SEVERE, null, ex);
            return new HashMap<>();
        }
    }

    //#API_SECTION#
    public List<ApCommobj> saveCommonObject(List<ApCommobj> dataList) {
        return modelService.saveDtls(apCommobjRepo, dataList);
    }

    public ApCommobj processCommonSubmenuObject(ApCommobj data) {
        return data;
    }

    @Transactional
    public ApSubmenucommobj saveCommonSubmenuObject(ApSubmenucommobj data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(apSubmenucommobjRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(apSubmenucommobjRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            // delete childs first
//            apSubmenuobjRepo.deleteChilds(data.OBJ_NO);
            apSubmenucommobjRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Transactional
    public ApSubmenuscript saveSubmenuScript(ApSubmenuscript data) {
        
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(scriptRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(scriptRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            scriptRepo.deleteById(data.pickNo());
        }
        return data;
    }

}
