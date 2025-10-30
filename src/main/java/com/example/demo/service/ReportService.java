package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.model.LoaiSP;
import com.example.demo.repository.LoaiSPRepository;
import com.example.demo.repository.ProductRepository;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {

    @Autowired
    private LoaiSPRepository loaiSPRepository;

    @Autowired
    private ProductRepository productRepository;

    public byte[] generateReportWithSubreport() throws Exception {
        // Dữ liệu chính (loaisp)
        List<LoaiSP> loaiList = loaiSPRepository.findAll();
        JRBeanCollectionDataSource mainDataSource = new JRBeanCollectionDataSource(loaiList);

        // Load báo cáo chính
        InputStream mainStream = new ClassPathResource("reports/main_report.jasper").getInputStream();
        JasperReport mainReport = (JasperReport) JRLoader.loadObject(mainStream);

        // Parameter cho subreport
        Map<String, Object> params = new HashMap<>();
        params.put("SUBREPORT_DIR", ""); // Đường dẫn tương đối

        JasperPrint jasperPrint = JasperFillManager.fillReport(mainReport, params, mainDataSource);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        JasperExportManager.exportReportToPdfStream(jasperPrint, out);
        return out.toByteArray();
    }
}