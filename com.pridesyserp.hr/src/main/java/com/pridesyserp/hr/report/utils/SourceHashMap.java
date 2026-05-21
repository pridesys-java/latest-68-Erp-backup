package com.pridesyserp.hr.report.utils;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashMap;

public class SourceHashMap {
    public HashMap<String, String> getSourceHashMap( JSONArray sourceObjs ) {
        JSONObject srcObj = sourceObjs.getJSONObject(0);
        String srcStr = srcObj.get("COLUMN_INFO").toString();
        String[] aryObjs = srcStr.split(",");

        HashMap<String, String> myMap = new HashMap<>();
        for(int i = 0;i<aryObjs.length;i++)
        {
            String[] mObj = aryObjs[i].split("##");
            myMap.put(  mObj[0],  mObj[1]);
        }
        return myMap;

    }
}
