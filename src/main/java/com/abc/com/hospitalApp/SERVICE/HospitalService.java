package com.abc.com.hospitalApp.SERVICE;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abc.com.hospitalApp.ENTITY.HospitalEntity;
import com.abc.com.hospitalApp.REPOSITORY.HospitalRepository;


@Service
public class HospitalService {

	@Autowired()
	HospitalRepository hospitalRepository;
	
	 public void createHospital(HospitalEntity hospitalDetails)
	    {
	        hospitalRepository.save(hospitalDetails);
	    }
	    public List<HospitalEntity> readAllHospital()
	    {
	        return hospitalRepository.findAll();
	    }

	    public HospitalEntity readParticularHospital(Integer id)
	    {
	        return hospitalRepository.findById(id).orElse(null);
	    }

	    
	    public void deleteParticularHospital(Integer id)
	    {
	        hospitalRepository.deleteById(id);
	    }

	}

