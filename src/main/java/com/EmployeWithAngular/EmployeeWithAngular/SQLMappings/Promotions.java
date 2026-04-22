package com.EmployeWithAngular.EmployeeWithAngular.SQLMappings;

import jakarta.persistence.*;
import org.springframework.context.annotation.Bean;

import java.util.List;

@Entity
public class Promotions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String promotiontype;
    @ManyToMany(mappedBy = "promotions" )
    List<Brand> brand;
}
