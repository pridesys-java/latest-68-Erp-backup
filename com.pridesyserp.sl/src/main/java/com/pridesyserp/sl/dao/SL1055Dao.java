/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao;

import com.pridesyserp.sl.jpa.entity.SlOrder;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface SL1055Dao extends BaseDao {
 Map getCutHistory(SlOrder master);
  Map procGetPrice(SlOrder master);
}
