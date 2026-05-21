/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao;

import com.pridesyserp.sl.jpa.entity.SlReturn;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface SL1022Dao extends BaseDao {
    Map savePostVoucher(SlReturn master);

   
}

