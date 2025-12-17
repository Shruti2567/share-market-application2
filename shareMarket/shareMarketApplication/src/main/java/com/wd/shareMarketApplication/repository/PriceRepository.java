package com.wd.shareMarketApplication.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wd.shareMarketApplication.entity.Price;

public interface PriceRepository extends JpaRepository<Price,String>{

	
	
//	@Transactional
//	@Modifying
//	@Query(value="UPDATE app_user SET PASSWORD= :password where email=:email",nativeQuery=true)
//	int updatePassword(@Param("email") String email , @Param("password")String password) ;
	
	
}
