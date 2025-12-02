package com.portofolio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.portofolio.entity.Cart;
import com.portofolio.entity.User;
import com.portofolio.service.CartService;
import com.portofolio.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController 
{
	
	@Autowired
	private UserService userService;
	
	
	@Autowired
	private CartService cartService;
	
	@Autowired
	private HttpSession session;
	
	@GetMapping("/")
	public String getLoginPage()
	{
		return "login";
	}
	
	@GetMapping("/login")
	public String getLoginPageByClick()
	{
		return "login";
	}
	
	@PostMapping("/login")
	public String userLogin(@ModelAttribute("user") User user, Model model, HttpSession session) 
	{
	    Boolean status = userService.checkEmail(user.getEmail());

	    if (status) {
	        // Assuming you have a list of cart items for the user
	        List<Cart> cartItems = cartService.getAll(); // Get all cart items
	        session.setAttribute("email", user.getEmail());
	        model.addAttribute("cartItems", cartItems); // Add cart items to the model
	        
	        System.out.println(cartItems.toString()+" "+user.getEmail());
	        
	        return "dashboard"; // Return the name of the JSP view to be rendered
	    }

        return "credentialswrong"; // Return null if authentication fails
	}

	
	

}
