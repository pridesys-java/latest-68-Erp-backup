/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.*;
import java.sql.Date;
import java.util.List;

/**
 *
 * @author Md. Meher Dewan
 */

@Entity
@Table(name = "AC_BUDGET_ADJUST_MST")
public class AcBudgetAdjustMst extends Model {

	@Id
	@Column
	public Long ADJUSTMST_NO;

	@Column
	public String ADJUST_ID;

	@Column
	public Date ADJ_DATE;

	@Column
	public Long APPROVE_STAT;

	@Column
	public Long BUDGET_NO;

	@Transient
	public List<AcBudgetAdjust> AcBudgetAdjust;

	@PrePersist
	public void onPrePersist() {
		if (this.ADJUSTMST_NO != null) {
			this.ADJUST_ID = String.valueOf("A"+this.ADJUSTMST_NO);
		}
	}
}
