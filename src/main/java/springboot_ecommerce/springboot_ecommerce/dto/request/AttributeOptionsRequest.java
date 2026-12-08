package springboot_ecommerce.springboot_ecommerce.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AttributeOptionsRequest {

    @JsonProperty("id_option_group")
    private Long idOptionGroup;
    @JsonProperty("option_name")
    private String optionName;

    public Long getIdOptionGroup() {
        return idOptionGroup;
    }

    public void setIdOptionGroup(Long idOptionGroup) {
        this.idOptionGroup = idOptionGroup;
    }

    public String getOptionName() {
        return optionName;
    }

    public void setOptionName(String optionName) {
        this.optionName = optionName;
    }
}
