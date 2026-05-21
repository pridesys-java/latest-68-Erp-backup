/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.TrnDtl;
import java.sql.Date;

import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public interface AC1129Dao extends BaseDao {

    Map postTransactionAll(Date StartDate, Date endDate, Long empNo, Long companyNo, Long postflag);

    Map postTransaction(Date trnDate, Long currBu, Long trnNo, Long empNo, Long companyNo, Long postflag, Date postDate, Long refFlag);

    TrnDtl saveTrnDtl(TrnDtl trnDtl);
}
