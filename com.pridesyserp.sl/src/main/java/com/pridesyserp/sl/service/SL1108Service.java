package com.pridesyserp.sl.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlDelSchedule;
import com.pridesyserp.sl.jpa.repo.SlDelScheduleRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SL1108Service {
	private final ModelService modelService;
	private final SlDelScheduleRepo scheduleRepo;

	@Transactional
	public List<Map<String, Object>> saveSchedule(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(scheduleRepo, request, SlDelSchedule.class);
		return response;
	}

	@Transactional
	public Map<String, Object> updateBillSend(Map<String, Object> request) {
		try {
			Long trnNo = Long.valueOf(request.get("TRN_NO").toString());
			Long sendByFlag = Long.valueOf(request.get("SendByFlag").toString());
			Long billSendByNo = request.containsKey("BILL_SEND_BY_NO")
					? Long.valueOf(request.get("BILL_SEND_BY_NO").toString())
					: null;

			if (sendByFlag == 1) {
				scheduleRepo.updateBillSendByFlag1(trnNo, billSendByNo);
			} else {
				scheduleRepo.updateBillSendByFlag0(trnNo);
			}

			request.put("status", "success");
		} catch (Exception e) {
			request.put("status", "error");
			request.put("message", e.getMessage());
		}
		return request;
	}

	@Transactional
	public Map<String, Object> updateBillRcv(Map<String, Object> request) {
		try {
			Long trnNo = Long.valueOf(request.get("TRN_NO").toString());
			Long rcvByFlag = Long.valueOf(request.get("rcvByFlag").toString());

			if (rcvByFlag == 1) {
				scheduleRepo.updateBillRcvFlag1(trnNo);
			} else {
				scheduleRepo.updateBillRcvFlag0(trnNo);
			}

			request.put("status", "success");
		} catch (Exception e) {
			request.put("status", "error");
			request.put("message", e.getMessage());
		}

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/d/yyyy h:mm:ss a");
		LocalDateTime now = LocalDateTime.now();
		String formattedTime = now.format(formatter);
		request.put("BILL_RCV_TIME", formattedTime);
		return request;
	}

}
