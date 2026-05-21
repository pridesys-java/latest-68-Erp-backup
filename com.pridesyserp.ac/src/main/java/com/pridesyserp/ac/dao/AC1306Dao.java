/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.jpa.entity.AcMoneyadjustMstr;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Kawshik Banerjee
 */
@Repository
public interface AC1306Dao extends BaseDao {
    public boolean deleteByData(AcMoneyadjustMstr data);
    public String  generateId(AcMoneyadjustMstr data);
}
