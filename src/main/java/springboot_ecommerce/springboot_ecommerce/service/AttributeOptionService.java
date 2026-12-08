package springboot_ecommerce.springboot_ecommerce.service;

import java.util.List;

import springboot_ecommerce.springboot_ecommerce.dto.request.AttributeOptionsRequest;
import springboot_ecommerce.springboot_ecommerce.dto.response.AttributeOptionResponse;

public interface AttributeOptionService {
    AttributeOptionResponse saveOption(AttributeOptionsRequest request);

    AttributeOptionResponse updateOption(Long idOption, AttributeOptionsRequest request);

    AttributeOptionResponse getOptionById(Long idOption);

    List<AttributeOptionResponse> getOptionsByGroup(Long idOptionGroup);
}
