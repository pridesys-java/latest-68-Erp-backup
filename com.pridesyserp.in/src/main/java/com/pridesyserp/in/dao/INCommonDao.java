/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import java.util.Map;

import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 07 September 2025
 */

@Repository
public interface INCommonDao extends BaseDao {

	Map itemStockQty(Map<String, Object> data);

}
