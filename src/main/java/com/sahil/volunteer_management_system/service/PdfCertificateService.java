package com.sahil.volunteer_management_system.service;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Rectangle;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;

@Service
public class PdfCertificateService {

    public String generateCertificate(

            String volunteerName,

            long attendanceCount,

            String certificateNumber)

            throws Exception {

        File folder =
                new File("certificates");

        if (!folder.exists()) {

            folder.mkdirs();
        }

        String fileName =
                "certificates/"
                        + volunteerName.replace(" ", "_")
                        + "_Certificate.pdf";

        Document document =
                new Document();

        PdfWriter writer =
                PdfWriter.getInstance(
                        document,
                        new FileOutputStream(fileName));

        document.open();

        PdfContentByte canvas =
                writer.getDirectContent();

        Rectangle page =
                document.getPageSize();

        canvas.setColorStroke(
                new Color(0, 51, 102));

        canvas.setLineWidth(4);

        canvas.rectangle(
                30,
                30,
                page.getWidth() - 60,
                page.getHeight() - 60);

        canvas.stroke();

        Font titleFont =
                new Font(
                        Font.HELVETICA,
                        28,
                        Font.BOLD);

        Font subtitleFont =
                new Font(
                        Font.HELVETICA,
                        16,
                        Font.NORMAL);

        Font nameFont =
                new Font(
                        Font.HELVETICA,
                        30,
                        Font.BOLD);

        Font bodyFont =
                new Font(
                        Font.HELVETICA,
                        15,
                        Font.NORMAL);

        Font footerFont =
                new Font(
                        Font.HELVETICA,
                        14,
                        Font.BOLD);

        Paragraph foundation =
                new Paragraph(
                        "NAYEPANKH FOUNDATION",
                        titleFont);

        foundation.setAlignment(
                Element.ALIGN_CENTER);

        document.add(foundation);

        document.add(new Paragraph("\n"));

        Paragraph cert =
                new Paragraph(
                        "CERTIFICATE OF APPRECIATION",
                        titleFont);

        cert.setAlignment(
                Element.ALIGN_CENTER);

        document.add(cert);

        document.add(new Paragraph("\n\n"));

        Paragraph presented =
                new Paragraph(
                        "This certificate is proudly presented to",
                        subtitleFont);

        presented.setAlignment(
                Element.ALIGN_CENTER);

        document.add(presented);

        document.add(new Paragraph("\n"));

        Paragraph name =
                new Paragraph(
                        volunteerName,
                        nameFont);

        name.setAlignment(
                Element.ALIGN_CENTER);

        document.add(name);

        document.add(new Paragraph("\n"));

        Paragraph content =
                new Paragraph(

                        "In recognition of outstanding dedication, "
                                + "valuable contributions and active participation "
                                + "in volunteer activities organized by "
                                + "NayePankh Foundation.",

                        bodyFont);

        content.setAlignment(
                Element.ALIGN_CENTER);

        document.add(content);

        document.add(new Paragraph("\n"));

        Paragraph attendance =
                new Paragraph(
                        "Total Events Attended : "
                                + attendanceCount,
                        bodyFont);

        attendance.setAlignment(
                Element.ALIGN_CENTER);

        document.add(attendance);

        document.add(new Paragraph("\n"));

        Paragraph certNo =
                new Paragraph(
                        "Certificate Number : "
                                + certificateNumber,
                        bodyFont);

        certNo.setAlignment(
                Element.ALIGN_CENTER);

        document.add(certNo);

        document.add(new Paragraph("\n\n"));

        Paragraph date =
                new Paragraph(
                        "Issued On : "
                                + LocalDate.now(),
                        bodyFont);

        date.setAlignment(
                Element.ALIGN_CENTER);

        document.add(date);

        document.add(new Paragraph("\n\n\n"));

        Paragraph sign =
                new Paragraph(
                        "________________________\nAuthorized Signature",
                        footerFont);

        sign.setAlignment(
                Element.ALIGN_RIGHT);

        document.add(sign);

        document.add(new Paragraph("\n"));

        Paragraph footer =
                new Paragraph(
                        "NayePankh Foundation",
                        footerFont);

        footer.setAlignment(
                Element.ALIGN_CENTER);

        document.add(footer);

        document.close();

        return fileName;
    }
}