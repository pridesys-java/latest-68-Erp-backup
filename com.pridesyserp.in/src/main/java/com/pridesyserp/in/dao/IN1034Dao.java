/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.dto.IN1034Dto;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1034Dao extends BaseDao {

    Map procItemTrack(IN1034Dto data);

    Map procBankDataDelete();

    Map procBstockAdjustment();

    Map procBatch(IN1034Dto data);

}
