/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrJobtitle;
import com.pridesyserp.hr.jpa.entity.HrJobtitleGrade;
import java.util.Map;

/**
 *
 * HR_1007 loan /Advance 
 */
public interface HR1020Dao extends BaseDao {
    boolean deleteByData(HrJobtitle data);
    boolean saveHrJobtitleGrade(HrJobtitleGrade data);
    boolean updateHrJobtitleGrade(HrJobtitleGrade data);
}
