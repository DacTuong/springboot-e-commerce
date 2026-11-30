package springboot_ecommerce.springboot_ecommerce.dto.request;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AttributeValueRequest {
    @JsonProperty("attribute_id")
    private Long idAttribute;
    @JsonProperty("storage_code")
    private String storageCode;
    @JsonProperty("value_attributes")
    private List<String> valueAttributes;

    public Long getIdAttribute() {
        return idAttribute;
    }

    public void setIdAttribute(Long idAttribute) {
        this.idAttribute = idAttribute;
    }

    public String getStorageCode() {
        return storageCode;
    }

    public void setStorageCode(String storageCode) {
        this.storageCode = storageCode;
    }

    public List<String> getValueAttributes() {
        return valueAttributes;
    }

    public void setValueAttributes(List<String> valueAttributes) {
        this.valueAttributes = valueAttributes;
    }

}
