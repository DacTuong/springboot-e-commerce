package springboot_ecommerce.springboot_ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import springboot_ecommerce.springboot_ecommerce.entity.AttributeOptionValue;

public interface AttributeOptionValueRepository extends JpaRepository<AttributeOptionValue, Long> {
        List<AttributeOptionValue> findByOption_IdOption(Long idOption);

        // Optional<AttributeOptionValue> findByOption_IdOptionAndAttribute_IdAttribute(
        // Long idOption,
        // Long idAttribute);

        boolean existsByOption_IdOptionAndAttribute_IdAttribute(
                        Long idOption,
                        Long idAttribute);

        void deleteByOption_IdOption(Long idOption);
}
