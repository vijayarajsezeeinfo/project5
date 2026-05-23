package com.example.KAGTilesApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.KAGTilesApplication.Model.Company;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Integer>{

}
