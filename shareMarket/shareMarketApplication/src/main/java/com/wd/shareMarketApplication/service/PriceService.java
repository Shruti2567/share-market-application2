package com.wd.shareMarketApplication.service;

import java.util.List;

import com.wd.shareMarketApplication.model.StockPrice;

public interface PriceService {

	public void addPrice(double newPrice, String companyId) ;

	
	List<StockPrice> assignCurrentPrice() ;

}
