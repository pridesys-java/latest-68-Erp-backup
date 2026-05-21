/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import java.util.List;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrTransfer;

public interface HR1303Dao extends BaseDao {

	AppResponse saveTransfer(List<HrTransfer> data);

}
