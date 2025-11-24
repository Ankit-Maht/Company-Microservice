package com.am.Company;

import com.am.Company.dto.ReviewMessage;

import java.util.List;

public interface CompanyService {
    List<Company> getAllCompanies();
    boolean updateCompany(Company company,Long id);
    void createCompany(Company company);
    boolean deleteCompany(Long id);
    Company getCompany(Long id);
    void updateCompanyRating(ReviewMessage reviewMessage);
}
