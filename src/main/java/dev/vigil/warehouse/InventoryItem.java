package dev.vigil.warehouse;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "inventory_items")
public class InventoryItem extends PanacheEntity {
    @Column(nullable = false, unique = true)
    public String sku;
    @Column(nullable = false)
    public String label;
    @Column(nullable = false)
    public Integer quantity;
}
