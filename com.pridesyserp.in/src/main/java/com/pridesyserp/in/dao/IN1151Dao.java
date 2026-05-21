/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InItem;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1151Dao extends BaseDao {

    Map procGroupFlagUpdate(InItem data);

    Map procAssignGroupModule(InItem data);

    Map procStoreItem(InItem data);
    
    InItem getOtStatus(InItem hrattendance);
    InItem syncHoliday1(InItem data);

}
