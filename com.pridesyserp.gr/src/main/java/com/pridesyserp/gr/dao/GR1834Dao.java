/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.dao;

import com.pridesyserp.gr.jpa.entity.GrSuppdoc;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface GR1834Dao extends BaseDao {

Map savePostVoucher(GrSuppdoc master);

Map procPSuppDocStatus(GrSuppdoc master);
}


