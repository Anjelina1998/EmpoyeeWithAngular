package com.EmployeWithAngular.EmployeeWithAngular.SQLMappings;

import jakarta.persistence.*;
import org.hibernate.engine.internal.Cascade;

import java.util.List;

@Entity
public class Brand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int brandId;
    String brandName;
    @ManyToMany
            @JoinTable(
                    name="brand-promotion",
                    joinColumns=@JoinColumn(name="brand_id"),
    inverseJoinColumns=@JoinColumn(name = "promotion _id")
            )
     List<Promotions> promotions;
}
