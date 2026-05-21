/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.*;

/**
 *
 * @author Md. Meher Dewan
 */

@Entity
@Table(name = "AC_CHART_REFLIST")
public class AcChartReflist extends Model {

	@Id
	@Column(updatable = false)
	public Long REFLIST_NO;

	@Column
	public Long ACC_NO;

	@Column
	public Long REF_NO;
	
	@Column
	@Transient
	public String REF_NAME;

}
