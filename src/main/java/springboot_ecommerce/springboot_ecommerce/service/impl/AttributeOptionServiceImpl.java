package springboot_ecommerce.springboot_ecommerce.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import springboot_ecommerce.springboot_ecommerce.dto.request.AttributeOptionsRequest;
import springboot_ecommerce.springboot_ecommerce.dto.response.AttributeOptionResponse;
import springboot_ecommerce.springboot_ecommerce.entity.AttributeOptionGroups;
import springboot_ecommerce.springboot_ecommerce.entity.AttributeOptions;
import springboot_ecommerce.springboot_ecommerce.repository.AttributeOptionGroupsRepository;
import springboot_ecommerce.springboot_ecommerce.repository.AttributeOptionsRepository;
import springboot_ecommerce.springboot_ecommerce.service.AttributeOptionService;

@Service
@Transactional
public class AttributeOptionServiceImpl implements AttributeOptionService {
    private final AttributeOptionsRepository optionRepository;
    private final AttributeOptionGroupsRepository optionGroupRepository;

    public AttributeOptionServiceImpl(
            AttributeOptionsRepository optionRepository,
            AttributeOptionGroupsRepository optionGroupRepository) {

        this.optionRepository = optionRepository;
        this.optionGroupRepository = optionGroupRepository;
    }

    // Thêm Option
    @Override
    @Transactional
    public AttributeOptionResponse saveOption(AttributeOptionsRequest request) {

        if (request == null) {
            throw new RuntimeException("Dữ liệu không được để trống");
        }

        if (request.getOptionName() == null ||
                request.getOptionName().trim().isEmpty()) {

            throw new RuntimeException("Tên Option không được để trống");
        }

        AttributeOptionGroups optionGroup = optionGroupRepository
                .findById(request.getIdOptionGroup())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhóm Option"));

        String optionName = request.getOptionName().trim();

        if (optionRepository.existsByOptionGroup_IdOptionGroupAndOptionNameIgnoreCase(
                request.getIdOptionGroup(), optionName)) {

            throw new RuntimeException("Option đã tồn tại trong nhóm");
        }

        AttributeOptions option = new AttributeOptions();

        option.setOptionGroup(optionGroup);
        option.setOptionName(optionName);

        AttributeOptions savedOption = optionRepository.save(option);

        return new AttributeOptionResponse(
                savedOption.getIdOption(),
                savedOption.getOptionGroup().getIdOptionGroup(),
                savedOption.getOptionName(),
                savedOption.getIsActive());

    }

    // Sửa Option
    @Override
    @Transactional
    public AttributeOptionResponse updateOption(
            Long idOption,
            AttributeOptionsRequest request) {

        AttributeOptions option = optionRepository.findById(idOption)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Option"));

        if (request == null) {
            throw new RuntimeException("Dữ liệu cập nhật không được để trống");
        }

        if (request.getOptionName() == null ||
                request.getOptionName().trim().isEmpty()) {

            throw new RuntimeException("Tên Option không được để trống");
        }

        AttributeOptionGroups optionGroup = optionGroupRepository
                .findById(request.getIdOptionGroup())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhóm Option"));

        String newName = request.getOptionName().trim();

        boolean duplicated = optionRepository
                .existsByOptionGroup_IdOptionGroupAndOptionNameIgnoreCase(
                        request.getIdOptionGroup(), newName);

        boolean isSameOption = option.getOptionGroup().getIdOptionGroup()
                .equals(request.getIdOptionGroup())
                && option.getOptionName().equalsIgnoreCase(newName);

        if (duplicated && !isSameOption) {
            throw new RuntimeException("Option đã tồn tại trong nhóm");
        }

        option.setOptionGroup(optionGroup);
        option.setOptionName(newName);

        AttributeOptions updatedOption = optionRepository.save(option);

        return new AttributeOptionResponse(
                updatedOption.getIdOption(),
                updatedOption.getOptionGroup().getIdOptionGroup(),
                updatedOption.getOptionName(),
                updatedOption.getIsActive());
    }

    // Xem chi tiết Option
    @Override
    @Transactional()
    public AttributeOptionResponse getOptionById(Long idOption) {

        AttributeOptions option = optionRepository.findById(idOption)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Option"));

        return new AttributeOptionResponse(
                option.getIdOption(),
                option.getOptionGroup().getIdOptionGroup(),
                option.getOptionName(),
                option.getIsActive());
    }

    // Xem danh sách Option theo nhóm
    @Override
    @Transactional()
    public List<AttributeOptionResponse> getOptionsByGroup(Long idOptionGroup) {

        if (!optionGroupRepository.existsById(idOptionGroup)) {
            throw new RuntimeException("Không tìm thấy nhóm Option");
        }

        return optionRepository.findByOptionGroup_IdOptionGroup(idOptionGroup)
                .stream()
                .map(option -> new AttributeOptionResponse(
                        option.getIdOption(),
                        option.getOptionGroup().getIdOptionGroup(),
                        option.getOptionName(),
                        option.getIsActive()))
                .toList();
    }
}
