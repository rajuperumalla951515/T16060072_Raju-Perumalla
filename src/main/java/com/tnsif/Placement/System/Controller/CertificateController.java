
package com.tnsif.Placement.System.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tnsif.Placement.System.Entity.Certificate;
import com.tnsif.Placement.System.Service.CertificateService;

@RestController
@RequestMapping("/api/certificate")
@CrossOrigin(origins = "*")
public class CertificateController {

    @Autowired
    private CertificateService certificateService;

    // Add Certificate
    @PostMapping
    public Certificate saveCertificate(@RequestBody Certificate certificate) {
        return certificateService.save(certificate);
    }

    // Get All Certificates
    @GetMapping
    public List<Certificate> getAllCertificates() {
        return certificateService.findAll();
    }

    // Get Certificate By ID
    @GetMapping("/{id}")
    public ResponseEntity<Certificate> getCertificateById(
            @PathVariable Long id) {

        return certificateService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update Certificate
    @PutMapping("/{id}")
    public ResponseEntity<Certificate> updateCertificate(
            @PathVariable Long id,
            @RequestBody Certificate certificate) {

        if (!certificateService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        certificate.setId(id);

        Certificate updatedCertificate =
                certificateService.save(certificate);

        return ResponseEntity.ok(updatedCertificate);
    }

    // Delete Certificate
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCertificate(@PathVariable Long id) {

        if (!certificateService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        certificateService.deleteById(id);

        return ResponseEntity.ok("Certificate deleted successfully");
    }
}
