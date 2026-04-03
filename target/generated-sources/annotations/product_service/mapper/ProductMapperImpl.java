package product_service.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import product_service.dto.ProductRequest;
import product_service.dto.ProductResponse;
import product_service.entity.Product;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-26T22:04:55+0530",
    comments = "version: 1.6.0, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public Product toEntity(ProductRequest request) {
        if ( request == null ) {
            return null;
        }

        Product product = new Product();

        return product;
    }

    @Override
    public ProductResponse toResponse(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductResponse productResponse = new ProductResponse();

        return productResponse;
    }
}
