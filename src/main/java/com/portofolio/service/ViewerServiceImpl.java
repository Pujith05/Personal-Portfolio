package com.portofolio.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portofolio.entity.Viewer;
import com.portofolio.repository.ViewerRepository;


@Service
public class ViewerServiceImpl implements ViewerService 
{
	
	
	@Autowired
    private ViewerRepository viewerRepository;
	
	@Autowired
    private EmailService emailService;

    @Override
    public List<Viewer> getAllViewers() {
        // Retrieves all Viewer records from the database
        return viewerRepository.findAll();
    }

	@Override
	public void remove(int id) {
		
		
		viewerRepository.deleteById(id);
		
	}

	@Override
	public Boolean addViewer(Viewer viewer) {
		
		Viewer added=viewerRepository.save(viewer);
		
		if(added!=null)
		{
			// Send email notification
	        emailService.sendViewerAddedEmail(viewer.getEmail(), viewer.getName(),viewer.getPassword());
			return true;
		}
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Viewer authenticateViewer(String email, String password) {
        Viewer viewer = viewerRepository.findByEmail(email); // Fetch viewer by email
        if (viewer != null && viewer.getPassword().equals(password)) {
            return viewer; // Return the viewer if password matches
        }
        return null; // Return null if authentication fails
    }

}
