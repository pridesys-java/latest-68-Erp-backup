/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.bm.dao;

import com.pridesyserp.bm.jpa.entity.BmEmail;
import java.util.Map;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author Asif Ahmed on 18-Dec-2022
 */
public interface BM1002Dao extends BaseDao {

    Long procSaveEmail(BmEmail bmEmail);

    String procUpdateEmail(BmEmail bmEmail);

    String removeAttachmentInfo(String fileName);

    public Map saveEmailAttachment(String FILE_EXT, String FILE_NAME, String FILE_DESC, String MIME_TYPE, Long FILE_SIZE, Long MSG_NO, MultipartFile file);
}
