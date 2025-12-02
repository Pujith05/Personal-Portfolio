package com.portofolio.controller;

import com.portofolio.entity.Cart;
import com.portofolio.entity.Viewer;
import com.portofolio.service.CartService;
import com.portofolio.service.UserService;
import com.portofolio.service.ViewerService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ViewerController {

    @Autowired
    private ViewerService viewerService;

	@Autowired
	private UserService userService;
	
	@Autowired
	private HttpSession session;
	
	@Autowired
	private CartService cartService;
	
	
    @GetMapping("/cart/Viewers")
    public String getAllViewers(Model model) {
        List<Viewer> viewersList = viewerService.getAllViewers(); // Fetch all viewers
        
        System.out.println(viewersList.toString());
        model.addAttribute("viewersList", viewersList); // Add to model
        return "Viewers"; // Return the JSP view name
    }
    
    
    @GetMapping("/Viewers")
    public String getAllViewers2(Model model) {
        List<Viewer> viewersList = viewerService.getAllViewers(); // Fetch all viewers
        
        System.out.println(viewersList.toString());
        model.addAttribute("viewersList", viewersList); // Add to model
        return "Viewers"; // Return the JSP view name
    }
    
    @GetMapping("removeViewer")
    public String removeViewerById2(@RequestParam("id") int id,Model model)
    {
    	viewerService.remove(id);
    	
    	 List<Viewer> viewersList = viewerService.getAllViewers(); // Fetch all viewers
         
         System.out.println(viewersList.toString());
         model.addAttribute("viewersList", viewersList); // Add to model
         return "Viewers"; // Return the JSP view name
    }
    
    
    
    @GetMapping("cart/removeViewer")
    public String removeViewerById(@RequestParam("id") int id,Model model)
    {
    	viewerService.remove(id);
    	
    	 List<Viewer> viewersList = viewerService.getAllViewers(); // Fetch all viewers
         
         System.out.println(viewersList.toString());
         model.addAttribute("viewersList", viewersList); // Add to model
         return "Viewers"; // Return the JSP view name
    }
    
    @GetMapping("/addViewer")
    public String getAddViewerForm()
    {
    	return "add_viewer";
    }
    
    @PostMapping("addViewer")
    public String addViewer(@ModelAttribute("viewer") Viewer viewer,Model model)
    {
    	
    	 String email = (String) session.getAttribute("email");
 	    long id = userService.getId(email);
 	    
 	    viewer.setUser_id((int)id);
    	
    	Boolean status=viewerService.addViewer(viewer);
    	
    	if(status)
    	{
    		List<Viewer> viewersList = viewerService.getAllViewers(); // Fetch all viewers
            
            System.out.println(viewersList.toString());
            model.addAttribute("viewersList", viewersList); // Add to model
            return "Viewers"; // Return the JSP view name
    		
    	}
    	
    	return "failuer";
    }
    
    
    
    
    @GetMapping("/viewerLogin")
    public String getViewerLoginPage()
    {
    	return "viewerLoginPage";
    }
    
    
    
    
    @PostMapping("/viewlogin")
    public String authenticateViewer(String email, String password,Model model) 
    {
        Viewer viewer = viewerService.authenticateViewer(email, password); // Fetch viewer by email
        if (viewer != null && viewer.getPassword().equals(password)) 
        {
        	
        	List<Cart> cartItems = cartService.getAll(); // Get all cart items

    		model.addAttribute("cartItems", cartItems); // Add cart items to the model
    		
            return "viewerdashboard"; // Return the viewer if password matches
        }
        return "credentialswrong"; // Return null if authentication fails
    }    
    
    
}

