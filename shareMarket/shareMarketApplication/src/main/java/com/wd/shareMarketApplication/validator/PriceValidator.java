package com.wd.shareMarketApplication.validator;

import org.springframework.stereotype.Component;

@Component
public class PriceValidator {

	public boolean priceValidator( double newPrice)
	{
		boolean sucess=false ;
	
			String priceOfCompany= String.valueOf(newPrice) ;
			if (priceOfCompany.isEmpty() || priceOfCompany==null) {
				throw new RuntimeException("Please Enter Price") ;
			}
			else {
				sucess=true ;
			}
		return sucess ;
	}
}
