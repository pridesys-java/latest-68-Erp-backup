/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public interface AC1330Service {
	List<Map<String, Object>> save(List<Map<String, Object>> data);
}
