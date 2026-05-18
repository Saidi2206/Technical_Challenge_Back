package com.example.nomow_internship_back.Service;

import com.example.nomow_internship_back.Entity.Company;

import java.util.List;

public interface ICompanyService {

    Company createCompany(Company company);
    List<Company> getAllCompanies();
    public List<Company> findCompanyByNameAndSector(String name, String sector);
    Company getCompanyById(Long id);
    void deleteCompany(Long id);
}
