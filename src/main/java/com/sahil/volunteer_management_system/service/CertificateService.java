package com.sahil.volunteer_management_system.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sahil.volunteer_management_system.entity.Volunteer;
import com.sahil.volunteer_management_system.entity.VolunteerEvent;

@Service
public class CertificateService {

    private final VolunteerEventService volunteerEventService;
    private final PdfCertificateService pdfCertificateService;
    private final VolunteerService volunteerService;
    private final EmailService emailService;

    public CertificateService(
            VolunteerEventService volunteerEventService,
            PdfCertificateService pdfCertificateService,
            VolunteerService volunteerService,
            EmailService emailService) {

        this.volunteerEventService = volunteerEventService;
        this.pdfCertificateService = pdfCertificateService;
        this.volunteerService = volunteerService;
        this.emailService = emailService;
    }

    public boolean isEligible(Long volunteerId) {

        return getAttendanceCount(volunteerId) >= 3;
    }

    public long getAttendanceCount(Long volunteerId) {

        return volunteerEventService
                .getAllAssignments()
                .stream()
                .filter(a -> a.getVolunteer()
                        .getId()
                        .equals(volunteerId))
                .filter(a -> "PRESENT"
                        .equals(a.getAttendanceStatus()))
                .count();
    }

    public String generateCertificate(Long volunteerId)
            throws Exception {

        if (!isEligible(volunteerId)) {

            return "NOT_ELIGIBLE";
        }

        List<VolunteerEvent> assignments =
                volunteerEventService.getAllAssignments();

        VolunteerEvent firstAssignment =
                assignments.stream()
                        .filter(a ->
                                a.getVolunteer()
                                        .getId()
                                        .equals(volunteerId))
                        .findFirst()
                        .orElseThrow();

        String volunteerName =
                firstAssignment.getVolunteer().getName();

        long attendanceCount =
                getAttendanceCount(volunteerId);

        String certificateNumber =
                "NPF-"
                        + LocalDate.now().getYear()
                        + "-"
                        + String.format("%04d",
                        volunteerId);

        String pdfPath =
        pdfCertificateService
                .generateCertificate(
                        volunteerName,
                        attendanceCount,
                        certificateNumber);

        Volunteer volunteer =
                volunteerService
                        .getVolunteerById(volunteerId);

        emailService.sendCertificate(
                volunteer.getEmail(),
                volunteer.getName(),
                pdfPath);

        return pdfPath;
    }
}