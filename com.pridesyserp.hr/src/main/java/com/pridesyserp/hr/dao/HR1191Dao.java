/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrAttendance;
import java.util.Map;

/**
 *
 * @author Asif Ahmed on 06-Jun-2022
 */
public interface HR1191Dao extends BaseDao {

    Map procApprove(Map<String, Object> data);

    Map procSendToApproval(Map<String, Object> data);

}
