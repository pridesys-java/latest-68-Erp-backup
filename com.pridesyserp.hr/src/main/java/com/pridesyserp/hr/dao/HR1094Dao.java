/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HRlineDto;
import com.pridesyserp.hr.dto.Hr1040Dto;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public interface HR1094Dao extends BaseDao {

    HRlineDto save(HRlineDto faultManagement);
}
