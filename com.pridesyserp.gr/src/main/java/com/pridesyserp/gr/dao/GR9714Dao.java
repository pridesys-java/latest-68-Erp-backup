/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.RequestBody;

/**
 *
 * @author Md. Meher Dewan
 */

public interface GR9714Dao extends BaseDao {
	List<Map<String, Object>> getSewingProduction(@RequestBody Map<String, Object> params);
}
