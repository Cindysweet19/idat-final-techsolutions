
package com.techsolutions.controller;
import com.techsolutions.reports.ReportServiceProxy;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportServiceProxy proxy;
    public ReportController(ReportServiceProxy proxy){ this.proxy=proxy; }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id,@RequestParam String role){
        return proxy.view(id,role);
    }
}
