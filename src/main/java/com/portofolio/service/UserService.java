package com.portofolio.service;

import com.portofolio.entity.User;

public interface UserService {
	
	Boolean insertUser(User user);
	
	Boolean checkEmail(String email);
	
	long getId(String email);

}
