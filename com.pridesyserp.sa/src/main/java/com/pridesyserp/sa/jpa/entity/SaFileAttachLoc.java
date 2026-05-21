/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SA_FILEATTACH_LOC")
public class SaFileAttachLoc extends Model {
    
    @Id
    @Column(updatable = false)
    public Long SA_FILE_ATTACH_NO;

    @Column
    public Long SUBMENU_NO;
    
    @Column
    public String FILE_LOC;

    @Column
    public String DIRC;

    @Column
    public Date EFFECTIVE_DATE;

    
}
