package com.cocoa.service;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import com.cocoa.mapper.EpisodeMapper;
import com.cocoa.mapper.PurchaseMapper;

@RunWith(MockitoJUnitRunner.class)
public class PurchaseServiceTests {

	@Mock
    private PurchaseMapper purchaseMapper;

    @Mock
    private EpisodeMapper episodeMapper;

    @InjectMocks
    private PurchaseServiceImpl purchaseService;

    private String userId;
    private int epId;

    @Before
    public void setUp() {
        userId = "sss";
        epId = 5;
    }

    /*
     * 이미 구매한 에피소드인지 테스트
     */
    @Test
    public void 이미구매한에피소드_재구매시_실패() {

        // given
        when(purchaseMapper.existsPurchase(userId, epId))
            .thenReturn(true);

        // when
        int result = purchaseService.insertPurchase(userId, epId);

        // then
        assertEquals(0, result);

        // 가격 조회가 실행되지 않았는지 확인
        verify(episodeMapper, never())
            .selectPriceByEpId(epId);

        // 코코아 차감이 실행되지 않았는지 확인
        verify(purchaseMapper, never())
            .decreaseCocoa(anyString(), anyInt());

        // 구매 내역 INSERT가 실행되지 않았는지 확인
        verify(purchaseMapper, never())
            .insertPurchase(any());
    }

}
