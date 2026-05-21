/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.Moneypay;
import com.pridesyserp.ac.model.MoneypayDist;
import com.pridesyserp.ac.model.Moneypaydtl;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface AC1282Dao {

    Moneypay saveMoneypay(Moneypay data);

    Moneypaydtl saveMoneypaydtl(Moneypaydtl data);

    MoneypayDist saveMoneypayDist(MoneypayDist data);

    String moneyPayDelete(Long moneReqNo);

    Map saveProcessVoucher(Moneypay master);

}
