package com.wd.shareMarketApplication.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wd.shareMarketApplication.entity.Company;
import com.wd.shareMarketApplication.entity.Price;
import com.wd.shareMarketApplication.model.StockPrice;
import com.wd.shareMarketApplication.repository.CompanyRepository;
import com.wd.shareMarketApplication.repository.PriceRepository;
import com.wd.shareMarketApplication.service.PriceService;
import com.wd.shareMarketApplication.utility.IdGenerator;
import com.wd.shareMarketApplication.validator.PriceValidator;

@Service
public class PriceServiceImpl implements PriceService {

	@Autowired
	private PriceRepository priceRepository;

	@Autowired
	private CompanyRepository companyRepository;
	
	@Autowired
	private PriceValidator priceValidator;

	@Override
	public void addPrice(double newPrice, String companyId) {
		Price price = new Price();
		price.setId(IdGenerator.generatePriceId());
		price.setCompany_id(companyId);
		price.setPrice(newPrice);
		price.setCreatedAt(LocalDateTime.now());
		if (priceValidator.priceValidator(newPrice)) {
			priceRepository.save(price);
		}
	}
	@Override
	public List<StockPrice> assignCurrentPrice() {
		List<Price> prices = priceRepository.findAll();
		List<Company> companies = companyRepository.findAll();
		List<StockPrice> stockPrices = new ArrayList<>();
		for (Company company : companies) {
			Price latestPrice = null;
			for (Price price : prices) {
				if (price.getCompany_id().equals(company.getCompany_id())) {
					if (latestPrice == null) {
						latestPrice = price;
					} else if (price.getCreatedAt().isAfter(latestPrice.getCreatedAt())) {
						latestPrice = price;
					}
				}
			}
			if (latestPrice != null) {
				StockPrice stockPrice = new StockPrice();
				stockPrice.setCompanyId(company.getCompany_id());
				stockPrice.setCompanyName(company.getCompany_name());
				stockPrice.setPrice(latestPrice.getPrice());

				stockPrices.add(stockPrice);
			}
		}
		return stockPrices;
	}

}
