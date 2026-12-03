package springboot_ecommerce.springboot_ecommerce.service.strategy;

import java.util.List;

import springboot_ecommerce.springboot_ecommerce.dto.request.AttributeValueRequest;
import springboot_ecommerce.springboot_ecommerce.dto.response.AttributeValueResponse;
import springboot_ecommerce.springboot_ecommerce.entity.Attribute;

public interface AttributeValueStrategy {
    String getStorageCode();

    void saveAll(Attribute attribute, AttributeValueRequest request);

    List<AttributeValueResponse> getValuesByAttribute(Long idAttribute);
}
