/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrAttnReq;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface HR1153Dao extends BaseDao {

    Map processPopulateAttnReq(HrAttnReq data);
}
