/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR136Dto;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import java.util.Map;

/**
 *
 * @author LENOVO
 */

public interface HR1136Dao extends BaseDao {

 HR136Dto saveTransfer(HR136Dto hrTransfer);
 Map getValidationIncrRecord(HrTransfer data);
 HrTransfer processDelete(HrTransfer data);
 HR136Dto saveProcessTransfer(HR136Dto master);

    public HrTransfer runPostProc(HrTransfer data);
}
