/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InPurdocacceptance;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1038Dao extends BaseDao {

    void procPreUpdate(InPurdocacceptance master);

    void procPostUpdate(InPurdocacceptance master);
    
    Map savePostVoucher(InPurdocacceptance master);

}
