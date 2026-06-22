package com.neobank.beneficiary.service;

import com.neobank.beneficiary.entity.Beneficiary;
import com.neobank.beneficiary.repository.BeneficiaryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BeneficiaryService {

    @Autowired
    private BeneficiaryRepository repo;

    // ✅ Add beneficiary
    public Beneficiary add(Beneficiary beneficiary) {
        return repo.save(beneficiary);
    }

    // ✅ Get all beneficiaries for logged-in user
    public List<Beneficiary> getByUser(String email) {
        return repo.findByUserEmail(email);
    }

    // ✅ Get beneficiary by ID
    public Beneficiary getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Beneficiary not found"));
    }

    // ✅ Delete beneficiary
    public String delete(Long id) {

        Beneficiary beneficiary = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Beneficiary not found"));

        repo.delete(beneficiary);

        return "Beneficiary deleted successfully";
    }
}