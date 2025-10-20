package com.example.techtestapi.techtestapi.entity;

// Importing required classes (using jakarta.persistence now)
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer ID;
    private String Name;
    private Integer Price;
    private Integer Stock;

    @OneToMany(mappedBy = "item", cascade = CascadeType.ALL)    
    private List<Inventory> Inventories =  new ArrayList<>();

    @OneToMany(mappedBy = "item", cascade = CascadeType.ALL)    
    private List<Orders> Orders =  new ArrayList<>(); 
}
