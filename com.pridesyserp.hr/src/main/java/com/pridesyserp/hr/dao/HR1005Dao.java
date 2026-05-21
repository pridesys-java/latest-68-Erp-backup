/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import com.pridesyserp.hr.jpa.entity.HrSchedulepol;
import java.util.List;

/**
 *
 * HR_1005 Roster Process
 */
public interface HR1005Dao extends BaseDao {

    void processTransfer(HrSchedulepol hrSchedulepol);

    List<HrSchedulepol> rosterCreateManually(List<HrSchedulepol> master);
    HrSchedulepol processAutomatically(HrSchedulepol data);
    HrSchedulepol createSchedule(HrSchedulepol master);
    HrSchedulepol syncHoliday(HrSchedulepol data);

}
