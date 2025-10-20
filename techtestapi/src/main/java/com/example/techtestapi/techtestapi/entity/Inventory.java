package com.example.techtestapi.techtestapi.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
// Importing required classes (using jakarta.persistence now)
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer ID;
    @NotNull(message = "Item Id is mandatory")
    @Column(name = "item_id")
    @JsonProperty("item_id")
    private Integer ItemId;
    private Integer Qty;
    private String Type;

    @ManyToOne
    @JoinColumn(name = "item_inventory_id")
    private Item item;
}
