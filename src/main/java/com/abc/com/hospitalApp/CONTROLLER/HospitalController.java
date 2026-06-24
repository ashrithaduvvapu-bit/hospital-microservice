package com.abc.com.hospitalApp.CONTROLLER;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abc.com.hospitalApp.ENTITY.HospitalEntity;
import com.abc.com.hospitalApp.SERVICE.HospitalService;

@RestController
@RequestMapping("/hospital")
public class HospitalController {
	@Autowired
	HospitalService hospitalService;
	
	@PostMapping("/create")
	public void reciveData(@RequestBody HospitalEntity hospitalDetails)
	{
		hospitalService.createHospital(hospitalDetails);
	}
	 @GetMapping("/readAll")
	    public List<HospitalEntity> readAllHospital() {
	        return hospitalService.readAllHospital();
	    }

	    @GetMapping("/read/{id}")
	    public HospitalEntity readParticularHospital(@PathVariable Integer id) {
	        return hospitalService.readParticularHospital(id);
	    }

	    
	    @DeleteMapping("/delete/{id}")
	    public void deleteParticularHospital(@PathVariable Integer id) {
	        hospitalService.deleteParticularHospital(id);
	    }

}
