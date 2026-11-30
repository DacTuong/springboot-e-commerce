package springboot_ecommerce.springboot_ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import springboot_ecommerce.springboot_ecommerce.entity.Attribute;
import springboot_ecommerce.springboot_ecommerce.dto.response.AttributeResponse;

public interface AttributeRepository extends JpaRepository<Attribute, Long> {
    // @Query("""
    // SELECT a
    // FROM Attribute a
    // JOIN FETCH a.attributeGroup g
    // WHERE g.idGroup = :groupId
    // """)

    @Query("""
            SELECT new springboot_ecommerce.springboot_ecommerce.dto.response.AttributeResponse(
                a.idAttribute,
                a.nameAttribute,
               a.inputType,
               a.attributeStorage.idStorage,
               a.attributeStorage.storageCode,
               a.isFilter,
               a.isVariant
            )
            FROM Attribute a
            WHERE a.attributeGroup.idGroup = :groupId
            ORDER BY a.idAttribute ASC
            """)
    List<AttributeResponse> findByAttributeGroup_IdGroup(@Param("groupId") Long idGroup);

    @Query("""
                SELECT COUNT(a) > 0
                FROM Attribute a
                WHERE a.idAttribute = :id
            """)
    boolean existsAttributeById(@Param("idAttribute") Long id);
}
