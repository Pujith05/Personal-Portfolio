package com.portofolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.portofolio.entity.Viewer;

@Repository
public interface ViewerRepository extends JpaRepository<Viewer, Integer> {

	Viewer findByEmail(String email);
}
