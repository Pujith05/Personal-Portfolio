package com.portofolio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portofolio.entity.User;
import com.portofolio.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepository;
	
	
	@Override
	public Boolean insertUser(User user) {
	
		User regisUser=userRepository.save(user);
		
		if(regisUser!=null)
		{
			return true;
		}
		return false;
	}


	@Override
	 public Boolean checkEmail(String email) {
        // Use the repository to check if the email exists
        return userRepository.existsByEmail(email);
    }


	@Override
	public long getId(String email) {
	        User user = userRepository.findByEmail(email);
	        if (user != null) 
	        {
	            return user.getId(); // Return the user's ID if found
	        } 
	        
	        return 0;
	}

}
