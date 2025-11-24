package com.am.Company.impl;

import com.am.Company.Company;
import com.am.Company.CompanyRepository;
import com.am.Company.CompanyService;
import com.am.Company.clients.ReviewClient;
import com.am.Company.dto.ReviewMessage;
import jakarta.ws.rs.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {

    private CompanyRepository companyRepository;
    private ReviewClient reviewClient;

    public CompanyServiceImpl(CompanyRepository companyRepository,ReviewClient reviewClient) {
        this.companyRepository = companyRepository;
        this.reviewClient=reviewClient;
    }

    @Override
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    @Override
    public boolean updateCompany(Company company, Long id) {
       Optional<Company> companyOptional = companyRepository.findById(id);
       if(companyOptional.isPresent()){
        Company comp= companyOptional.get();
        comp.setName(company.getName());
        comp.setDescription(company.getDescription());
        companyRepository.save(comp);
        return true;
       }
        return false;
    }

    @Override
    public void createCompany(Company company) {
        companyRepository.save(company);
    }

    @Override
    public boolean deleteCompany(Long id) {
      if(companyRepository.existsById(id)){
          companyRepository.deleteById(id);
          return true;
      }else {
          return false;
      }

    }

    @Override
    public Company getCompany(Long id) {
        if(companyRepository.existsById(id)){
            return companyRepository.findById(id).get();
        }
        return null;
    }

    @Override
    public void updateCompanyRating(ReviewMessage reviewMessage) {
        Company company = companyRepository.findById(reviewMessage.getCompanyId())
                .orElseThrow(() -> new NotFoundException("Company not found!"+reviewMessage.getCompanyId()));
        double averageRating = reviewClient.getAverageRatingForCompany(reviewMessage.getCompanyId());
        company.setRating(averageRating);
        companyRepository.save(company);


    }
}
