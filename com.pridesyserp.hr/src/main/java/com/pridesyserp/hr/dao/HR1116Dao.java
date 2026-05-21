/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import java.util.List;
import java.util.Map;

/**
 * @author Md. Meher Dewan on 20 October 2025
 */

public interface HR1116Dao extends BaseDao {

	List<Map<String, Object>> getCompanyInfo();

	Map<String, Object> getTemplateProps(Long templateNo);

	Map<String, Object> getUserId(Long userNo);

	Map<String, Object> getSourcInfo(String sourceNo);

	Map<String, Object> getTemplateParams(String sourceName, Long empNo);

	List<Map<String, Object>> getEmpData(String sourceName, Map<String, Object> param);

	String hrEditorSourceInfoType(String sourceNo, Long userNo);

}
