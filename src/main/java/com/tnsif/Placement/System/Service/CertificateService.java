
package com.tnsif.Placement.System.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.Placement.System.Repository.CertificateRepository;
import com.tnsif.Placement.System.Entity.Certificate;

@Service
public class CertificateService {

    @Autowired
    private CertificateRepository certificateRepository;

    // Save Certificate
    public Certificate save(Certificate certificate) {
        return certificateRepository.save(certificate);
    }

    // Get All Certificates
    public List<Certificate> findAll() {
        return certificateRepository.findAll();
    }

    // Get Certificate By ID
    public Optional<Certificate> findById(Long id) {
        return certificateRepository.findById(id);
    }

    // Check Certificate Exists
    public boolean existsById(Long id) {
        return certificateRepository.existsById(id);
    }

    // Delete Certificate
    public void deleteById(Long id) {
        certificateRepository.deleteById(id);
    }

}
