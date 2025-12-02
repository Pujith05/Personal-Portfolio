package com.portofolio.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portofolio.entity.Cart;
import com.portofolio.repository.CartRepository;


@Service
public class CartServiceImpl implements CartService {

	
	@Autowired
	private CartRepository cartRepository;
	
	@Override
	public List<Cart> getAll() {
		// TODO Auto-generated method stub
		return cartRepository.findAll();
	}

	@Override
	public void deleteById(int id) {
		
		cartRepository.deleteById(id);
		
	}

	@Override
	public Boolean addCartItem(Cart cart) 
	{
		// TODO Auto-generated method stub
		
		Cart added=cartRepository.save(cart);
		
		if(added!=null)
		{
			return true;
		}
		
		return false;
	}

}
