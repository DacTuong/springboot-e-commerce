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
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "attribute_option_values", uniqueConstraints = {
        @UniqueConstraint(name = "uq_option_attribute", columnNames = { "id_option", "id_attribute" })
})
public class AttributeOptionValue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_option_value")
    private Long idOptionValue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_option", nullable = false)
    private AttributeOptions option;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_attribute", nullable = false)
    private Attribute attribute;

    @Column(name = "value", nullable = false, length = 255)
    private String value;

    public Long getIdOptionValue() {
        return idOptionValue;
    }

    public void setIdOptionValue(Long idOptionValue) {
        this.idOptionValue = idOptionValue;
    }

    public AttributeOptions getOption() {
        return option;
    }

    public void setOption(AttributeOptions option) {
        this.option = option;
    }

    public Attribute getAttribute() {
        return attribute;
    }

    public void setAttribute(Attribute attribute) {
        this.attribute = attribute;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
