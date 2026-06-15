package az.company.inventory_service.mapper;

import az.company.inventory_service.dao.entity.ProductEntity;
import az.company.inventory_service.model.response.ProductResponse;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface ProductMapper {

     ProductResponse toResponse(ProductEntity productEntity);
}
