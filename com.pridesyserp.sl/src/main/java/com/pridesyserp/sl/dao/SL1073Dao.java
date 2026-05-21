/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao;

import com.pridesyserp.sl.jpa.entity.SlPi;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface SL1073Dao extends BaseDao {

    Map saveApproveFlag(SlPi master);

    Map procCreateLc(SlPi master);

}
