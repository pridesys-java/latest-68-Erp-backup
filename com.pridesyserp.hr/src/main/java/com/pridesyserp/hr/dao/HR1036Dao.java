/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrTransfer;
import java.util.Map;

/**
 *
 * HR_1036 Transfer/Promotion
 */
public interface HR1036Dao extends BaseDao {

    HrTransfer saveProcessTransfer(HrTransfer master);

    HrTransfer processMassEntry(HrTransfer data);

    Map processDelete(HrTransfer data);

    Map getEmpGrossBasic(HrTransfer data);
}
