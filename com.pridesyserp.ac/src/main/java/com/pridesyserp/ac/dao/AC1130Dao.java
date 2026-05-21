/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.Moneyreq;
import com.pridesyserp.ac.model.Moneyreqdtl;
import java.sql.Date;

/**
 *
 * @author LENOVO
 */
public interface AC1130Dao {

    Moneyreq saveMoneyreq(Moneyreq data);

    Moneyreqdtl saveMoneyreqdtl(Moneyreqdtl data);

    String moneyReqDelete(Long moneReqNo);

    String getPkId(String prefix,Date date);

    String getcompanyAlias();

}
