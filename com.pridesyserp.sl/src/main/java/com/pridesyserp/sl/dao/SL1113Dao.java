/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao;

import java.util.Map;

import com.pridesyserp.sl.jpa.entity.SlOrder;
import com.pridesyserp.sl.jpa.entity.SlOrderdtl;

/**
 * @author Md. Meher Dewan on 3rd May 2026
 */

public interface SL1113Dao extends BaseDao {

	Map orderPreInsert(SlOrder master);

	Map orderPreUpdate(SlOrder master);

	Map orderDtlPreInsert(SlOrderdtl dtlOrder, Map<String, Object> data);

	Map orderDtlPreUpdate(SlOrderdtl dtlOrder, Map<String, Object> data);

	Map orderDtlPreDelete(SlOrderdtl dtlOrder);

	Map orderPreDelete(SlOrder master, Map<String, Object> data);

}
