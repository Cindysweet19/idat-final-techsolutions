
package com.techsolutions.reports;
import org.springframework.stereotype.Service;

@Service
public class ReportServiceProxy {

    private final RealReportService real;

    public ReportServiceProxy(RealReportService real){ this.real = real; }

    public String view(Long id,String role){
        if("GERENTE".equals(role) || "CONTADOR".equals(role)){
            return real.view(id);
        }
        return "REPORTE LIMITADO #" + id;
    }
}
