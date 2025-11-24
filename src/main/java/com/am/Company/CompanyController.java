package com.am.Company;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/companies")
public class CompanyController {

    private CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping
    public ResponseEntity<?> getAllCompanies(){
        return new ResponseEntity<>(companyService.getAllCompanies(), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCompany(@RequestBody Company company, @PathVariable Long id){
        companyService.updateCompany(company,id);
        return new ResponseEntity<>("Company updated successfully!",HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addCompany(@RequestBody Company company){
        companyService.createCompany(company);
        return new ResponseEntity<>("Company added successfully!",HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCompany(@PathVariable Long id){
       boolean isDeleted=companyService.deleteCompany(id);
       if(isDeleted)
        return new ResponseEntity<>("Company deleted successfully!",HttpStatus.OK);
       else
           return  new ResponseEntity<>("Company not found!",HttpStatus.NOT_FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCompany(@PathVariable Long id){
       Company c = companyService.getCompany(id);
       if(c!=null){
           return new ResponseEntity<>(c,HttpStatus.OK);
       }
        else{
            return new ResponseEntity<>("Company Not found!",HttpStatus.NOT_FOUND);
       }
    }

}
