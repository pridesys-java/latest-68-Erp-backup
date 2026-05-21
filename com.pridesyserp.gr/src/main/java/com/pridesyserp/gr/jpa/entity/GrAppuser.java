package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_APPUSER")
public class GrAppuser extends Model {

	@Id
	@Column(updatable = false)
	public Long APPUSER_NO;

	@Column
	public Long APPSETDTL_NO;

	@Column
	public Long USER_NO;

	@Column
	public Long IF_SHOW_ALL_DATA;

	@Column
	public Long MAIL_FLAG;

	@Column
	public Long MSG_BOX_FLAG;

	@Column
	public Long NOTIFICATION_FLAG;

}
