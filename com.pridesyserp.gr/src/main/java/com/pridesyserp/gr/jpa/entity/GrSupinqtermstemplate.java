package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_SUPINQTERMSTEMPLATE")
public class GrSupinqtermstemplate extends Model {

	@Id
	@Column(updatable = false)
	public Long SUPINQTERMSTEMPLATE_NO;

	@Column
	public String SUPINQTERMSTEMPLATE_ID;

	@Column
	public String TEMPLATE_NAME;

	@Transient
	public List<GrSupinqtermstemplatedtl> GR_SUPINQTERMSTEMPLATEDTL;

}
