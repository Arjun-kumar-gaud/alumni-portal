package com.softpro.SAP.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.softpro.SAP.Model.Alumnies;

public interface AlumniRepository extends JpaRepository<Alumnies, Long> {

	boolean existsByUserid(String userid);

	Alumnies findByUserid(String userid);

	List<Alumnies> findAllByStatus(String string);

	
	
 
}
