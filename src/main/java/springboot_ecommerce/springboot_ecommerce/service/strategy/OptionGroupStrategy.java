package springboot_ecommerce.springboot_ecommerce.service.strategy;

import java.util.ArrayList;
import java.util.List;

import org.apache.catalina.connector.Request;
import org.springframework.stereotype.Service;

import springboot_ecommerce.springboot_ecommerce.dto.request.AttributeValueRequest;
import springboot_ecommerce.springboot_ecommerce.dto.response.AttributeValueResponse;
import springboot_ecommerce.springboot_ecommerce.entity.Attribute;
import springboot_ecommerce.springboot_ecommerce.entity.AttributeOptionGroups;
import springboot_ecommerce.springboot_ecommerce.entity.AttributeValue;
import springboot_ecommerce.springboot_ecommerce.repository.AttributeOptionGroupsRepository;

@Service
public class OptionGroupStrategy implements AttributeValueStrategy {
    private final AttributeOptionGroupsRepository attributeOptionGroupsRepository;

    public OptionGroupStrategy(
            AttributeOptionGroupsRepository attributeOptionGroupRepository) {
        this.attributeOptionGroupsRepository = attributeOptionGroupRepository;

    }

    @Override
    public String getStorageCode() {
        return "OPTION";
    }

    @Override
    public void saveAll(Attribute attribute, AttributeValueRequest request) {
        List<AttributeOptionGroups> values = new ArrayList<>();

        for (String value : request.getValueAttributes()) {
            AttributeOptionGroups attributeOptionGroup = new AttributeOptionGroups();
            attributeOptionGroup.setAttribute(attribute);
            attributeOptionGroup.setOptionGroupName(value);
            values.add(attributeOptionGroup);
        }
        attributeOptionGroupsRepository.saveAll(values);
    }

    @Override
    public List<AttributeValueResponse> getValuesByAttribute(Long idAttribute) {
        List<AttributeOptionGroups> optionGroups = attributeOptionGroupsRepository
                .findByAttribute_IdAttribute(idAttribute);
        List<AttributeValueResponse> responses = new ArrayList<>();
        for (AttributeOptionGroups item : optionGroups) {
            AttributeValueResponse response = new AttributeValueResponse();
            response.setIdAttribute(idAttribute);
            response.setIdAttributeValue(item.getIdOptionGroup());
            response.setValueAttribute(item.getOptionGroupName());
            responses.add(response);
        }

        return responses;
    }
}
