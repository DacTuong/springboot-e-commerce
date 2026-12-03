package springboot_ecommerce.springboot_ecommerce.service.strategy;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import springboot_ecommerce.springboot_ecommerce.dto.request.AttributeValueRequest;
import springboot_ecommerce.springboot_ecommerce.dto.response.AttributeValueResponse;
import springboot_ecommerce.springboot_ecommerce.entity.Attribute;
import springboot_ecommerce.springboot_ecommerce.entity.AttributeOptionGroups;
import springboot_ecommerce.springboot_ecommerce.entity.AttributeValue;
import springboot_ecommerce.springboot_ecommerce.repository.AttributeValueRepository;

@Service
public class NormalValueStrategy implements AttributeValueStrategy {
    private final AttributeValueRepository attributeValueRepository;

    public NormalValueStrategy(
            AttributeValueRepository attributeValueRepository) {
        this.attributeValueRepository = attributeValueRepository;
    }

    @Override
    public String getStorageCode() {
        return "NORMAL";
    }

    @Override
    public void saveAll(Attribute attribute, AttributeValueRequest request) {
        List<AttributeValue> values = new ArrayList<>();

        for (String value : request.getValueAttributes()) {
            AttributeValue attributeValue = new AttributeValue();
            attributeValue.setAttribute(attribute);
            attributeValue.setValueAttributes(value);
            values.add(attributeValue);
        }
        attributeValueRepository.saveAll(values);
    }

    @Override
    public List<AttributeValueResponse> getValuesByAttribute(Long idAttribute) {
        List<AttributeValue> attributeValues = attributeValueRepository.findByAttribute_IdAttribute(idAttribute);
        List<AttributeValueResponse> responses = new ArrayList<>();

        for (AttributeValue item : attributeValues) {
            responses.add(new AttributeValueResponse(
                    item.getIdAttributeValue(),
                    item.getAttribute().getIdAttribute(),
                    item.getValueAttributes()

            ));
        }
        return responses;

    }
}
