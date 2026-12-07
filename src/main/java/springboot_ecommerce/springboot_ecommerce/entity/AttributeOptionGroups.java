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
@Table(name = "attribute_option_groups")
public class AttributeOptionGroups {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_option_group")
    private Long idOptionGroup;

    @ManyToOne
    @JoinColumn(name = "id_attribute", nullable = false)
    private Attribute attribute;

    @Column(name = "option_group_name", nullable = false)
    private String optionGroupName;

    @Column(name = "is_active", nullable = false)
    private Long isActive;

    public Long getIdOptionGroup() {
        return idOptionGroup;
    }

    public void setIdOptionGroup(Long idOptionGroup) {
        this.idOptionGroup = idOptionGroup;
    }

    public Attribute getAttribute() {
        return attribute;
    }

    public void setAttribute(Attribute attribute) {
        this.attribute = attribute;
    }

    public String getOptionGroupName() {
        return optionGroupName;
    }

    public void setOptionGroupName(String optionGroupName) {
        this.optionGroupName = optionGroupName;
    }

    public Long getIsActive() {
        return isActive;
    }

    public void setIsActive(Long isActive) {
        this.isActive = isActive;
    }

}
