package com.wzy.mall.mallsearch.service;

import com.wzy.mall.mallsearch.vo.SearchParam;
import com.wzy.mall.mallsearch.vo.SearchResult;

public interface MallSearchService {

    SearchResult search(SearchParam param);
}
