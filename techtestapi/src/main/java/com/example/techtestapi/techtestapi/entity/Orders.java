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

import org.hibernate.annotations.GenericGenerator;

import com.example.techtestapi.techtestapi.helper.CustomIdGenerator;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Orders {
    @Id
    @GenericGenerator( name = "user_id_seq", type = CustomIdGenerator.class, parameters = {
       @org.hibernate.annotations.Parameter( name = CustomIdGenerator.VALUE_PREFIX_PARAMETER, value = "O" ),
       @org.hibernate.annotations.Parameter( name = CustomIdGenerator.NUMBER_FORMAT_PARAMETER, value = "%01d" ) } )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_id_seq")
    private String OrderNo;
    @NotNull(message = "Item Id is mandatory")
    @Column(name = "item_id")
    @JsonProperty("item_id")
    private Integer ItemId;
    private Integer Qty;
    private Integer Price;

    @ManyToOne
    @JoinColumn(name = "item_orders_id")
    private Item item;
}
