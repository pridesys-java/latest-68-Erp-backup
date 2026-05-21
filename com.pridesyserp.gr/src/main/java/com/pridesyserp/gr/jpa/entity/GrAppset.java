package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_APPSET")
public class GrAppset extends Model {

	@Id
	@Column(updatable = false)
	public Long APPSET_NO;

	@Column
	public Long BU_NO;

	@Column
	public String SUBMENU_ID;

	@Column
	public Double ORDER_SL;

	@Column
	public Double START_STATUS_NO;

	@Column
	public Double LAST_STATUS_NO;

	@Column
	public Long APP_PROCESSTYPE_NO;

	@Column
	public Double USER_PERMISSION_TYPE;

	@Transient
	List<GrAppsetdtl> GR_APPSETDTL;

}
