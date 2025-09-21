package com.softpro.SAP.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.softpro.SAP.Model.Responses;

public interface ResponseRepository extends JpaRepository<Responses, Long> {

	Responses findByResponsetype(String responsetype);

	List<Responses> findAllByResponsetype(String string);

	


}
