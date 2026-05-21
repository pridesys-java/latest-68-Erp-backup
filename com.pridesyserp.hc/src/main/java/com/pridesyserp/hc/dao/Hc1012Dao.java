/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hc.dao;


import java.util.List;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface Hc1012Dao extends BaseDao {
	Map attachableproformainvoice(List<Map<String, Object>> dataList);
}
