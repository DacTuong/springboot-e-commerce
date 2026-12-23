package springboot_ecommerce.springboot_ecommerce.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import springboot_ecommerce.springboot_ecommerce.dto.request.AttributeValueRequest;
import springboot_ecommerce.springboot_ecommerce.dto.response.AttributeValueResponse;
import springboot_ecommerce.springboot_ecommerce.entity.Attribute;
import springboot_ecommerce.springboot_ecommerce.entity.AttributeValue;
import springboot_ecommerce.springboot_ecommerce.repository.AttributeRepository;
import springboot_ecommerce.springboot_ecommerce.repository.AttributeValueRepository;
import springboot_ecommerce.springboot_ecommerce.service.AttributeValueService;
import springboot_ecommerce.springboot_ecommerce.service.strategy.AttributeValueStrategy;

@Service
@Transactional
public class AttributeValueImpl implements AttributeValueService {
    private final AttributeRepository attributeRepository;

    private final Map<String, AttributeValueStrategy> strategies;

    public AttributeValueImpl(
            AttributeRepository attributeRepository,
            List<AttributeValueStrategy> strategyList) {

        this.attributeRepository = attributeRepository;

        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(
                        AttributeValueStrategy::getStorageCode,
                        strategy -> strategy));
    }

    @Transactional
    public void saveAttributeValues(AttributeValueRequest request) {

        Attribute attribute = attributeRepository.findById(
                request.getIdAttribute()).orElseThrow(() -> new RuntimeException("Không tồn tại thuộc tính này"));

        // AttributeValueStrategy strategy = strategies.get(request.getStorageCode());

        if (attribute.getAttributeStorage() == null) {
            throw new RuntimeException(
                    "Thuộc tính chưa được cấu hình Storage");
        }
        String storageCode = attribute.getAttributeStorage().getStorageCode();

        AttributeValueStrategy strategy = strategies.get(storageCode);

        if (strategy == null) {
            throw new RuntimeException("Nguồn dữ liệu không hợp lệ");
        }

        strategy.saveAll(attribute, request);
    }

    public List<AttributeValueResponse> getValuesByAttribute(Long idAttribute) {
        Attribute attribute = attributeRepository.findById(idAttribute)
                .orElseThrow(() -> new RuntimeException("Không tồn tại thuộc tính này"));
        String storageCode = attribute.getAttributeStorage().getStorageCode();

        AttributeValueStrategy strategy = strategies.get(storageCode);

        if (strategy == null) {
            throw new RuntimeException("Nguồn dữ liệu không hợp lệ");
        }

        return strategy.getValuesByAttribute(idAttribute);
    }
}
