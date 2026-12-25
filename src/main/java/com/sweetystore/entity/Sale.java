package com.sweetystore.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;

    private LocalDateTime saleDate;

    @OneToMany(mappedBy = "sale", cascade = CascadeType.PERSIST)
    private List<SaleItem> items = new ArrayList<>();

    private BigDecimal totalAmount;

    public void addItem(SaleItem item){
        items.add(item);
        item.setSale(this);
    }

}
