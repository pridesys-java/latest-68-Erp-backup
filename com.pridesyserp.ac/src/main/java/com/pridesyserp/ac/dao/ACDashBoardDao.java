/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.DashBoard;
import java.util.List;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface ACDashBoardDao extends BaseDao {

    Map getTotalDrCrVoucher(DashBoard data);

    Map procApprovalStatus(DashBoard data);

    Map procAccountsReceivable(DashBoard data);

    Map procAccountsPayable(DashBoard data);

    Map procCashReceived(DashBoard data);

    Map procCashPayment(DashBoard data);

    Map procEmpAttendenceHistory(DashBoard data);

    Map procEmpLEaveHistory(DashBoard data);

    Map procEmpNoticeHistory(DashBoard data);

    Map procTradePayblePaid(DashBoard data);

    Map procTradeReceivablePayble(DashBoard data);
    
   

}
