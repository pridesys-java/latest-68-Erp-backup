/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InBill;
import com.pridesyserp.in.jpa.entity.InBilldtl;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1012Dao extends BaseDao {

	void procChkBudgetValue(InBilldtl master);

	Map savePostApproved(InBill master);

	Map savePostAudit(InBill master);

	Map savePostVoucher(InBill master);

	Map getBillValue(InBill master);

	Map getValue(InBill master);

	Map procSendtoColl(InBill master);

	void preDelete(Long billNo);

	Map getBillChallanEntry(InBill master);

	Map billChallanPreInsertPreUpdate(Map<String, Object> request);
}
