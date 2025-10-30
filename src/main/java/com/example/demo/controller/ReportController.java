package com.example.demo.controller;

import com.example.demo.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayOutputStream;

@RestController
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/report/sub")
    public ResponseEntity<byte[]> getReportWithSubreport() throws Exception {
        byte[] pdfBytes = reportService.generateReportWithSubreport();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "report_with_subreport.pdf");

        return ResponseEntity.ok().headers(headers).body(pdfBytes);
    }
}