/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao;

import java.util.List;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public interface AC1056Dao  extends BaseDao {

 void updateBudgetAccept(Long budgetTransNo, String p_accept_comments, Long empNo, Long flag,Long companyNo );
}
