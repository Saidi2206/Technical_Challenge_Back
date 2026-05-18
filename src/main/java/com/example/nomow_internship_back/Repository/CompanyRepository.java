package com.example.nomow_internship_back.Repository;

import com.example.nomow_internship_back.Entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    List<Company> findByNameOrSector(String name, String sector);

}
