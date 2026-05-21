/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.dao;

import com.pridesyserp.gr.jpa.entity.GrBblc;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface GR1802Dao extends BaseDao {

    Map procCreateAmendement(GrBblc master);

    Map procBblcDelete(GrBblc master);

    Map procPendingTaskList(GrBblc master);

    Map procPassApprove(GrBblc master);

    Map procApprove(GrBblc master);

    GrBblc processPromotionMass(GrBblc data);

    Map procNotifyMarchent(Long bblcNo);

}
