package springboot_ecommerce.springboot_ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import springboot_ecommerce.springboot_ecommerce.entity.AttributeOptions;

public interface AttributeOptionsRepository extends JpaRepository<AttributeOptions, Long> {
    // Lấy tất cả Option thuộc một nhóm
    List<AttributeOptions> findByOptionGroup_IdOptionGroup(Long idOptionGroup);

    // Kiểm tra tên Option đã tồn tại trong nhóm chưa
    boolean existsByOptionGroup_IdOptionGroupAndOptionNameIgnoreCase(
            Long idOptionGroup,
            String optionName);
}
