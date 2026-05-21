/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.jpa.entity;

/**
 *
 * @author Md. Muhaiminul Islam
 */
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "KN_DEMAND_QAINFO")
public class KnDemandQainfo extends Model {

	@Id
	@Column(updatable = false)
	public Long QAINFO_NO;

	@Column(name = "DEMAND_NO")
	public Long DEMAND_NO;

	@Column
	public Long SL_NO;

	@Column
	public String QA_DESC;

	@Column
	public String DESCR;

}
