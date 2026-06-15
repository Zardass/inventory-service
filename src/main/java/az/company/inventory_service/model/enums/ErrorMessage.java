package az.company.inventory_service.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorMessage {
    PRODUCT_NOT_FOUND("product not found with id %d"),
    INSUFFICIENT_QUANTITY("insufficient quantity");

    private final String message;
}
