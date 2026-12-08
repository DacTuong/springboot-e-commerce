package springboot_ecommerce.springboot_ecommerce.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "attribute_options")
public class AttributeOptions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_option")
    private Long idOption;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_option_group", nullable = false)
    private AttributeOptionGroups optionGroup;

    @Column(name = "option_name", nullable = false)
    private String optionName;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    public Long getIdOption() {
        return idOption;
    }

    public void setIdOption(Long idOption) {
        this.idOption = idOption;
    }

    public AttributeOptionGroups getOptionGroup() {
        return optionGroup;
    }

    public void setOptionGroup(AttributeOptionGroups optionGroup) {
        this.optionGroup = optionGroup;
    }

    public String getOptionName() {
        return optionName;
    }

    public void setOptionName(String optionName) {
        this.optionName = optionName;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}
