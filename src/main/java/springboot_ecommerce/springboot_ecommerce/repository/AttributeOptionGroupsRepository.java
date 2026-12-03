package springboot_ecommerce.springboot_ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import springboot_ecommerce.springboot_ecommerce.entity.AttributeOptionGroups;
// import springboot_ecommerce.springboot_ecommerce.entity.AttributeValue;

public interface AttributeOptionGroupsRepository extends JpaRepository<AttributeOptionGroups, Long> {
    List<AttributeOptionGroups> findByAttribute_IdAttribute(Long idAttribute);

    boolean existsByAttribute_IdAttributeAndOptionGroupNameIgnoreCase(
            Long idAttribute,
            String optionGroupName);
}
