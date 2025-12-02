package com.portofolio.service;

import java.util.List;

import com.portofolio.entity.Cart;

public interface CartService {
	
	
	List<Cart> getAll();
	
	void deleteById(int id);
	
	Boolean addCartItem(Cart cart);

}
