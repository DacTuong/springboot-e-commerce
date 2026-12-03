package springboot_ecommerce.springboot_ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import springboot_ecommerce.springboot_ecommerce.dto.request.AttributeValueRequest;
import springboot_ecommerce.springboot_ecommerce.dto.response.AttributeValueResponse;
import springboot_ecommerce.springboot_ecommerce.service.AttributeValueService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("api/attribute-values")
@CrossOrigin("http://localhost:3000")
public class AttributeValueController {
    private final AttributeValueService attributeValueService;

    public AttributeValueController(AttributeValueService attributeValueService) {
        this.attributeValueService = attributeValueService;
    }

    @PostMapping
    public ResponseEntity<?> createMany(
            @RequestBody AttributeValueRequest request) {

        // attributeValueService.saveAttributeValue(request);
        // In dữ liệu React gửi lên
        // System.out.println("========== CONTROLLER ĐƯỢC GỌI ==========");
        // System.out.println("Attribute ID: " + request.getIdAttribute());
        // System.out.println("Mã dữ liệu: " + request.getStorageCode());
        // System.out.println("Value Attributes: " + request.getValueAttributes());

        try {
            attributeValueService.saveAttributeValues(request);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("Thêm giá trị thuộc tính thành công");
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    @GetMapping("/{idAttribute}")
    public ResponseEntity<?> getValuesByAttribute(
            @PathVariable Long idAttribute) {

        try {
            List<AttributeValueResponse> responses = attributeValueService.getValuesByAttribute(idAttribute);

            return ResponseEntity.ok(responses);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
