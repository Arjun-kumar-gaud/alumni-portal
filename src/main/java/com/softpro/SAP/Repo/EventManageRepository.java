package com.softpro.SAP.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.softpro.SAP.Model.EventManage;

public interface EventManageRepository extends JpaRepository<EventManage, Long> {

	EventManage findByEventstatus(String eventstatus);

	List<EventManage> findAllByEventstatus(String string);

	
	

}
