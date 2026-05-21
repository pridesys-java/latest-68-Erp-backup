/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.*;
import java.sql.Date;

/**
 *
 * @author Md. Meher Dewan
 */

@Entity
@Table(name = "AC_BUDGET_ADJUST")
public class AcBudgetAdjust extends Model {

	@Id
	@Column
	public Long ADJUST_NO;

	@Column
	public Date ADJ_DATE;

	@Column
	public Long BUDGET_NO;

	@Column
	public Long BUDGETDLT_NO;

	@Column
	public Long OLD_QUARTER_NO;

	@Column
	public String OLD_TITLE;

	@Column
	public Long ACC_NO;

	@Column
	public Long RCV_AMT;

	@Column
	public Long PENDING_AMT;

	@Column
	public Long ADJ_AMT;

	@Column
	public Long NEW_QUARTER_NO;

	@Column
	public String NEW_TITLE;

	@Column
	public Long EXIST_NEW_AMT;

	@Column
	public Long ADJUSTMST_NO;

}
