package com.wd.shareMarketApplication.utility;

import java.util.Random;

public class IdGenerator {

	public static String generatePriceId() {
		Random random = new Random();
		int randomNumber = random.nextInt(999);
		return "P"+randomNumber ;
	}

}
