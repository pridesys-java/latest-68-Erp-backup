/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao;

import com.pridesyserp.sl.jpa.entity.SlNegotiation;
import com.pridesyserp.sl.jpa.entity.SlRealization;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface SL1015Dao extends BaseDao {

    void saveRealizePostInsert(SlRealization master);

    Map processDeleteSlNegotiation(SlNegotiation data);

    Map savePostVoucher(SlNegotiation master);
     Map procGetNegoDescr(SlNegotiation master);

}
