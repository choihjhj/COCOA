package com.cocoa.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.cocoa.domain.WebToonDTO;

public interface SearchMapper {
	public List<WebToonDTO> selectBySearchBox(@Param("keyword") String searchBox);
}
