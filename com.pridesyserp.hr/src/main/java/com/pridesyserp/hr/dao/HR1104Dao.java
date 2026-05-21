/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrProcessHead;
import java.util.Map;

/**
 *
 * Salary Provision & Payment(HR_1104)
 */
public interface HR1104Dao extends BaseDao {

Map processeffectedEmp(HrProcessHead master);
Map saveProvPostVoucher(HrProcessHead master);
Map savePayPostVoucher(HrProcessHead master);

}