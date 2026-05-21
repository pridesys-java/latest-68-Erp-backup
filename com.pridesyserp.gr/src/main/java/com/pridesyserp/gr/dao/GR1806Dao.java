/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.dao;

import com.pridesyserp.gr.jpa.entity.GrImport;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface GR1806Dao extends BaseDao {

void procCurrentStatus(GrImport master);

Map savePostVoucher(GrImport master);
}

