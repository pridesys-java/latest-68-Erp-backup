/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.bi.dao;

import java.util.Collection;
import java.util.Map;

import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 27 October 2025
 */

@Repository
public interface Bi1001Dao extends BaseDao {
	boolean setSysContext(String key, String value);
	Map getReportTemplate(String userNo, String templateNO);
	Map getMenuPath(String string);
}
