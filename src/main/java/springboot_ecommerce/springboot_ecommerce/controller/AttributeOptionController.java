package springboot_ecommerce.springboot_ecommerce.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import springboot_ecommerce.springboot_ecommerce.dto.request.AttributeOptionsRequest;
import springboot_ecommerce.springboot_ecommerce.dto.response.AttributeOptionResponse;
import springboot_ecommerce.springboot_ecommerce.service.AttributeOptionService;

@RestController
@RequestMapping("/api/attribute-option")
@CrossOrigin(origins = "http://localhost:3000")
public class AttributeOptionController {
    private final AttributeOptionService attributeOptionService;

    public AttributeOptionController(AttributeOptionService attributeOptionService) {
        this.attributeOptionService = attributeOptionService;
    }

    // Thêm Option
    @PostMapping
    public ResponseEntity<AttributeOptionResponse> saveOption(
            @RequestBody AttributeOptionsRequest request) {

        return ResponseEntity.ok(
                attributeOptionService.saveOption(request));
    }

    // Cập nhật Option
    @PutMapping("/{idOption}")
    public ResponseEntity<AttributeOptionResponse> updateOption(
            @PathVariable Long idOption,
            @RequestBody AttributeOptionsRequest request) {

        return ResponseEntity.ok(
                attributeOptionService.updateOption(idOption, request));
    }

    // Lấy Option theo ID
    @GetMapping("/{idOption}")
    public ResponseEntity<AttributeOptionResponse> getOptionById(
            @PathVariable Long idOption) {

        return ResponseEntity.ok(
                attributeOptionService.getOptionById(idOption));
    }

    // Lấy danh sách Option theo nhóm Option
    @GetMapping("/group/{idOptionGroup}")
    public ResponseEntity<List<AttributeOptionResponse>> getOptionsByGroup(
            @PathVariable Long idOptionGroup) {

        return ResponseEntity.ok(
                attributeOptionService.getOptionsByGroup(idOptionGroup));
    }
}
