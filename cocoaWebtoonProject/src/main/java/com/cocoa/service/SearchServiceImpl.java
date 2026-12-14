package com.cocoa.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cocoa.domain.WebToonDTO;
import com.cocoa.mapper.SearchMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j;
@Log4j
@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService{
	private final SearchMapper mapper;

	@Override
	@Transactional(readOnly = true)
	public List<WebToonDTO> search(String searchBox){


		// 검색어가 null이거나 공백만 입력된 경우
		if (searchBox == null || searchBox.isBlank()) {
			return List.of();
		}

		// 검색어 앞뒤 공백 제거
		String trimmedKeyword = searchBox.trim();

		log.info("검색어 : '"+trimmedKeyword+"'");

		// 검색 결과 반환
		return mapper.selectBySearchBox(trimmedKeyword);

	}

}
