/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.mk.dao;

import java.util.Map;
import org.springframework.stereotype.Repository;
import com.pridesyserp.mk.jpa.entity.MkOrgFollowupSch;

/**
 * @author Md. Meher Dewan on 18 November 2025
 */

@Repository
public interface Mk1001Dao extends BaseDao {

	void followupSchPreInsert(Map<String, Object> request, MkOrgFollowupSch master);

	void followupSchPreUpdate(Map<String, Object> request, MkOrgFollowupSch master);

}
