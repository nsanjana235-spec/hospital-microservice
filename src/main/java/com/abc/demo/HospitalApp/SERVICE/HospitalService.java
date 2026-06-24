package com.abc.demo.HospitalApp.SERVICE;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abc.demo.HospitalApp.ENTITY.HospitalEntity;
import com.abc.demo.HospitalApp.REPOSITORY.HospitalRepository;
@Service
public class HospitalService {


@Autowired
HospitalRepository HospitalRepo;
public void createHospital(HospitalEntity HospitalDetails)
{


	HospitalRepo.save( HospitalDetails);

}
public List<HospitalEntity> readAllHospitals() {
    return HospitalRepo.findAll(); 
}



public HospitalEntity readParticularHospital(int id) {
    HospitalEntity hospitalInfo=HospitalRepo.findById(id).get();
    return hospitalInfo;








}
}
