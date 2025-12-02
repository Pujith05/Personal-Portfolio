package com.portofolio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.portofolio.entity.Cart;
import com.portofolio.service.CartService;
import com.portofolio.service.UserService;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
@Controller
public class CartController {
	

	@Autowired
	private CartService cartService;
	

	@Autowired
	private UserService userService;
	
	@Autowired
	private HttpSession session;
	
	@PostMapping("/cart/removeItem")
	public String deleteItemById(@RequestParam("itemId") int id,Model model)
	{
		System.out.println(id);
		
		cartService.deleteById(id);
		
		List<Cart> cartItems = cartService.getAll(); // Get all cart items

		model.addAttribute("cartItems", cartItems); // Add cart items to the model
        
        
        return "dashboard"; // Return the name of the JSP view to be rendered
	}
	
	
	
	@GetMapping("/home")
	public String getItemPage(Model model)
	{
		 List<Cart> cartItems = cartService.getAll(); // Get all cart items
	        model.addAttribute("cartItems", cartItems); // Add cart items to the model
		return "dashboard";
	}
	
	


	@GetMapping("/cart/add")
	public String addItemPage()
	{
		return "cart_add";
	}
	
	@PostMapping("/cart/add")
	public String addItemCart(
	        @ModelAttribute("cart") Cart cart,
	        @RequestParam("image") MultipartFile imageFile,
	        Model model) {
	    
	    String email = (String) session.getAttribute("email");
	    
	    long id = userService.getId(email);
	    cart.setUser_id((int) id);

	    // Check if the image file is not empty
	    if (!imageFile.isEmpty()) {
	        try {
	            // Define the path where the image will be saved
	            String uploadDir = "src/main/resources/static/images/"; // Adjust this path based on your project structure
	            String fileName = imageFile.getOriginalFilename();
	            Path filePath = Paths.get(uploadDir + fileName);
	            
	            // Create directories if they don’t exist
	            Files.createDirectories(filePath.getParent());
	            
	            // Save the file to the file system
	            Files.write(filePath, imageFile.getBytes());
	            
	            // Set the image URL to be stored in the database (relative to your resources/static/images)
	            cart.setImageUrl("/images/" + fileName);
	        } catch (IOException e) {
	            e.printStackTrace();
	            return "failure"; // Return failure page if there's an error saving the file
	        }
	    }

	    // Add the cart item to the database
	    Boolean status = cartService.addCartItem(cart);

	    if (status) {
	        List<Cart> cartItems = cartService.getAll(); // Get all cart items
	        model.addAttribute("cartItems", cartItems); // Add cart items to the model
	        return "dashboard";
	    }

	    return "failure";
	}

}
