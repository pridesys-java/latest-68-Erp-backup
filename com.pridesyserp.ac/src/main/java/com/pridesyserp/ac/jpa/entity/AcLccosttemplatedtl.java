/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name = "AC_LCCOSTTEMPLATEDTL")
public class AcLccosttemplatedtl extends Model{
    
    @Id
    @Column
    public Long LCCOSTTEMPLATEDTL_NO;
        
    @Column
    public Long LCCOSTTEMPLATE_NO;
        
    @Column
    public Long LCCOSTHEAD_NO;
        
    @Column
    public Long DEAFULT_VALUE;
        
    @Column
    public Long DEAFULT_VALUE_PCT;
        

    
}
