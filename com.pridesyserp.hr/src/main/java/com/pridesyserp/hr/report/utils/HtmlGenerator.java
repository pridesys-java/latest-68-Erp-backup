package com.pridesyserp.hr.report.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 *
 * @author khiru
 */
public class HtmlGenerator {

    private JSONArray multiReportParams;
    private String templateName;
    private String description;
    private String templateBody;

    public HtmlGenerator(JSONObject templateProps) throws Exception {
        try {
            this.templateName = templateProps.has("TEMPLATE_NAME") ? templateProps.get("TEMPLATE_NAME").toString() : " ";
            this.description = templateProps.has("DESCR") ? templateProps.get("DESCR").toString() : " ";
            this.templateBody = templateProps.get("TEMPLATE_BODY").toString();
        } catch (JSONException ex) {
            //throw new AppException(ErrorCode.Others.JSON_EXCEPTION, "JSON_EXCEPTION", ex);
        }
    }

    public List<String> generateHtml(JSONArray params, HashMap<String, String> myObjs) throws Exception {
        List<String> htmlPages = new ArrayList<String>();

        for (int i = 0; i < params.length(); i++) {
            String html = templateBody;
            try {
                JSONObject param = params.getJSONObject(i);
                Iterator iterator = param.keys();
                while (iterator.hasNext()) {
                    String fieldKey = iterator.next().toString();
                    if (param.has(fieldKey)) {
                        String fieldValue = param.isNull(fieldKey) ? "" : param.get(fieldKey).toString();
                        String fieldType =  myObjs.get(fieldKey);
                        if(fieldType != null && fieldType.equals("DATE"))
                        {
                            fieldValue = AppUtils.getDateFromDateTimeStr(fieldValue);
                        }
                        String key = getKey(fieldKey);
                        html = html.replaceAll(key, fieldValue);
                    }
                }
                html = html.replaceAll("##.*?##", "");
            } catch (JSONException ex) {
                //Logger.getLogger(HtmlGenerator.class.getName()).log(Level.SEVERE, null, ex);
            }
            htmlPages.add(html);
        }
        return htmlPages;
    }

    private String getKey(String key) {
        return "##" + key + "##";
    }
}
