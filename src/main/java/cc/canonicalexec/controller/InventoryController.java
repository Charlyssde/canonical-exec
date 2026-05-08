package cc.canonicalexec.controller;

import cc.canonicalexec.dto.CanonicalProductDTO;
import cc.canonicalexec.service.InventoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/homologated")
    public List<CanonicalProductDTO> getInventory(
            @RequestParam(required = false) Double minRating,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer minStock,
            @RequestParam(required = false) String provider
    ) {

        return inventoryService.getUnifiedInventory().stream()
                .filter(p -> minRating == null || p.rating() >= minRating)
                .filter(p -> maxPrice == null || p.price() <= maxPrice)
                .filter(p -> minStock == null || p.stock() >= minStock)
                .filter(p -> provider == null || p.provider().equalsIgnoreCase(provider))
                .toList();
    }
}