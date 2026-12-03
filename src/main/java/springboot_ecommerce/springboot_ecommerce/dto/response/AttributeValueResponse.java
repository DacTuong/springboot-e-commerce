package springboot_ecommerce.springboot_ecommerce.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AttributeValueResponse {
    @JsonProperty("id_attribute_value")
    private Long idAttributeValue;
    @JsonProperty("attribute_id")
    private Long idAttribute;

    @JsonProperty("value_attribute")
    private String valueAttribute;

    // Constructor không tham số
    public AttributeValueResponse() {
    }

    // Constructor có tham số
    public AttributeValueResponse(Long idAttributeValue, Long idAttribute, String valueAttribute) {
        this.idAttributeValue = idAttributeValue;
        this.idAttribute = idAttribute;
        this.valueAttribute = valueAttribute;
    }

    public Long getIdAttributeValue() {
        return idAttributeValue;
    }

    public void setIdAttributeValue(Long idAttributeValue) {
        this.idAttributeValue = idAttributeValue;
    }

    public Long getIdAttribute() {
        return idAttribute;
    }

    public void setIdAttribute(Long idAttribute) {
        this.idAttribute = idAttribute;
    }

    public String getValueAttribute() {
        return valueAttribute;
    }

    public void setValueAttribute(String valueAttribute) {
        this.valueAttribute = valueAttribute;
    }

}
