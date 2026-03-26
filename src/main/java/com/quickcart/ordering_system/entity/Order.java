package com.quickcart.ordering_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
/**
 * @ Data is equivalent to @Getter @Setter @RequiredArgsConstructor @ToString @EqualsAndHashCode.
 */
@Data
public class Order {
    @Id
    @GeneratedValue
    private Long id;

    private String productName;
    private int quantity;
}
