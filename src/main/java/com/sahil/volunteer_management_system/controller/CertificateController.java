package com.sahil.volunteer_management_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.sahil.volunteer_management_system.service.CertificateService;

@Controller
public class CertificateController {
    
    private final CertificateService certificateService;

    public CertificateController(CertificateService certificateService) {
        this.certificateService = certificateService;
    }

    @GetMapping("/certificate/generate/{volunteerId}")
    public String generateCertificate(@PathVariable Long volunteerId) throws Exception {
        certificateService.generateCertificate(volunteerId);
        return "redirect:/assignments";
    }



}
