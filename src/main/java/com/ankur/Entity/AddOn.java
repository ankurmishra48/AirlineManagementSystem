
package com.ankur.Entity;

import jakarta.persistence.*;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.FetchType;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "addons")
public class AddOn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "addon_id")
    private Long addOnId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    @ManyToMany(mappedBy = "addOns",fetch = FetchType.LAZY)
    private List<Ticket> tickets = new ArrayList<>();

    public AddOn(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }

    public Long getAddOnId() {
        return addOnId;
    }
    public AddOn() {
    }
    public void setAddOnId(Long addOnId) {
        this.addOnId = addOnId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "AddOn{" +"addOnId=" + addOnId +", name='" + name + '\'' +", price=" + price +
                '}';
    }
}
