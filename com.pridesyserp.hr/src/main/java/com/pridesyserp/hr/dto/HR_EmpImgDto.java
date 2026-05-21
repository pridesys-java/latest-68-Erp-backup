/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dto;

import java.sql.Blob;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author LENOVO
 */
public class HR_EmpImgDto extends Model {
    public Long EMP_NO ;
    public MultipartFile EMP_PHOTO ;    
    public MultipartFile EMP_SIGN ;
  

}
