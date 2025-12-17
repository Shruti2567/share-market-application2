package com.wd.shareMarketApplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.wd.shareMarketApplication.service.PriceService;

@Controller
public class PriceController {

	@Autowired
	private PriceService priceService ;
	
	
	@GetMapping("/home")
	public String getHome(Model model, @RequestParam("user-type") String userType) {
//		if (userType!=null) {
//			boolean isAdmin=checkIfUserIsAdmin(principal.getName()) ;
//			model.addAttribute("isAdmin", isAdmin) ;
//			model.addAttribute("listOfStockprice",priceService.assignCurrentPrice()) ;
//			return "home" ;
//		}
//		return null ;
		
		if(userType == null) {
			return "home";
		}
		
		if(userType == "admin") {
			model.addAttribute("listOfStockprice",priceService.assignCurrentPrice()) ;
			return "home";
		}
		
		return "user-home";
	}
	
	@GetMapping("/")
	public String getFirstPage()
	{
		return "redirect:/home" ;
	}
	
	@GetMapping("/update-price/{companyId}")
	public String getUpdatePricePage( @PathVariable String companyId,  Model model) {
	    model.addAttribute("companyId", companyId);
	    return "update-price";
	}
	
	@PostMapping("/update-price")
	public String savePrice( @RequestParam String companyId,  @RequestParam double price, Model model) {
		try {
			 priceService.addPrice(price, companyId);
		}catch (Exception e) {
			model.addAttribute("errorMessage", e.getMessage()) ;
		}
	   
	    return "redirect:/home";
	}
	
	
	/*
	 * @GetMapping("/")
    public String homePage(Model model, Principal principal) {
        if (principal != null) {
            // In a real app, you would fetch user details (including roles) 
            // from your user service based on the principal.getName()
            // For this example, let's assume you have a way to check the role.
            boolean isAdmin = checkIfUserIsAdmin(principal.getName()); 

            model.addAttribute("isAdmin", isAdmin); // Add role information to the model
        }
        
        // Return the same view name regardless of the user's role
        return "home"; 
    }

    // Placeholder method for checking admin status
    private boolean checkIfUserIsAdmin(String username) {
        // Implement your logic to check if the user has the ADMIN role
        // e.g., using a userService or checking Spring Security context details
        return username.equals("adminUser"); 
    }
	 */
	

}
