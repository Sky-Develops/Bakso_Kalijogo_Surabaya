package com.skydevelops.baksokalijogo.entity;

import com.skydevelops.baksokalijogo.enums.TableStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLRestriction;

import java.util.List;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tables")
@SQLRestriction("is_deleted = false")
@ToString(exclude = {"orders"})
public class RestaurantTable extends BaseEntity {

    @Column(name = "table_number", nullable = false, unique = true)
    private Integer tableNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    @Builder.Default
    private TableStatus status = TableStatus.AVAILABLE;

    @Column(name = "qr_token", unique = true)
    private String qrToken;

    @OneToMany(mappedBy = "restaurantTable", fetch = FetchType.LAZY)
    private List<Order> orders;

}
