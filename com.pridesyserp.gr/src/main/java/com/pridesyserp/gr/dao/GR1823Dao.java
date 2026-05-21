/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.dao;

import com.pridesyserp.gr.jpa.entity.GrInvoice;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface GR1823Dao extends BaseDao {

Map savePostVoucher(GrInvoice master);
Map getAitSalesInvValue(GrInvoice master);
}


