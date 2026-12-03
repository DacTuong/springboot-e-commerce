package springboot_ecommerce.springboot_ecommerce.service;

import java.util.List;

import springboot_ecommerce.springboot_ecommerce.dto.request.AttributeValueRequest;
import springboot_ecommerce.springboot_ecommerce.dto.response.AttributeValueResponse;

public interface AttributeValueService {
    void saveAttributeValues(AttributeValueRequest request);

    List<AttributeValueResponse> getValuesByAttribute(Long idAttribute);
}
