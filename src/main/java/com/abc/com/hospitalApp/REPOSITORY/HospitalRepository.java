package com.abc.com.hospitalApp.REPOSITORY;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abc.com.hospitalApp.ENTITY.HospitalEntity;

@Repository
public interface HospitalRepository extends JpaRepository<HospitalEntity,Integer> {

}
