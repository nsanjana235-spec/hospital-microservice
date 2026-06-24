package com.abc.demo.HospitalApp.REPOSITORY;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abc.demo.HospitalApp.ENTITY.HospitalEntity;

public interface HospitalRepository extends JpaRepository<HospitalEntity,Integer> {

}
