/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1308Dao;
import com.pridesyserp.hr.jpa.entity.HrIncrementReq;
import com.pridesyserp.hr.jpa.repo.HrIncrementReqRepo;
import lombok.RequiredArgsConstructor;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HR1308Service {

	private final ModelService modelService;
	private final HrIncrementReqRepo hrIncrementReqRepo;
	private final HR1308Dao hr1308Dao;

	@Transactional
	public List<HrIncrementReq> saveIncrementReq(List<HrIncrementReq> data) {
		for (HrIncrementReq ir : data) {

			if (ir.SQL_STATE == Model.SQL_STATE_DELETE) {
				String approveStatus = hrIncrementReqRepo.getApproveStatus(ir.INCREMENT_REQ_NO);
				if (!approveStatus.equalsIgnoreCase("A")) {
					hrIncrementReqRepo.deleteById(ir.INCREMENT_REQ_NO);
				} else {
					throw new IllegalArgumentException("This item already approved. Delete operation forbidden.");
				}
			} else {
				if (ir.SQL_STATE == Model.SQL_STATE_INSERT) {
					modelService.bindAccessInfoWithNoWhenInsert(ir);
					if (ir.INCREMENT_REQ_ID == null || ir.INCREMENT_REQ_ID == "") {
						ir.INCREMENT_REQ_ID = hr1308Dao.getReqId();
					}
				}
				modelService.save(hrIncrementReqRepo, ir);
			}
		}
		return data;
	}

}
