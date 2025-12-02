package com.portofolio.service;

import java.util.List;

import com.portofolio.entity.Viewer;

public interface ViewerService {

	List<Viewer> getAllViewers();
	
	void remove(int id);
	
	Boolean addViewer(Viewer viewer);
	
	public Viewer authenticateViewer(String email, String password);
}
