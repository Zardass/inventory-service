package az.company.inventory_service.controller;

import az.company.inventory_service.model.response.ProductResponse;
import az.company.inventory_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final ProductService productService;

    @GetMapping("/id/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable Long id){
        return ResponseEntity.ok(productService.getById(id));
    }

    @PutMapping("/{id}/reduce")
    public ResponseEntity<Void> reduceQuantity(@PathVariable Long id,
                               @RequestParam int quantity){
        productService.reduceQuantity(id, quantity);
        return ResponseEntity.ok().build();
    }
}
