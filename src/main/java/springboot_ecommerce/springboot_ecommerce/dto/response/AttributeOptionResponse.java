package springboot_ecommerce.springboot_ecommerce.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AttributeOptionResponse {
    @JsonProperty("id_option")
    private Long idOption;
    @JsonProperty("id_option_group")
    private Long idOptionGroup;
    @JsonProperty("option_name")
    private String optionName;
    @JsonProperty("is_active")
    private Boolean isActive;

    public AttributeOptionResponse(
            Long idOption,
            Long idOptionGroup,
            String optionName,
            Boolean isActive) {
        this.idOption = idOption;
        this.idOptionGroup = idOptionGroup;
        this.optionName = optionName;
        this.isActive = isActive;
    }

    public Long getIdOption() {
        return idOption;
    }

    public Long getIdOptionGroup() {
        return idOptionGroup;
    }

    public String getOptionName() {
        return optionName;
    }

    public Boolean getIsActive() {
        return isActive;
    }
}
