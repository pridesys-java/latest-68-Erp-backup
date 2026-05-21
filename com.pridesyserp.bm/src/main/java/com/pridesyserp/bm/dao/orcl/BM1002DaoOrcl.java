/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.bm.dao.orcl;

import com.pridesyserp.bm.dao.BM1002Dao;
import com.pridesyserp.bm.jpa.entity.BmEmail;
import com.pridesyserp.core.config.AppConfig;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CoreFileService;
import com.pridesyserp.core.utils.ParserUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author Asif Ahmed on 18-Dec-2022
 */
@Repository
public class BM1002DaoOrcl implements BM1002Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Autowired
    CoreFileService fileService;

    @Autowired
    public BM1002DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Long procSaveEmail(BmEmail bmEmail) {

        Map<String, Object> param = new HashMap();
        param.put("P_SUBJ", bmEmail.MAIL_SUBJECT);
        param.put("P_BODY", bmEmail.MAIL_BODY);
        param.put("P_URGENT", bmEmail.URGENT);
        param.put("P_PARENT_MSG_NO", null);
        param.put("P_MSG_TYPE", null);
        param.put("P_DRAFT", bmEmail.DRAFT);
        param.put("P_DONT_SAVE_IN_OUTBOX", null);
        param.put("P_REF_NO", bmEmail.REFERENCE_NO);

        Map emailInsResult = spRepo.callProcedure(null, "PS_BM1002_INS_MSG", param);

        Long MSG_NO = ParserUtils.getLong(emailInsResult, "P_OUT_MSG_NO");

        Map<Long, String> emailSendingList = new HashMap<Long, String>();

        bmEmail.TO_LIST.forEach(el -> emailSendingList.put(el, "T"));
        bmEmail.CC_LIST.forEach(el -> emailSendingList.put(el, "C"));
        bmEmail.BCC_LIST.forEach(el -> emailSendingList.put(el, "B"));

        for (Map.Entry<Long, String> emailEntry : emailSendingList.entrySet()) {

            Map<String, Object> sendToParam = new HashMap();
            sendToParam.put("P_MSGNO", MSG_NO);
            sendToParam.put("P_MSG_TO", emailEntry.getKey());
            sendToParam.put("P_MSG_TO_EX", null);
            sendToParam.put("P_RECP_FLAG", emailEntry.getValue());
            sendToParam.put("P_SEND_AS", "I");

            Map sendToResult = spRepo.callProcedure(null, "PS_BM1002_INS_MSGTO", sendToParam);
            System.out.println(ParserUtils.getString(sendToResult, "P_OUT_MSG"));
        }

//        if (bmEmail.ATTACHMENT_LIST != null) {
//            for (MultipartFile file : bmEmail.ATTACHMENT_LIST) {
//                fileService.uploadFile(AppConfig.getFILE_DIR(), file);
//                Map<String, Object> fileParams = new HashMap();
//                fileParams.put("P_MSGNO", MSG_NO);
//                fileParams.put("P_FILE_NO", MSG_NO);
//                fileParams.put("P_FILE_NAME", file.getName());
//                fileParams.put("P_FILE_SIZE", file.getSize());
//                //fileParams.put("P_FILE_EXT", file);
//
//                Map fileSaveResult = spRepo.callProcedure(null, "PS_BM1002_INS_MSGATTACHMENT", fileParams);
//                System.out.println(ParserUtils.getString(fileSaveResult, "P_OUT_MSG"));
//            }
//        }
        return MSG_NO;
    }

    @Override
    public String procUpdateEmail(BmEmail bmEmail) {

        Map<String, Object> params = new HashMap();
        params.put("P_MSG_BOX_STATUS", bmEmail.MSG_BOX_STATUS);
        params.put("P_MSGTO_NO", bmEmail.MSGTO_NO);
        params.put("P_MSG_NO", bmEmail.MSG_NO);
        params.put("P_ctrl_action", bmEmail.ctrl_action);
        params.put("P_READ_FLG", bmEmail.READ_FLG);
        params.put("P_MARK_AS", bmEmail.MARK_AS);
        params.put("P_MSGFOLDER_NO", bmEmail.MSGFOLDER_NO);
        params.put("P_DEL_STAT", bmEmail.DEL_STAT);
        params.put("P_READ_ON", bmEmail.READ_ON);
        params.put("P_BODY", bmEmail.BODY);
        params.put("P_SUBJ", bmEmail.SUBJ);
        params.put("P_DRAFT_FLAG", bmEmail.DRAFT_FLAG);
        params.put("P_SEND_FLAG", bmEmail.SEND_FLAG);

        Map emailInsResult = spRepo.callProcedure(null, "PS_BM1002_MSG_BOX_UPDATE", params);
//        Long MSG_NO = ParserUtils.getLong(emailInsResult, "P_OUT_MSG_NO");

        StringBuilder sql = new StringBuilder();
        sql.append(" DELETE FROM BM_MSGTO WHERE MSG_NO = :P_MSG_NO");
        db.update(sql.toString(), params);

        Map<Long, String> emailSendingList = new HashMap<Long, String>();

        bmEmail.TO_LIST.forEach(el -> emailSendingList.put(el, "T"));
        bmEmail.CC_LIST.forEach(el -> emailSendingList.put(el, "C"));
        bmEmail.BCC_LIST.forEach(el -> emailSendingList.put(el, "B"));

        for (Map.Entry<Long, String> emailEntry : emailSendingList.entrySet()) {

            Map<String, Object> sendToParam = new HashMap();
            sendToParam.put("P_MSGNO", bmEmail.MSG_NO);
            sendToParam.put("P_MSG_TO", emailEntry.getKey());
            sendToParam.put("P_MSG_TO_EX", null);
            sendToParam.put("P_RECP_FLAG", emailEntry.getValue());
            sendToParam.put("P_SEND_AS", bmEmail.MSG_BOX_STATUS);

            Map sendToResult = spRepo.callProcedure(null, "PS_BM1002_INS_MSGTO", sendToParam);
            System.out.println(ParserUtils.getString(sendToResult, "P_OUT_MSG"));
        }

//        if (bmEmail.ATTACHMENT_LIST != null) {
//            for (MultipartFile file : bmEmail.ATTACHMENT_LIST) {
//                fileService.uploadFile(AppConfig.getFILE_DIR(), file);
//                Map<String, Object> fileParams = new HashMap();
//                fileParams.put("P_MSGNO", MSG_NO);
//                fileParams.put("P_FILE_NO", MSG_NO);
//                fileParams.put("P_FILE_NAME", file.getName());
//                fileParams.put("P_FILE_SIZE", file.getSize());
//                //fileParams.put("P_FILE_EXT", file);
//
//                Map fileSaveResult = spRepo.callProcedure(null, "PS_BM1002_INS_MSGATTACHMENT", fileParams);
//                System.out.println(ParserUtils.getString(fileSaveResult, "P_OUT_MSG"));
//            }
//        }
        return "Updated successfully";
    }

    @Override
    public Map saveEmailAttachment(String FILE_EXT, String FILE_NAME, String FILE_DESC, String MIME_TYPE, Long FILE_SIZE, Long MSG_NO, MultipartFile file) {
        String fileName = null;

        try {
            byte[] checkFile = file.getBytes();
////        return Arrays.equals(array, empty);
            if (!(checkFile.length == 0)) {
                fileName = fileService.uploadFile(AppConfig.getFILE_DIR(), file);
            }
        } catch (Exception ex) {
            System.out.println(ex.getCause());
        }

        String FILE_NO = db.queryForObject(" SELECT BMS.S_BM_MSGATTACHMENT.nextval  FROM DUAL ", new HashMap<>(), String.class);

        Map<String, Object> fileParams = new HashMap();
        fileParams.put("P_MSGNO", MSG_NO);
        fileParams.put("P_FILE_NO", Long.parseLong(FILE_NO));
        fileParams.put("P_FILE_NAME", FILE_NAME);
        fileParams.put("P_FILE_SIZE",  fileName != null ? file.getSize() : FILE_SIZE);
        fileParams.put("P_FILE_EXT", FILE_EXT);
        fileParams.put("P_FILE_DESC", fileName != null ? fileName : FILE_DESC);

        Map result = spRepo.callProcedure(null, "PS_BM1002_INS_MSGATTACHMENT", fileParams);
        System.out.println(ParserUtils.getString(result, "P_OUT_MSG"));
        return result;
    }

    @Override
    public String removeAttachmentInfo(String fileName) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        params.put("FILE_DESC", fileName);

        sql.append(" DELETE FROM BM_MSGATTACHMENT WHERE FILE_DESC = :FILE_DESC");
        db.update(sql.toString(), params);
        return "";
    }

}
