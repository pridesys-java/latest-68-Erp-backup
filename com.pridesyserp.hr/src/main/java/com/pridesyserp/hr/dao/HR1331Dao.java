/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.dto.HR1013Dto;
import com.pridesyserp.hr.jpa.entity.HrFstran;

import java.util.Map;

/**
 *
 * HR_1013 Leave Application
 */

public interface HR1331Dao extends BaseDao {

 void postInsertFstran1331(HrFstran fsTran);

}
