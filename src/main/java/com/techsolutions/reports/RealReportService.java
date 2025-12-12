
package com.techsolutions.reports;
import org.springframework.stereotype.Service;

@Service
public class RealReportService implements ReportService{
    public String view(Long id){ return "REPORTE FINANCIERO COMPLETO #" + id; }
}
