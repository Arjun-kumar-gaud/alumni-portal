package com.softpro.SAP.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.softpro.SAP.Model.AdminInfo;

public interface AdminInfoRepository extends JpaRepository<AdminInfo, Integer> {

	AdminInfo findByUserid(String userid);

}
