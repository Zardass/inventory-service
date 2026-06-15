package az.company.inventory_service.model.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateProductRequest {
    private String name;

    private int quantity;
}
