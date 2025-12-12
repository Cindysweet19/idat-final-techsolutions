
package com.techsolutions.controller;
import com.techsolutions.inventory.InventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService service;
    public InventoryController(InventoryService s){ this.service=s; }

    @PutMapping("/{id}/stock/{value}")
    public String update(@PathVariable Long id,@PathVariable int value){
        return service.updateStock(id,value);
    }
}
