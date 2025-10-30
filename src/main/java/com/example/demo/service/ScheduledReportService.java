package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class ScheduledReportService {

    @Autowired
    private ReportService reportService;

    @Scheduled(cron = "0 0 8 * * ?") // Hàng ngày lúc 8h sáng
    public void generateDailyReport() {
        try {
            byte[] pdfBytes = reportService.generateReportWithSubreport();
            String dateStr = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
            String filename = "bao_cao_loai_sp_" + dateStr + ".pdf";
            Path path = Paths.get("D:/reports/" + filename);

            Files.createDirectories(path.getParent());
            try (FileOutputStream fos = new FileOutputStream(path.toFile())) {
                fos.write(pdfBytes);
            }

            System.out.println("Báo cáo hàng ngày đã lưu: " + path);
        } catch (Exception e) {
            System.err.println("Lỗi lập lịch: " + e.getMessage());
        }
    }
}