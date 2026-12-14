package com.cocoa.service;

import java.util.List;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cocoa.domain.PurchaseDTO;
import com.cocoa.domain.PurchaseVO;
import com.cocoa.mapper.EpisodeMapper;
import com.cocoa.mapper.PurchaseMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j;

@RequiredArgsConstructor
@Service
@Log4j
public class PurchaseServiceImpl implements PurchaseService {

	private final PurchaseMapper purchaseMapper;
	private final EpisodeMapper episodeMapper;

	@Override
	@Transactional(readOnly = true)
	public List<PurchaseVO> getPurchasedEpisodesByUserId(String userId) {
		return purchaseMapper.getPurchasedEpisodesByUserId(userId);
	}
	
	
	@Override
	@Transactional(readOnly = true)
	public List<Integer> getPurchasedEpisodeIdsByUserId(String userId) {
		log.info(userId);
		return purchaseMapper.getPurchasedEpisodeIdsByUserId(userId);
	}

	@Transactional
	@Override
	public int insertPurchase(String userId,int epId) {

		// 1. 이미 구매한 에피소드인지 확인
        if (purchaseMapper.existsPurchase(userId, epId)) {
            log.info("이미 구매한 에피소드입니다.");
            return 0;
        }

        // 2. 에피소드 가격 조회
        Integer price = episodeMapper.selectPriceByEpId(epId);

        if (price == null || price <= 0) {
            log.info("존재하지 않거나 잘못된 에피소드 가격입니다.");
            return 0;
        }

        // 3. 구매 DTO 생성
        PurchaseDTO p = new PurchaseDTO();
        p.setUserId(userId);
        p.setEpId(epId);

        // 4. 코코아 차감
        int updated = purchaseMapper.decreaseCocoa(userId, price);

        if (updated == 0) {
            log.info("코코아 잔액이 부족합니다.");
            return 0;
        }

        // 5. 구매 내역 INSERT
        // INSERT 실패 시 예외 발생 → 전체 트랜잭션 롤백
        purchaseMapper.insertPurchase(p);

        log.info("에피소드 구매 성공 : "+userId+", "+ epId);

        return 1;
		
		
		
		
	}

}
